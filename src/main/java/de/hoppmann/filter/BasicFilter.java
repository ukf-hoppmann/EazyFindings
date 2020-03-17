/**
 * 
 */
package de.hoppmann.filter;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import de.hoppmann.databases.configDB.config.ConfigDB;
import de.hoppmann.databases.configDB.config.User;
import de.hoppmann.databases.configDB.panels.Panel;
import de.hoppmann.databases.configDB.panels.PanelDB;
import de.hoppmann.gui.modelsAndData.FilterSettings;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableData;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

/**
 * @author hoppmann
 *
 */
public class BasicFilter {


	private User user = ConfigDB.getInstance().getUser();
	private FilterSettings filterSettings = FilterSettings.getInstance();









	protected void apply() {
		
		InputRepository inputRepo = InputRepository.getInstance();

		if (inputRepo.getRowData() == null) {
			return;
		}


		// filter for lookup gene
		if (filterSettings.getLookUpGenes() != null) {
			lookupGene(inputRepo);
		}


		// filter for impact severity
		filterImpact(inputRepo);


		// filter for MAF
		if (filterSettings.getMafThreshold() != null) {
			filterMaf(inputRepo);
		}


		
		// Panel filter
		if (filterSettings.isFilterPanel()) {
			panelFilter();
		}


		if (filterSettings.isVariantInOtherPatients()) {
			checkVarInOtherPatients();
		}

		// filter mode of inheritance
		if (!filterSettings.isTrio()) {
			filterSingleMOI(inputRepo);
		} else {
			filterTrioMOI(inputRepo);
		}

	}

	
	
	
	
	//////// check variant in other patients
	private void checkVarInOtherPatients() {
		
		InputRepository input = InputRepository.getInstance();
		
		Map<String, Integer> headerMap = input.getHeaderMap();
		String zygocityPrefix = ConfigDB.getInstance().getUser().getZygocityPrefix();
		Map<String, Integer> otherPatientMap = new HashMap<String, Integer>();
		
		for (String curHeader : headerMap.keySet()) {
			if (curHeader.contains(zygocityPrefix)) {

				if (curHeader.equals(filterSettings.getIndexIdCol())) {
					continue;
				}
				
				if (filterSettings.isTrio()) {
					if (curHeader.equals(filterSettings.getPaternalIdCol()) || curHeader.equals(filterSettings.getMaternalIdCol())) {
						continue;
					}
				}
				
				otherPatientMap.put(curHeader, headerMap.get(curHeader));
			}
		}

		
		
		
		for (TableData curRow : input.getRowData()) {
			
			if (!curRow.isKeep()) {
				continue;
			}
			
			
			for (String curPat : otherPatientMap.keySet()) {
				Integer compareZygocity = Integer.valueOf(curRow.getEntry(otherPatientMap.get(curPat)));
				
				if (compareZygocity == 1 || compareZygocity == 3) {
					curRow.setKeep(false);
				}
			}
			
			
			
			
		}
		
		
	}





	/////////////////
	//// filter for MAF
	private void filterMaf(InputRepository input) {

		for (TableData curRow : input.getRowData()) {
			if (!curRow.isKeep() ) {
				continue;
			}

			Boolean keep = true;
			if (!filterCurMafCol(user.getMafAllCol(), input.getHeaderMap(), curRow)) {keep = false;}
			if (!filterCurMafCol(user.getMafAfrCol(), input.getHeaderMap(), curRow)) {keep = false;}
			if (!filterCurMafCol(user.getMafEasCol(), input.getHeaderMap(), curRow)) {keep = false;}
			if (!filterCurMafCol(user.getMafNfeCol(), input.getHeaderMap(), curRow)) {keep = false;}
			if (!filterCurMafCol(user.getMafSasCol(), input.getHeaderMap(), curRow)) {keep = false;}

			if (keep == false) {
				curRow.setKeep(keep);
			}
		}
	}




	private boolean filterCurMafCol (String mafCol, Map<String, Integer> headerMap, TableData curRow) {


		if (headerMap.get(mafCol) == null) {
			return true;
		}


		Double mafThreshold = filterSettings.getMafThreshold();
		Double maf;

		try {
			int mafColIndex = headerMap.get(mafCol);
			maf = Double.valueOf(curRow.getEntry(mafColIndex));

			if (maf <= mafThreshold) {
				return true;
			}

		} catch (Exception e) {
			return true;
		}

		return false;
	}









