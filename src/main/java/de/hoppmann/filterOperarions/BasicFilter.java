/**
 * 
 */
package de.hoppmann.filterOperarions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.panels.Panel;
import de.hoppmann.databases.dataDB.panels.PanelDB;
import de.hoppmann.databases.dataDB.variants.Variant;
import de.hoppmann.databases.dataDB.variants.VariantDB;
import de.hoppmann.gui.modelsAndData.FilterSettings;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

/**
 * @author hoppmann
 *
 */
public class BasicFilter {


	private FilterSettings filterSettings = FilterSettings.getInstance();
	private PanelDB panelDB = DbConnectionHolder.getInstance().getPanelDB();



	protected void apply() {

		InputRepository inputRepo = InputRepository.getInstance();

		if (inputRepo.getRowDataList() == null) {
			return;
		}




		// filter for lookup gene
		if (filterSettings.getLookUpGenes() != null) {
			lookupGene();
		}


		// filter for impact severity
		filterImpact();

		// remove artifacts
		if (filterSettings.isRemoveArtifacts()) {
			removeArtifacts();
		}

		// filter for public MAF
		if (filterSettings.getPublicMafThreshold() != null) {
			filterPublicMaf();
		}

		// own MAF
		if (filterSettings.getOwnMafThreshold() != null) {
			filterOwnMaf();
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
			filterSingleMOI();
		} else {
			checkDuoOrTrio();
		}



	}







	private void falseSettingsAlert () {
		Alert alert = new Alert(AlertType.WARNING);
		alert.setHeaderText(null);
		alert.setTitle("WARINING");
		alert.setContentText("Filtersettings not set correct. This might lead to misfiltering. Check your settings.");
		alert.showAndWait();
	}






	private void filterOwnMaf () {

		for (InputRepositoryData curRow : InputRepository.getInstance().getRowDataList()) {

			if (curRow.getKeep() == false) {
				continue;
			}
			curRow.getAnnotation().getAnnotationId();
			VariantDB varDB = DbConnectionHolder.getInstance().getVariantsDB();
			int numberOfPatients = varDB.getNumberOfPatientsWithEntries();
			List<Variant> varList = varDB.getVariantByAnnotation(curRow.getAnnotation());
			int alleleCount = 0;
			for (Variant curVar : varList) {
				if (curVar.getGtType() == 1) {
					alleleCount++;
				} else if (curVar.getGtType() == 3) {
					alleleCount += 2;
				}
			}
			Double ownMaf = (alleleCount) / (numberOfPatients * 2.0);
			if (ownMaf > filterSettings.getOwnMafThreshold()) {
				curRow.setKeep(false);
			}
		}
	}







	//////// remove artifacts
	private void removeArtifacts () {
		for (InputRepositoryData curRow : InputRepository.getInstance().getRowDataList()) {
			if (curRow.getAnnotation().getAnnotationNotes().getArtifact()) {
				curRow.setKeep(false);
			}
		}
	}	





	//////// check variant in other patients
	private void checkVarInOtherPatients() {


		Alert alert = new Alert(AlertType.WARNING);
		alert.setContentText("NEEDS TO BE REDONE");
		alert.showAndWait();



		InputRepository input = InputRepository.getInstance();

		List<String> excludingIds = new ArrayList<String>(input.getPatIds());
		excludingIds.remove(filterSettings.getIndexIdCol());
		if (filterSettings.isTrio()) {
			excludingIds.remove(filterSettings.getMaternalIdCol());
			excludingIds.remove(filterSettings.getPaternalIdCol());
		}

		for (InputRepositoryData curRow : input.getRowDataList()) {

			if (!curRow.getKeep()) {
				continue;
			}


			for (String curPat : excludingIds) {
				Integer compareZygocity = curRow.getPatIdVariantsMap().get(curPat).getGtType();

				if (compareZygocity == 1 || compareZygocity == 3) {
					curRow.setKeep(false);
				}
			}




		}


	}





