package de.hoppmann.databases.addVarToDb;

import java.util.Set;

import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableData;

public class TableDataDBConversion {

	
	
	
	
	
	
	public static void dbToRowData () {
		
	}
	
	
	
	
	
	
	public static void rowDataToDb () {
		
		
			InputRepository input = InputRepository.getInstance();
			Set<String> patIds = input.getPatIds();
			
			System.out.println(patIds.iterator().next());
		
		
		
//		for (TableData curRow : InputRepository.getInstance().getRowData()) {
//			
//			System.out.println(curRow.getChr());
//		}
		
		
		
	}
	
	
	
	
	
	
	
	
}