	//////////////////
	//// filter for single genes
	private void lookupGene (InputRepository input) {

		// get gene name column
		if (input.getHeaderMap().get(user.getGeneCol()) == null) {
			return;
		}


		int colIndex = input.getHeaderMap().get(user.getGeneCol());
		List<String> lookupGenes = filterSettings.getLookUpGenes();

		// check each row for gene name
		for (TableData curRow : input.getRowData()) {

			String curGene = curRow.getEntry(colIndex);

			if (!lookupGenes.parallelStream().anyMatch(curGene::contains)) {
				curRow.setKeep(false);
			}
		}
	}









	////////////////
	//// filter for impact severity
	private void filterImpact(InputRepository input) {

		if (input.getHeaderMap().get(user.getImpactCol()) == null) {
			return;
		}


		int colIndex = input.getHeaderMap().get(user.getImpactCol());


		for (TableData curRow : input.getRowData()) {
			if (!curRow.isKeep()) {
				continue;
			}


			String impactSeverity = curRow.getEntry(colIndex);


			boolean toKeep = false;
			// check for HIGH impact
			if (filterSettings.isHighImpact() && impactSeverity.equals("HIGH")) {
				toKeep = true;
			}

			// check for MED impact
			if (filterSettings.isMedImpact() && impactSeverity.equalsIgnoreCase("MED")) {
				toKeep = true;
			}

			// check for LOW impact
			if (filterSettings.isLowImpact() && impactSeverity.equalsIgnoreCase("LOW")) {
				toKeep = true;
			}

			if (!toKeep) {
				curRow.setKeep(false);
			}


		}
	}












