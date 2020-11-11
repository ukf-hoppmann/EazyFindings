package de.hoppmann.databases.addVarToDb;

import java.util.List;

import de.hoppmann.gui.controller.addVarToDb.AddToDbTableData;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;

public class AddToDb {

	
	
	private List<AddToDbTableData> matichingDataList;
	
	
	public AddToDb (List<AddToDbTableData> tableColumnList) {

		this.matichingDataList = tableColumnList;
		for (AddToDbTableData col : matichingDataList) {
			System.out.println(col.getPatIdInDb());
		}
		
		for (InputRepositoryData curRow : InputRepository.getInstance().getRowDataList()) {
		}
	}
	
	
	
	public void checkIfVarExists () {
		
	}
	
	
	
	
	
	public void checkIfAnnoatationExists () {
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
