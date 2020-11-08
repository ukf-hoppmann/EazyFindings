/**
 * 
 */
package de.hoppmann.filterOperarions;

import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;

/**
 * @author hoppmann
 *
 */
public class Filter {

	
	public void applyFilter () {
		
		InputRepository input = InputRepository.getInstance();
		
		if (input == null || input.getRowDataList() == null || input.getRowDataList().isEmpty()) {
			return;
		}
		
		
		for (InputRepositoryData curRow : input.getRowDataList()) {
			curRow.setKeep(true);
		}
		
		new BasicFilter().apply();
		new CustomFilter().apply();
		
	}


	
	
}
