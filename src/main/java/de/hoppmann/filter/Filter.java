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

	private int numberOfVariantsLeft;
	
	
	
	public void applyFilter (InputRepository input) {
		
		
		if (input == null) {
			return;
		}
		
		
		for (TableData curRow : input.getRowData()) {
			curRow.setKeep(true);
		}
		
		
		new BasicFilter().apply(input);;
		
		new CustomFilter().apply(input);
		
		
		numberOfVariantsLeft = 0;
		for (TableData curRow : input.getRowData()) {
			if (curRow.isKeep()) {
				numberOfVariantsLeft++;
			}
		}
		
		
		
	}



	/**
	 * @return the numberOfVariantsLeft
	 */
	public int getNumberOfVariantsLeft() {
		return numberOfVariantsLeft;
	}



	/**
	 * @param numberOfVariantsLeft the numberOfVariantsLeft to set
	 */
	public void setNumberOfVariantsLeft(int numberOfVariantsLeft) {
		this.numberOfVariantsLeft = numberOfVariantsLeft;
	}
	
	
	
	
	
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