	private void filterSingleMOI(InputRepository input) {
		
		Set<String> duplicatedGeneSet = new HashSet<String>();
		Set<String> uniqGeneSet = new HashSet<String>();

		if ( input.getHeaderMap() == null || user.getAdMoiCol() == null || user.getArMoiCol() == null
				|| user.getGeneCol() == null || input.getHeaderMap().get(user.getGeneCol()) == null
				|| input.getHeaderMap().get(user.getArMoiCol()) == null || input.getHeaderMap().get(user.getAdMoiCol()) == null) {
			
			Alert alert = new Alert(AlertType.WARNING);
			alert.setHeaderText(null);
			alert.setTitle("WARINING");
			alert.setContentText("Not all columns chosen correctly. This might lead to misfiltering. Check your settings.");
			alert.showAndWait();
		}

		
		
		int indexZygocityColIndex = input.getHeaderMap().get(filterSettings.getIndexIdCol());
		int geneColIndex = -1;
		int adMoiColIndex = -1;
		int arMoiColIndex = -1;
		
		if (input.getHeaderMap().containsKey(user.getGeneCol()))
			geneColIndex = input.getHeaderMap().get(user.getGeneCol());
		
		
		if (input.getHeaderMap().containsKey(user.getAdMoiCol()))
			adMoiColIndex = input.getHeaderMap().get(user.getAdMoiCol());
		
		if (input.getHeaderMap().containsKey(user.getArMoiCol()))
			arMoiColIndex = input.getHeaderMap().get(user.getArMoiCol());

		
		for (TableData curRow : input.getRowData()) {

			if (!curRow.isKeep()) {
				continue;
			}
			
			

			int indexPatientZygocity = Integer.valueOf(curRow.getEntry(indexZygocityColIndex));
			
			boolean isAdMoi = false;
			if (curRow.getEntry(adMoiColIndex) != null && curRow.getEntry(adMoiColIndex).matches("[+-]?\\d+"))
				if (Integer.valueOf(curRow.getEntry(adMoiColIndex)) == 1)
					isAdMoi = true;

			
			boolean isArMoi = false;
			if (curRow.getEntry(arMoiColIndex) != null && curRow.getEntry(arMoiColIndex).matches("[+-]?\\d+"))
				if (Integer.valueOf(curRow.getEntry(arMoiColIndex)) == 1)
					isArMoi = true;
			
			boolean isMoiKnown =false;
			if (isArMoi || isAdMoi)
				isMoiKnown = true;
			
			
			
			boolean toKeep = true;
			
			// DOM MOI
			if (filterSettings.isDominant() && indexPatientZygocity != 1) {
				toKeep = false;
			} else if (filterSettings.isDominant()){

				if (filterSettings.isApplyMoi()) {
					if (filterSettings.isStringentMoi() && !isAdMoi) {
						toKeep = false;
					} else if (isMoiKnown && !isAdMoi) {
						toKeep = false;
					}
				}
			}
			
			
			
			// REC MOI
			if (filterSettings.isRecessive() && indexPatientZygocity != 3) {
				toKeep = false;
			} else if (filterSettings.isRecessive()) {

				if (filterSettings.isApplyMoi()) {

					if (filterSettings.isStringentMoi() && !isArMoi) {
						toKeep = false;
					} else if (isMoiKnown && !isArMoi) {
						toKeep = false;
					}
				}
			}

			
			
			
			

			// prepare COMP HET check -> get HET variants
			if (filterSettings.isCompHet() && indexPatientZygocity != 1) {
				toKeep = false;
			} else if (filterSettings.isCompHet()){

				if (filterSettings.isApplyMoi()) {
					if (filterSettings.isStringentMoi() && !isArMoi) {
						toKeep = false;
					} else if (isMoiKnown && !isArMoi) {
						toKeep = false;
					}
				}
			}


			// store if variant is to keep
			curRow.setKeep(toKeep);
			
			
			
			// store all genes to keep in set for comphet filtering
			if (toKeep && filterSettings.isCompHet()) {

				Set<String> splitGeneSet = new HashSet<String>(
						Arrays.asList(curRow.getEntry(geneColIndex).split(";|\\s+|,|:|\t")));

				for (String curGene : splitGeneSet) {
					if (!uniqGeneSet.add(curGene)) {
						duplicatedGeneSet.add(curGene);
					}
				}
			}
		}

		
		
		// check if multiple genes are affected by COMP HET setting
		if (filterSettings.isCompHet()) {
			for (TableData curRow : input.getRowData()) {

				if (!curRow.isKeep()) {
					continue;
				}

				if (!duplicatedGeneSet.parallelStream().anyMatch(curRow.getEntry(geneColIndex)::contains)) {
					curRow.setKeep(false);
				}
			}
		}
	}






	private boolean isPatInheritance (int paternalZygocity, int maternalZygocity) {

		boolean isPaternal = false;

		if ((paternalZygocity == 1 && (maternalZygocity == 0 || maternalZygocity == 2))) {
			isPaternal = true;
		}

		return isPaternal;
	}






	private boolean isMatInheritance (int paternalZygocity, int maternalZygocity) {

		boolean isMaternal = false;

		if (maternalZygocity == 1 && (paternalZygocity == 0 || paternalZygocity == 2) ) {
			isMaternal = true;
		}

		return isMaternal;
	}






	private boolean isDeNovo (int paternalZygocity, int maternalZygocity) {

		boolean deNovo = false;

		if ((paternalZygocity == 0 || paternalZygocity == 2)  && (maternalZygocity == 0 || maternalZygocity == 2)) {
			deNovo = true;
		}

		return deNovo;
	}





