/**
 * 
 */
package de.hoppmann.filter;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import de.hoppmann.databases.configDB.config.ConfigDB;
import de.hoppmann.databases.configDB.config.User;
import de.hoppmann.gui.modelsAndData.FilterSettings;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableData;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

/**
 * @author hoppmann
 *
 */
public class Filter {

	
	private User user = ConfigDB.getInstance().getUser();
	private FilterSettings filterSettings = FilterSettings.getInstance();
	
	
	
	
	
	
	
	
	
	
	
	
	public void apply(InputRepository inputRepo) {
	
		
		if (inputRepo == null) {
			return;
		}
		
		
		// reset keep boolean
		for (TableData curRow : inputRepo.getRowData()) {
			curRow.setKeep(true);
		}
		
		
		
		
		// filter for lookup gene
		if (filterSettings.getLookUpGenes() != null) {
			lookupGene(inputRepo);
		}
		
		
		// filter for MAF
		if (filterSettings.getMafThreshold() != null) {
			filterMaf(inputRepo);
		}
		
		
		// filter for impact severity
		filterImpact(inputRepo);

		
		// filter mode of inheritance
		if (!filterSettings.isTrio()) {
			filterSingleMOI(inputRepo);
		} else {
			filterTrioMOI(inputRepo);
		}
		
		
	}
	
	
	
	
	
	
	
	/////////////////
	//// filter for MAF
	private void filterMaf(InputRepository input) {

		for (TableData curRow : input.getRowData()) {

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
				return;
			}


			String impactSeverity = curRow.getEntry(colIndex);



			// check for HIGH impact
			if (filterSettings.isHighImpact() && !impactSeverity.equals("HIGH")) {
				curRow.setKeep(false);
			}

			// check for MED impact
			if (filterSettings.isMedImpact() && !impactSeverity.equalsIgnoreCase("MED")) {
				curRow.setKeep(false);
			}

			
		}
	}

	
	
	
	

	
	
	
	
	
	
	private void filterSingleMOI(InputRepository input) {
	
		Set<String> duplicatedGeneSet = new HashSet<String>();
		Set<String> uniqGeneSet = new HashSet<String>();
		
		
		if (filterSettings.getIndexIdCol() != null && user.getGeneCol() != null) {
			
			int indexZygocityColIndex = input.getHeaderMap().get(filterSettings.getIndexIdCol());
			int geneColIndex = input.getHeaderMap().get(user.getGeneCol());

			for (TableData curRow : input.getRowData()) {

				if (curRow.isKeep()) {
					int indexPatientZygocity = Integer.valueOf(curRow.getEntry(indexZygocityColIndex));
					boolean toKeep = true;
					
					
					// DOM MOI
					if (filterSettings.isDominant() && indexPatientZygocity != 1) {
						toKeep = false;
					}
					
					
					// REC MOI
					if (filterSettings.isRecessive() && indexPatientZygocity != 3) {
						toKeep  = false;
					}
					
					
					// prepare COMP HET check -> get HET variants
					if (filterSettings.isCompHet() && indexPatientZygocity != 1) {
						toKeep = false;
					} else {
						
						Set<String> splitGeneSet = new HashSet<String>(Arrays.asList(curRow.getEntry(geneColIndex).split(";|\\s+|,|:|\t")));
						
						for (String curGene : splitGeneSet) {
							if (!uniqGeneSet.add(curGene)) {
								duplicatedGeneSet.add(curGene);
							}
						}
					}
					
					curRow.setKeep(toKeep);
				}
			}
			
			
			
			
			// check if multiple genes are affected by COMP HET setting
			if (filterSettings.isCompHet()) {
				for (TableData curRow : input.getRowData()) {

					if (curRow.isKeep()) {

						if (!duplicatedGeneSet.parallelStream().anyMatch(curRow.getEntry(geneColIndex)::contains)) {
							curRow.setKeep(false);
						}
					}
				}
			}
		}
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

				if (curRow.isKeep() == true) {


					boolean toKeep = true;
					int paternalZygocity = Integer.valueOf(curRow.getEntry(paternalZygocityColIndex));
					int maternalZygocity = Integer.valueOf(curRow.getEntry(maternalZygocityColInde));


					// check inheritance pattern

					/*
					 *  DOM
					 *  if Pat == 1 && Mat != 1
					 *  if Pat != 1 && Mat ==1
					 */
					
					if (filterSettings.isDominant()) {
						
						if (!(paternalZygocity == 1 && (maternalZygocity == 0 || maternalZygocity == 2)) && !(maternalZygocity == 1 && (paternalZygocity == 0 || paternalZygocity == 2))) {
							toKeep = false;
						} 
						
						
					}
					
					if (filterSettings.isDeNovo()) {
						Alert alert = new Alert(AlertType.WARNING);
						alert.setTitle("NOT YET IMPLEMENTED");
						alert.setHeaderText(null);
						alert.setContentText("How should DeNovo be filtered?");
						alert.showAndWait();
						return;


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
						if ((paternalZygocity == 1 && (maternalZygocity == 0 || maternalZygocity == 2)) || maternalZygocity == 1 && (paternalZygocity == 0 || paternalZygocity == 2)) {
							
							Set<String> splitGeneSet = new HashSet<String>(Arrays.asList(curRow.getEntry(geneColIndex).split(";|\\s+|,|:|\t")));
							
							for (String curGene : splitGeneSet) {
								if (!uniqGeneSet.add(curGene)) {
									duplicatedGeneSet.add(curGene);
								}
							
							}
							
						}
						
					}
					
					curRow.setKeep(toKeep);
				} // end if keep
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
	
	
	
	
	
	
	
	
	
	
	
	
	

	private void filterCustom (InputRepository input) {


	}





	
	
	
	
	

	
	
	private void filterPanel (InputRepository input) {
		

	}
	
	
	
	
	
	
	
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	
	
	
	
	
	
	
	
}
