/**
 * 
 */
package de.hoppmann.filter;

import de.hoppmann.gui.controller.filterView.FilterMainViewController;
import de.hoppmann.gui.modelsAndData.FilterSettings;
import de.hoppmann.gui.modelsAndData.InputRepository;

/**
 * @author hoppmann
 *
 */
public class ApplyFilter {

//	InputRepository inputRepo;
//	InputRepository filteredRepo;
//	FilterMainViewController filterMainViewController;
	
	
	
	
	
	
	
	public InputRepository filter(FilterMainViewController filterMainViewController, InputRepository inputRepo) {
	
		// prepare filtered repo
		InputRepository filteredRepo = new InputRepository();
		inputRepo.setHeader(inputRepo.getHeader());
	
		FilterSettings filter = FilterSettings.getInstance();
		
		if (filter.isTrio()) {
			
		} else {
			
		}
		
		
		
		
		return filteredRepo;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	public void checkFilterSettings(FilterMainViewController filterController) {
		
//		if (filterController)
		
		
		
		
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
