package de.hoppmann.databases.addRetrieveVariantDB;

import java.util.List;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.variants.Variants;
import de.hoppmann.gui.controller.tableToDbConnection.AddToDbTableData;
import de.hoppmann.gui.controller.tableToDbConnection.LoadFromDbPrepareColumns;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;

public class AddRetrivePatientVariants {

	
	
	private List<AddToDbTableData> matichingDataList;
	
	
	public void addVariants (List<AddToDbTableData> tableColumnList) {

		this.matichingDataList = tableColumnList;
		for (AddToDbTableData col : matichingDataList) {
			persistVariant(col);
		}
		

	}
	
	
	
	public void persistVariant (AddToDbTableData col) {
		
		String curPatInput = col.getPatIdInTable();
		for (InputRepositoryData curRow : InputRepository.getInstance().getRowDataList()) {
			Variants variant = curRow.getPatIdVariantsMap().get(curPatInput);
			variant.getVariantId().setAnnotations(curRow.getAnnotations());
			variant.getVariantId().setPatientInfo(col.getPatInfo());
			variant.getVariantId().setRunInfo(col.getRunInfo());
			DbConnectionHolder.getInstance().getVariantsDB().persistVariant(variant);
		}
	}
	
	
	public void retrieveVariants (LoadFromDbPrepareColumns rowList) {
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
