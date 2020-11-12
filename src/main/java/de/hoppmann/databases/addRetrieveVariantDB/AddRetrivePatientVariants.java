package de.hoppmann.databases.addRetrieveVariantDB;

import java.util.List;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.variants.Variants;
import de.hoppmann.databases.dataDB.variants.VariantsDB;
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

	

	
	
	
	public void getVarList(List<LoadFromDbPrepareColumns> rowList) {
//		List<Variants> varList = new LinkedList<Variants>();
		for (LoadFromDbPrepareColumns curRow : rowList) {
			VariantsDB varDb = DbConnectionHolder.getInstance().getVariantsDB();
			System.out.println(varDb.retrieveVariantsByPatient(curRow.getPatInfo(), curRow.getRunInfo()));
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
