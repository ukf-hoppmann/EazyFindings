package de.hoppmann.databases.addRetrieveVariantDB;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

import de.hoppmann.dataReadIn.CheckForEvidences;
import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.variants.Annotation;
import de.hoppmann.databases.dataDB.variants.Variant;
import de.hoppmann.gui.controller.tableToDbConnection.AddToDbTableData;
import de.hoppmann.gui.controller.tableToDbConnection.OpenFromDbPrepareColumns;
import de.hoppmann.gui.modelsAndData.FilterSettings;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;
import javafx.scene.control.ChoiceDialog;


/**
 * 
 * @author hoppmann
 *
 *	Connection between database Bean and InputRepository (Patient Level Data) and InputRepositoryData (Variant Level Data)
 *	
 *	Retrieve Data	
 *	Patient variants need to be collected and sorted to partients patients with missing Data need to be filled with proxys
 *	
 *
 * 	Add Data
 * 	Data added to the Database has to be devided so only data available to that patient will be stored. Else tons of uninformativ data will flood the database
 *
 */


public class AddOrRetrivePatientVariants {


	
	/**
	 * 
	 * @param tableColumnList
	 * @throws Exception
	 * 
	 * This method adds new variants to a patient
	 * Check through all variants if there is informative variants to store discard the rest
	 * Associations have to be set before saving
	 * 
	 */
	public void addNewVariants (List<AddToDbTableData> tableColumnList) throws Exception {
		for (AddToDbTableData col : tableColumnList) {
			List<Variant> varList = new LinkedList<Variant>();
			String curPatInput = col.getPatIdInTable();
			for (InputRepositoryData curRow : InputRepository.getInstance().getRowDataList()) {
				Variant variant = curRow.getPatIdVariantsMap().get(curPatInput);
				if (variant.getGtType() != 2 && variant.getGtType() != 0) {
					variant.getVariantId().setAnnotation(curRow.getAnnotation());
					variant.getVariantId().setPatientInfo(col.getPatInfo());
					variant.getVariantId().setRunInfo(col.getRunInfo());
					varList.add(variant);
				}
			}
			DbConnectionHolder.getInstance().getVariantsDB().persistNewVariantAsBatch(varList);
		}
	}



	/**
	 * Check through the individual patient if there is informative variant information available. If so store the data, else discard it. 
	 */
	public void addVariants () {

		if (FilterSettings.getInstance().getIndexIdCol() == null) {
			ChoiceDialog<String> dialog = new ChoiceDialog<String>();
			dialog.getItems().addAll(InputRepository.getInstance().getPatIds());
			dialog.setTitle("Choose index patient.");
			dialog.setHeaderText(null);
			dialog.setContentText("Index patient:");


			Optional<String> optional = dialog.showAndWait();

			if (optional.isPresent()) {
				FilterSettings.getInstance().setIndexIdCol(optional.get());
			}
		}


		String indexPatient = FilterSettings.getInstance().getIndexIdCol();
		if (indexPatient != null) {
			List<Variant> varListToPersist = new LinkedList<Variant>();
			for (InputRepositoryData curRow : InputRepository.getInstance().getRowDataList()) {
				for (String curPatId : curRow.getPatIdVariantsMap().keySet()) {
					Variant variant = curRow.getPatIdVariantsMap().get(curPatId);

					if (indexPatient != null && variant.getPatId() != null && variant.getPatId().equals(indexPatient)) {
						variant.setSelected(curRow.getSelected());
					}
					if (variant.getGtType() != 2 && variant.getGtType() != 0) {
						varListToPersist.add(variant);
					}
				}	
			}
			
			DbConnectionHolder.getInstance().getVariantsDB().persistVariantAsBatch(varListToPersist);
		}
	}



	
	/**
	 * 
	 * @param rowList
	 * 
	 * Gather all variants for all patients previously set. Fill missing variants with proxys
	 * Build main data format
	 * 
	 */
	
	public void retriveVariants(List<OpenFromDbPrepareColumns> rowList) {
		InputRepository.getInstance().clear();
		InputRepository input = InputRepository.getInstance();
		Set<String> allPatIds = new HashSet<String>();
		List<Variant> fullVarList = new LinkedList<Variant>();

		input.getPatIds().clear();
		input.getPatIds().addAll(allPatIds);
		input.getRowDataList().clear();

		// retrieve all variants
		for (OpenFromDbPrepareColumns curRow : rowList) {
			fullVarList.addAll(DbConnectionHolder.getInstance().getVariantsDB().retrieveVariantsByPatientWithPrefilter(curRow.getPatInfo(), curRow.getRunInfo(), curRow.getMafFilter(), curRow.getImpact()));
			allPatIds.add(curRow.getPatId());
		}



		// map variants by position (chr_pos_start_end_ref_alt)
		SortedMap<String, List<Variant>> annoIdVarMap = new TreeMap<String, List<Variant>>();
		for (Variant curVar : fullVarList) {
			String annoIdString = curVar.getVariantId().getAnnotation().getAnnotationIdAsString();
			if (annoIdVarMap.containsKey(annoIdString)) {
				annoIdVarMap.get(annoIdString).add(curVar);
			} else {
				annoIdVarMap.put(annoIdString, new LinkedList<Variant>());
				annoIdVarMap.get(annoIdString).add(curVar);

			}
		}


		// for each position add patient Variants to map

		for (String curVarPos : annoIdVarMap.keySet()) {
			Map<String, Variant> patIdVariantsMap = new HashMap<String, Variant>();
			Annotation annotations = null;
			for (Variant curVar : annoIdVarMap.get(curVarPos)) {
				patIdVariantsMap.put(curVar.getPatId(), curVar);
				if (annotations == null) {
					annotations = curVar.getVariantId().getAnnotation();
				}
			}

			// add patients without DB entries
			Set<String> missingPatIds = new HashSet<String>(allPatIds);
			missingPatIds.removeAll(patIdVariantsMap.keySet());
			for (String curPatId : missingPatIds) {
				patIdVariantsMap.put(curPatId, new Variant());
			}

			input.addRow(patIdVariantsMap, annotations);
			input.setFromDB(true);
		}

		for (InputRepositoryData curRow : input.getRowDataList()) {
			for (String curPat : curRow.getPatIdVariantsMap().keySet()) {
				if (curRow.getPatIdVariantsMap().get(curPat).getSelected()){
					curRow.setSelected(true);
				}
			}

		}
		
		new CheckForEvidences();
		
	}





}
