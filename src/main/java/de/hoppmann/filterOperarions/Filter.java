/**
 * 
 */
package de.hoppmann.filterOperarions;

import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableData;

/**
 * @author hoppmann
 *
 */
public class Filter {

	
	public void applyFilter () {
		
		InputRepository input = InputRepository.getInstance();
		
		if (input == null || input.getRowData() == null || input.getRowData().isEmpty()) {
			return;
		}
		
		
		for (TableData curRow : input.getRowData()) {
			curRow.setKeep(true);
		}
		
		new BasicFilter().apply();
		new CustomFilter().apply();
		
	}


	
	
}
