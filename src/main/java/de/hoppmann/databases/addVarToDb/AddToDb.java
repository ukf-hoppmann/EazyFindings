package de.hoppmann.databases.addVarToDb;

import de.hoppmann.gui.controller.addVarToDb.AddToDbPrepareColumns;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;
import javafx.collections.ObservableList;

public class AddToDb {

	
	
	private ObservableList<AddToDbPrepareColumns> dataMatchinList;
	
	
	public AddToDb (ObservableList<AddToDbPrepareColumns> tableColumnList) {

		this.dataMatchinList = tableColumnList;
		
		for (InputRepositoryData curRow : InputRepository.getInstance().getRowDataList()) {
		}
	}
	
	
	
	public void checkIfVarExists () {
		
	}
	
	
	
	
	
	public void checkIfAnnoatationExists () {
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
