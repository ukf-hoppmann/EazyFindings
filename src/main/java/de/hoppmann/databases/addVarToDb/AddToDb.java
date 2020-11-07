package de.hoppmann.databases.addVarToDb;

import javax.jws.soap.SOAPBinding;

import de.hoppmann.databases.dataDB.variants.Variants;
import de.hoppmann.gui.controller.addVarToDb.AddToDbPrepareColumns;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableData;
import javafx.collections.ObservableList;

public class AddToDb {

	
	
	private ObservableList<AddToDbPrepareColumns> tableColumnList;
	
	
	public AddToDb (ObservableList<AddToDbPrepareColumns> tableColumnList) {

		this.tableColumnList = tableColumnList;
		
		for (TableData curRow : InputRepository.getInstance().getRowData()) {
			Variants variant = new Variants();
			convertTableToDb(curRow, variant);
		}
	}
	
	
	
	public void checkIfVarExists () {
		
	}
	
	
	
	
	
	public void checkIfAnnoatationExists () {
		
	}
	
	
	
	public void convertTableToDb (TableData row, Variants variant) {
		
		variant.getVariantId().setChr(row.getChr());
		variant.getVariantId().setStart(Integer.valueOf(row.getStart()));
		variant.getVariantId().setEnd(Integer.valueOf(row.getEnd()));
		variant.getVariantId().setRef(row.getRef());
		
		
		
		
		
		
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
}
