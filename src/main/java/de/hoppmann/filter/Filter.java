/**
 * 
 */
package de.hoppmann.filter;

import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableData;

/**
 * @author hoppmann
 *
 */
public class Filter {

	InputRepository input;

	
	
	public void applyFilter (InputRepository input) {
		
		
		if (input == null) {
			return;
		}
		
		
		for (TableData curRow : input.getRowData()) {
			curRow.setKeep(true);
		}
		
		
		new BasicFilter().apply(input);;
		
		new CustomFilter().apply(input);
		
		
	}
	
	
	
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