	private void filterTrioMOI (InputRepository input) {


		if (filterSettings.getIndexIdCol() == null || filterSettings.getPaternalIdCol() == null || filterSettings.getMaternalIdCol() == null || user.getGeneCol() == null) {
			return;
		}


		// prefilter index
		filterSingleMOI(input);


		int paternalZygocityColIndex = input.getHeaderMap().get(filterSettings.getPaternalIdCol());
		int maternalZygocityColInde = input.getHeaderMap().get(filterSettings.getMaternalIdCol());
		int geneColIndex = input.getHeaderMap().get(user.getGeneCol());

		Set<String> uniqGeneSet = new HashSet<String>();
		Set<String> duplicatedGeneSet = new HashSet<String>();



		if (filterSettings.getPaternalIdCol() != null && filterSettings.getMaternalIdCol() != null) {



			for (TableData curRow : input.getRowData()) {

				if (!curRow.isKeep() == true) {
					continue;
				}


				boolean toKeep = true;
				int paternalZygocity = Integer.valueOf(curRow.getEntry(paternalZygocityColIndex));
				int maternalZygocity = Integer.valueOf(curRow.getEntry(maternalZygocityColInde));


				boolean patInheritance = isPatInheritance(paternalZygocity, maternalZygocity);
				boolean matInheritance = isMatInheritance(paternalZygocity, maternalZygocity);
				boolean isDenovo = isDeNovo(paternalZygocity, maternalZygocity);



				// check inheritance pattern

				/*
				 *  DOM
				 *  Paternal inheritance
				 *  	Pat == 1 && Mat == 0/2
				 *  Maternal inheritance
				 *  	Mat == 1 && Pat == 0/2
				 *  deNovo
				 *  	Pat == 0/2 && Mat == 0/2
				 *  Basic Trio
				 *  	if Pat == 1 && Mat != 1
				 *  	if Pat != 1 && Mat ==1
				 *  	if Pat == 0/2 && Mat == 0/2
				 */



				if (filterSettings.isDominant()) {


					if (filterSettings.isMaternalInheritance() && !matInheritance) {
						toKeep = false;
					} else if (filterSettings.isPaternalInheritance() && !patInheritance) {
						toKeep = false;
					} else if (filterSettings.isDeNovo() && !isDenovo) {
						toKeep = false;
					} else if (!patInheritance && !matInheritance && !isDenovo) {
						toKeep = false;
					}

				}




				/*
				 *  REC
				 *  index = 3; pat = 1; mat = 1
				 */
				if (filterSettings.isRecessive()) {
					if (paternalZygocity != 1 || maternalZygocity != 1) {
						toKeep = false;
					}
				}



				/*
				 * COMP HET
				 * index = 1; pat = 1; mat = 0/2
				 * index = 1; mat = 1; pat = 0/2
				 */

				if (filterSettings.isCompHet()) {
					if (patInheritance || matInheritance) {

						Set<String> splitGeneSet = new HashSet<String>(Arrays.asList(curRow.getEntry(geneColIndex).split(";|\\s+|,|:|\t")));

						for (String curGene : splitGeneSet) {
							if (!uniqGeneSet.add(curGene)) {
								duplicatedGeneSet.add(curGene);
							} // end if 
						} // end for each gene
					} // end check for inheritance pattern
				} // end if isCompHet

				curRow.setKeep(toKeep);

			} // end loop over table data
		} // end pat and mat id check





		// check for entries with multiple genes for COMP HET filter
		for (TableData curRow : input.getRowData()) {

			if (curRow.isKeep() && filterSettings.isCompHet()) {

				if (!duplicatedGeneSet.parallelStream().anyMatch(curRow.getEntry(geneColIndex)::contains)) {
					curRow.setKeep(false);
				}

			}
		}



	}



	
	

	private void panelFilter () {
		
		InputRepository input = InputRepository.getInstance();

		
		if (filterSettings.getDiseaseName() == null || filterSettings.getPanelName() == null 
				|| !input.getHeaderMap().containsKey(user.getGeneCol())) {
			return;
		}
		
		
		int geneColIndex = input.getHeaderMap().get(user.getGeneCol());
		
		
		PanelDB panelDB = new PanelDB();
		Set<String> geneNameSet = new HashSet<String>();
		if (filterSettings.getPanelName() == "ALL") {
			geneNameSet = panelDB.getAllGenesOfDisease(filterSettings.getDiseaseName());
		} else {
			Panel panel = panelDB.getPanelByName(filterSettings.getPanelName());
			geneNameSet = panel.getGeneNamesAsSet();
		}
		
		for (TableData curRow : input.getRowData()) {
			if (!curRow.isKeep()) {
				continue;
			}
			
			String curGene = curRow.getEntry(geneColIndex);
			Set<String> curGeneSet = new HashSet<String>(Arrays.asList(curGene.split(",")));
			
			if (Collections.disjoint(curGeneSet, geneNameSet)) {
				curRow.setKeep(false);
			}
		}

	}




















































}
