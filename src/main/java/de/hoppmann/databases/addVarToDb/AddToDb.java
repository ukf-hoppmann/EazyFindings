package de.hoppmann.databases.addVarToDb;

import java.util.List;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.variants.Variants;
import de.hoppmann.gui.controller.addVarToDb.AddToDbTableData;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;

public class AddToDb {

	
	
	private List<AddToDbTableData> matichingDataList;
	
	
	public AddToDb (List<AddToDbTableData> tableColumnList) {

		this.matichingDataList = tableColumnList;
		for (AddToDbTableData col : matichingDataList) {
			persistVariant(col);
		}
		

	}
	
	
	
	private void persistVariant (AddToDbTableData col) {
		
		String curPatInput = col.getPatIdInTable();
		for (InputRepositoryData curRow : InputRepository.getInstance().getRowDataList()) {

//			Variants curVar = curRow.getPatIdVariantsMap().get(curPatInput); 
////			Annotations annotation = curVar.getVariantId().getAnnotations();
////			PatientInfo patInfo = curVar.getVariantId().getPatientInfo();
////			RunInfo runInfo = curVar.getVariantId().getRunInfo();
////			Variants fetchVar = new Variants();
////			VariantId varId = fetchVar.getVariantId();
////			varId.setAnnotations(annotation);
////			varId.setPatientInfo(patInfo);
////			varId.setRunInfo(runInfo);
//			System.out.println(DbConnectionHolder.getInstance().getVariantsDB().retrieveVariantByAnnotation(curVar.getVariantId()));
//			return;
			Variants variant = curRow.getPatIdVariantsMap().get(curPatInput);
			variant.getVariantId().setAnnotations(curRow.getAnnotations());
			variant.getVariantId().setPatientInfo(col.getPatInfo());
			variant.getVariantId().setRunInfo(col.getRunInfo());
			DbConnectionHolder.getInstance().getVariantsDB().persistVariant(variant);
			
		}
		
		
		
	}
	
	
	public void checkIfAnnoatationExists () {
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
