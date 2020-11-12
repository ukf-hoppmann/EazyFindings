package de.hoppmann.dataReadIn;

import java.util.List;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.variants.VariantsDB;
import de.hoppmann.gui.controller.tableToDbConnection.LoadFromDbPrepareColumns;

public class LoadDataFromDB {
	
	
	List<LoadFromDbPrepareColumns> rowList;


	
	
	public LoadDataFromDB(List<LoadFromDbPrepareColumns> rowList) {
		this.rowList = rowList;
		loadPatients();
	}
	
	
	
	
	
	private void loadPatients () {
		for (LoadFromDbPrepareColumns curRow : rowList) {
			
			
			VariantsDB varDb = DbConnectionHolder.getInstance().getVariantsDB();
			System.out.println(varDb.retrieveVariantsByPatient(curRow.getPatInfo(), curRow.getRunInfo()));
//			System.out.println(curRow.getPatInfo());
//			System.out.println(curRow.getRunInfo());
		}
	}
	
	
	
	

}
