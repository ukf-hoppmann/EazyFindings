package de.hoppmann.databases.addRetrieveVariantDB;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.variants.Annotations;
import de.hoppmann.databases.dataDB.variants.Variants;
import de.hoppmann.gui.controller.tableToDbConnection.AddToDbTableData;
import de.hoppmann.gui.controller.tableToDbConnection.LoadFromDbPrepareColumns;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;

public class AddRetrivePatientVariants {

	
	
//	private List<AddToDbTableData> matichingDataList;
	
	
	public void addVariants (List<AddToDbTableData> tableColumnList) {

		for (AddToDbTableData col : tableColumnList) {
			String curPatInput = col.getPatIdInTable();
			for (InputRepositoryData curRow : InputRepository.getInstance().getRowDataList()) {
				Variants variant = curRow.getPatIdVariantsMap().get(curPatInput);
				if (variant.getGtType() != 2) {
					variant.getVariantId().setAnnotations(curRow.getAnnotations());
					variant.getVariantId().setPatientInfo(col.getPatInfo());
					variant.getVariantId().setRunInfo(col.getRunInfo());
					DbConnectionHolder.getInstance().getVariantsDB().persistVariant(variant);
				}
			}		}


	}

	

	
	
	public void retriveVariants(List<LoadFromDbPrepareColumns> rowList) {
		InputRepository input = InputRepository.getInstance();;
		Set<String> allPatIds = new HashSet<String>();
		List<Variants> fullVarList = new LinkedList<Variants>();
		
		input.getPatIds().clear();
		input.getPatIds().addAll(allPatIds);
		input.getRowDataList().clear();
		
		// retrieve all variants
		for (LoadFromDbPrepareColumns curRow : rowList) {
			fullVarList.addAll(DbConnectionHolder.getInstance().getVariantsDB().retrieveVariantsByPatient(curRow.getPatInfo(), curRow.getRunInfo()));
			allPatIds.add(curRow.getPatId());
		}
		
		

		// map variants by position (chr_pos_start_end_ref_alt)
		SortedMap<String, List<Variants>> annoIdVarMap = new TreeMap<String, List<Variants>>();
		for (Variants curVar : fullVarList) {
			String annoIdString = curVar.getVariantId().getAnnotations().getAnnotationIdAsString();
			if (annoIdVarMap.containsKey(annoIdString)) {
				annoIdVarMap.get(annoIdString).add(curVar);
			} else {
				annoIdVarMap.put(annoIdString, new LinkedList<Variants>());
				annoIdVarMap.get(annoIdString).add(curVar);
				
			}
		}
		
		
		// for each position add patient Variants to map
		for (String curVarPos : annoIdVarMap.keySet()) {
			Map<String, Variants> patIdVariantsMap = new HashMap<String, Variants>();
			Annotations annotations = null;
			for (Variants curVar : annoIdVarMap.get(curVarPos)) {
				patIdVariantsMap.put(curVar.getPatId(), curVar);
				if (annotations == null) {
					annotations = curVar.getVariantId().getAnnotations();
				}
			}
			
			// add patients without DB entries
			Set<String> missingPatIds = new HashSet<String>(allPatIds);
			missingPatIds.removeAll(patIdVariantsMap.keySet());
			for (String curPatId : missingPatIds) {
				patIdVariantsMap.put(curPatId, new Variants());
			}
			
			input.addRow(patIdVariantsMap, annotations);
		}

//		System.out.println(input.getRowDataList().size());
//		input.getRowDataList().stream().forEach(row -> System.out.println(row.getAnnotations().getGeneName()));
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