	/////////////////
	//// filter for Public MAF
	private void filterPublicMaf() {

		for (InputRepositoryData curRow : InputRepository.getInstance().getRowDataList()) {
			if (!curRow.getKeep()) {
				continue;
			}

			Boolean keep = true;
			if (!filterCurMafCol(curRow.getAnnotation().getGnomadAltFreqAll())) {keep = false;}
			if (!filterCurMafCol(curRow.getAnnotation().getGnomadAltFreqAfr())) {keep = false;}
			if (!filterCurMafCol(curRow.getAnnotation().getGnomadAltFreqEas())) {keep = false;}
			if (!filterCurMafCol(curRow.getAnnotation().getGnomadAltFreqNfe())) {keep = false;}
			if (!filterCurMafCol(curRow.getAnnotation().getGnomadAltFreqSas())) {keep = false;}

			if (keep == false) {
				curRow.setKeep(keep);
			}
		}
	}




	private boolean filterCurMafCol (Double mafAsString) {



		Double mafThreshold = filterSettings.getPublicMafThreshold();
		Double maf;

		try {
			maf = mafAsString;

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
	private void lookupGene () {

		List<String> lookupGenes = filterSettings.getLookUpGenes();

		// check each row for gene name
		for (InputRepositoryData curRow : InputRepository.getInstance().getRowDataList()) {

			String curGene = curRow.getAnnotation().getGeneName();

			if (!lookupGenes.parallelStream().anyMatch(curGene::contains)) {
				curRow.setKeep(false);
			}
		}
	}









	////////////////
	//// filter for impact severity
	private void filterImpact() {


		for (InputRepositoryData curRow : InputRepository.getInstance().getRowDataList()) {
			if (!curRow.getKeep()) {
				continue;
			}


			String impactSeverity = curRow.getAnnotation().getImpactSeverity();


			boolean toKeep = false;
			// check for HIGH impact
			if (filterSettings.isHighImpact() && impactSeverity.equalsIgnoreCase("HIGH")) {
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











	private void filterSingleMOI() {

		Set<String> duplicatedGeneSet = new HashSet<String>();
		Set<String> uniqGeneSet = new HashSet<String>();

		for (InputRepositoryData curRow : InputRepository.getInstance().getRowDataList()) {

			if (!curRow.getKeep()) {
				continue;
			}



			int indexPatientZygocity = curRow.getPatIdVariantsMap().get(filterSettings.getIndexIdCol()).getGtType();

			boolean isAdMoi = false;
			if (curRow.getAD() == 1)
				isAdMoi = true;


			boolean isArMoi = false;
			if (curRow.getAR() == 1)
				isArMoi = true;

			boolean isMoiKnown = false;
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
						Arrays.asList(curRow.getAnnotation().getGeneName().split(";|\\s+|,|:|\t")));

				for (String curGene : splitGeneSet) {
					if (!uniqGeneSet.add(curGene)) {
						duplicatedGeneSet.add(curGene);
					}
				}
			}
		}



		// check if multiple genes are affected by COMP HET setting
		if (filterSettings.isCompHet()) {
			for (InputRepositoryData curRow : InputRepository.getInstance().getRowDataList()) {

				if (!curRow.getKeep()) {
					continue;
				}

				if (!duplicatedGeneSet.parallelStream().anyMatch(curRow.getAnnotation().getGeneName()::contains)) {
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





	// neither paternal nor maternal inheritance
	private boolean isDeNovo (int paternalZygocity, int maternalZygocity) {
		boolean deNovo = false;
		if ((paternalZygocity == 0 || paternalZygocity == 2)  && (maternalZygocity == 0 || maternalZygocity == 2)) {
			deNovo = true;
		}
		return deNovo;
	}



	// sort if duo or trio should be fitered
	private void checkDuoOrTrio() {
		InputRepository input = InputRepository.getInstance();
		if ((filterSettings.getPaternalIdCol() != null && input.getPatIds().contains(filterSettings.getPaternalIdCol())) 
				&& (filterSettings.getMaternalIdCol() != null && input.getPatIds().contains(filterSettings.getMaternalIdCol()))) {
			filterTrioMOI();
		} else if ((filterSettings.getPaternalIdCol() != null && input.getPatIds().contains(filterSettings.getPaternalIdCol())) && filterSettings.getMaternalIdCol() == null) {

			filterDuoMOI(filterSettings.getPaternalIdCol());

		} else if (filterSettings.getPaternalIdCol() == null && (filterSettings.getMaternalIdCol() != null && input.getPatIds().contains(filterSettings.getMaternalIdCol()))) {

			filterDuoMOI(filterSettings.getMaternalIdCol());

		}

	}





	// filter for duo settings
	private void filterDuoMOI (String parentelIdCol) {

		InputRepository input = InputRepository.getInstance();
		if (filterSettings.getIndexIdCol() == null || parentelIdCol == null) {
			falseSettingsAlert();
			return;
		}


		// prefilter index
		filterSingleMOI();


		Map<String, List<Integer>> compHetFilterMap = new HashMap<String, List<Integer>>();


		if (filterSettings.isMaternalInheritance() || filterSettings.isPaternalInheritance()) {
			Alert alert = new Alert(AlertType.WARNING);
			alert.setHeaderText(null);
			alert.setTitle("WARNING");
			alert.setContentText("Maternal and paternal inheritance does not work in duo mode.");
			alert.show();
		}



		for (int index = 0; index < input.getRowDataList().size(); index++) {


			InputRepositoryData curRow = input.getRowDataList().get(index);


			if (curRow.getKeep() != true) {
				continue;
			}



			int parentalZygocity = curRow.getPatIdVariantsMap().get(parentelIdCol).getGtType(); 
			boolean isParental = isPatInheritance(parentalZygocity, 0);
			boolean isDenovo = isDeNovo(parentalZygocity, 0);

			System.out.println(parentalZygocity);
			System.out.println(isDenovo);
			System.out.println(isParental);



			// check inheritance pattern

			/*
			 *  DOM
			 *  deNovo
			 *  	Par == 0/2
			 *  Basic Duo
			 *  	if Par == 1
			 */



			if (filterSettings.isDominant()) {
				
				if (filterSettings.isDeNovo()){
					
					if (!isDenovo && !isParental) {
						curRow.setKeep(false);
					}
					
				} else if (!isParental) {
					curRow.setKeep(false);
				}
			}



			/*
			 *  REC
			 *  index = 3; par = 1
			 */
			if (filterSettings.isRecessive()) {
				if (!isParental) {
					curRow.setKeep(false);
				}
			}




			/*
			 * prepare for comp_het filtering
			 */
			if (filterSettings.isCompHet()) {
				Set<String> splitGeneSet = new HashSet<String>(Arrays.asList(curRow.getAnnotation().getGeneName().split(";|\\s+|,|:|\t")));
				for (String curGene : splitGeneSet) {
					if (!compHetFilterMap.containsKey(curGene)) {
						compHetFilterMap.put(curGene, new LinkedList<Integer>(Arrays.asList(index)));
					} else {
						compHetFilterMap.get(curGene).add(index);
					}
				}
			}

		}






		/*
		 * screen through map containing genes and corresponding indeces
		 * take first index -> check if other rows match criteria
		 * second row -> check if remaining rows match cirteria
		 * -> set keep to false if no criteria match
		 *
		 * basic
		 * index = 1; parental = 1
		 * 
		 * deNovo
		 * index = 1; pat = 0/2; mat = 0/2
		 */


		if (filterSettings.isCompHet()) {

			Set<Integer> lineIndicesToKeepSet = new HashSet<Integer>(); 

			for (String key : compHetFilterMap.keySet()) {



				if (compHetFilterMap.get(key).size() < 2) {
					continue;
				}

				for (int outerIndex = 0; outerIndex < compHetFilterMap.get(key).size(); outerIndex++) {


					// get comparison zygocity
					InputRepositoryData outerRow = input.getRowDataList().get(compHetFilterMap.get(key).get(outerIndex));
					int outerParentalZygocity = outerRow.getPatIdVariantsMap().get(parentelIdCol).getGtType();

					boolean outerParentalInheritance = isPatInheritance(outerParentalZygocity, 0);


					if (outerParentalInheritance) {

						for (int innerIndex = outerIndex + 1; innerIndex < compHetFilterMap.get(key).size(); innerIndex++) {
							boolean toKeep = true;

							// get comparator zygocity
							InputRepositoryData innerRow = input.getRowDataList().get(compHetFilterMap.get(key).get(innerIndex));
							int innerParentalZygocity = innerRow.getPatIdVariantsMap().get(parentelIdCol).getGtType();

							boolean innerParentalInheritance = isPatInheritance(innerParentalZygocity, 0);

							// check that second variant is deNovo 
							if (innerParentalInheritance) {
								toKeep = false;
							}


							if (toKeep) {
								lineIndicesToKeepSet.add(compHetFilterMap.get(key).get(outerIndex));
								lineIndicesToKeepSet.add(compHetFilterMap.get(key).get(innerIndex));
							}
						}
					} else if ( ! outerParentalInheritance) {

						for (int innerIndex = outerIndex + 1; innerIndex < compHetFilterMap.get(key).size(); innerIndex++) {

							boolean toKeep = true;

							// get comparator zygocity
							InputRepositoryData innerRow = input.getRowDataList().get(compHetFilterMap.get(key).get(innerIndex));
							int innerParentalZygocity = innerRow.getPatIdVariantsMap().get(parentelIdCol).getGtType();

							boolean innerParentalInheritance = isPatInheritance(innerParentalZygocity, 0);


							// check that second variant is deNovo 
							if (!innerParentalInheritance) {
								toKeep = false;
							}


							if (toKeep) {
								lineIndicesToKeepSet.add(compHetFilterMap.get(key).get(outerIndex));
								lineIndicesToKeepSet.add(compHetFilterMap.get(key).get(innerIndex));
							}
						}
					}
				}
			} // end for each gene



			// for each inputline check if index is in to keep list else set to keep false
			for (int curLineIndex = 0; curLineIndex < input.getRowDataList().size(); curLineIndex++) {

				if (!lineIndicesToKeepSet.contains(curLineIndex)) {
					input.getRowDataList().get(curLineIndex).setKeep(false);
				}

			}
		}



	}







	private void filterTrioMOI () {

		InputRepository input = InputRepository.getInstance();
		if (filterSettings.getIndexIdCol() == null || filterSettings.getPaternalIdCol() == null || filterSettings.getMaternalIdCol() == null) {
			falseSettingsAlert();
			return;
		}


		// prefilter index
		filterSingleMOI();


		//		int paternalZygocityColIndex = input.getHeaderMap().get(filterSettings.getPaternalIdCol());
		//		int maternalZygocityColIndex = input.getHeaderMap().get(filterSettings.getMaternalIdCol());
		//		int geneColIndex = input.getHeaderMap().get(user.getGeneCol());

		Map<String, List<Integer>> compHetFilterMap = new HashMap<String, List<Integer>>();

		if (filterSettings.getPaternalIdCol() == null && filterSettings.getMaternalIdCol() == null) {
			falseSettingsAlert();
			return;
		}



		for (int index = 0; index < input.getRowDataList().size(); index++) {

			InputRepositoryData curRow = input.getRowDataList().get(index);


			if (!curRow.getKeep() == true) {
				continue;
			}

			int paternalZygocity = curRow.getPatIdVariantsMap().get(filterSettings.getPaternalIdCol()).getGtType();
			int maternalZygocity = curRow.getPatIdVariantsMap().get(filterSettings.getMaternalIdCol()).getGtType();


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
					curRow.setKeep(false);
				} else if (filterSettings.isPaternalInheritance() && !patInheritance) {
					curRow.setKeep(false);
				} else if (filterSettings.isDeNovo() && !isDenovo) {
					curRow.setKeep(false);
				} else if (!patInheritance && !matInheritance && !isDenovo) {
					curRow.setKeep(false);
				} else if (!filterSettings.isDeNovo() && isDenovo) {
					curRow.setKeep(false);
				}

			}




			/*
			 *  REC
			 *  index = 3; pat = 1; mat = 1
			 */
			if (filterSettings.isRecessive()) {
				if (!filterSettings.isDeNovo() && (paternalZygocity != 1 || maternalZygocity != 1)) {
					curRow.setKeep(false);
				} else if (filterSettings.isDeNovo() && !(patInheritance || matInheritance)) {
					curRow.setKeep(false);
				} 
			}





			if (filterSettings.isCompHet()) {
				Set<String> splitGeneSet = new HashSet<String>(Arrays.asList(curRow.getAnnotation().getGeneName().split(";|\\s+|,|:|\t")));
				for (String curGene : splitGeneSet) {
					if (!compHetFilterMap.containsKey(curGene)) {
						compHetFilterMap.put(curGene, new LinkedList<Integer>(Arrays.asList(index)));
					} else {
						compHetFilterMap.get(curGene).add(index);
					}
				}

			}
		}













		/*
		 * screen through map containing genes and corresponding indeces
		 * take first index -> check if other rows match criteria
		 * second row -> check if remaining rows match criteria
		 * -> set to keep false if no criteria match
		 * COMP HET
		 * index = 1; pat = 1; mat = 0/2
		 * index = 1; pat = 0/2; mat = 1
		 *
		 * deNovo
		 * index = 1; pat = 1; mat = 0/2 || pat = 0/2; mat = 1
		 * index = 1; pat = 0/2; mat = 0/2
		 */


		if (filterSettings.isCompHet()) {

			Set<Integer> lineIndicesToKeepSet = new HashSet<Integer>(); 

			for (String key : compHetFilterMap.keySet()) {

				for (int outerIndex = 0; outerIndex < compHetFilterMap.get(key).size(); outerIndex++) {


					// get comparison zygocity
					InputRepositoryData outerRow = input.getRowDataList().get(compHetFilterMap.get(key).get(outerIndex));
					int outerPaternalZygocity = outerRow.getPatIdVariantsMap().get(filterSettings.getPaternalIdCol()).getGtType();
					int outerMaternalZygocity = outerRow.getPatIdVariantsMap().get(filterSettings.getMaternalIdCol()).getGtType();

					boolean outerPaternalInheritance = isPatInheritance(outerPaternalZygocity, outerMaternalZygocity);
					boolean outerMaternalInheritance = isMatInheritance(outerPaternalZygocity, outerMaternalZygocity);


					if (outerPaternalInheritance || outerMaternalInheritance) {

						for (int innerIndex = outerIndex + 1; innerIndex < compHetFilterMap.get(key).size(); innerIndex++) {

							boolean toKeep = true;

							// get comparator zygocity
							InputRepositoryData innerRow = input.getRowDataList().get(compHetFilterMap.get(key).get(innerIndex));
							int innerPaternalZygocity = innerRow.getPatIdVariantsMap().get(filterSettings.getPaternalIdCol()).getGtType();
							int innerMaternalZygocity = innerRow.getPatIdVariantsMap().get(filterSettings.getMaternalIdCol()).getGtType();

							boolean innerPaternalInheritance = isPatInheritance(innerPaternalZygocity, innerMaternalZygocity);
							boolean innerMaternalInheritance = isMatInheritance(innerPaternalZygocity, innerMaternalZygocity);


							// check that second variant is het. 
							if (innerPaternalInheritance || innerMaternalInheritance) {

								if ((outerPaternalInheritance && innerPaternalInheritance) || (outerMaternalInheritance && innerMaternalInheritance)) {
									toKeep = false;
								}

								// keep variants with pat = 0/2 && mat = 0/2 if set to deNovo exclude 1/1
							} else if (filterSettings.isDeNovo() && (innerMaternalZygocity != 1 && innerPaternalZygocity != 1)) {
							} else {
								toKeep = false;
							}


							if (toKeep) {
								lineIndicesToKeepSet.add(compHetFilterMap.get(key).get(outerIndex));
								lineIndicesToKeepSet.add(compHetFilterMap.get(key).get(innerIndex));
							}
						}
					}
				}
			} // end for each gene



			// for each inputline check if index is in to keep list else set to keep false
			for (int curLineIndex = 0; curLineIndex < input.getRowDataList().size(); curLineIndex++) {

				if (!lineIndicesToKeepSet.contains(curLineIndex)) {
					input.getRowDataList().get(curLineIndex).setKeep(false);
				}

			}
		}

	}













	private void panelFilter () {

		InputRepository input = InputRepository.getInstance();

		if (filterSettings.getDiseaseName() == null || filterSettings.getPanelName() == null) {
			return;
		}


		Set<String> geneNameSet = new HashSet<String>();
		if (filterSettings.getPanelName() == "ALL") {
			geneNameSet = panelDB.getAllGenesOfDisease(filterSettings.getDiseaseName());
		} else {
			Panel panel = panelDB.getPanelByName(filterSettings.getPanelName(), panelDB.getDiseaseByName(filterSettings.getDiseaseName()));
			geneNameSet = panel.getGeneNamesAsSet();
		}

		for (InputRepositoryData curRow : input.getRowDataList()) {
			if (!curRow.getKeep()) {
				continue;
			}

			String curGene = curRow.getAnnotation().getGeneName();
			Set<String> curGeneSet = new HashSet<String>(Arrays.asList(curGene.split(",")));

			if (Collections.disjoint(curGeneSet, geneNameSet)) {
				curRow.setKeep(false);
			}
		}

	}



















}
