/**
 * 
 */
package de.hoppmann.filter;

import de.hoppmann.databases.configDB.config.ConfigDB;
import de.hoppmann.databases.configDB.config.User;
import de.hoppmann.gui.controller.filterView.FilterMainViewController;
import de.hoppmann.gui.modelsAndData.FilterSettings;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableData;

/**
 * @author hoppmann
 *
 */
public class ApplyFilter {

	
	User user = ConfigDB.getInstance().getUser();
	FilterSettings filterSetting = FilterSettings.getInstance();
	
	
	
	
	
	
	public InputRepository filter(InputRepository inputRepo) {
	
		
		// prepare filtered repo
		InputRepository filteredRepo = new InputRepository();
		filteredRepo.setHeader(inputRepo.getHeader());
		filteredRepo.setRowData(inputRepo.getRowData());
		
	
		
		// filter for MAF
		if (filterSetting.getMafThreshold() != null) {
			
			try {
				Double mafThreshold = Double.valueOf(filterSetting.getMafThreshold());
				filterMaf(filteredRepo, mafThreshold);
			} catch (Exception e) {
			}
			
			System.out.println("HI");
			for (TableData curRow : filteredRepo.getRowData()) {
				System.out.println(curRow.getEntry(inputRepo.getHeaderMap().get(user.getMafAllCol())) + "\t" + curRow.getKeep());
			}
			
		}
		

		
		
		
		
		
		
		
		
		
		if (filterSetting.isTrio()) {
			
			
			
			
			
		} else {
			
			
			
			
			
			
			
		}
		
		
		
		
		return filteredRepo;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	private void filterMaf(InputRepository input, Double mafThreshold) {

		
		
		
		for (TableData curRow : input.getRowData()) {

			// transform maf to double
			Double mafAll;
			try {
				// get maf column
				int mafColIndex = input.getHeaderMap().get(user.getMafAllCol());
				mafAll = Double.valueOf(curRow.getEntry(mafColIndex));
				
				
				if (mafAll <= mafThreshold) {
					curRow.setKeep(true);
				}
				
			} catch (NumberFormatException e) {
				curRow.setKeep(true);
			}
		}

	}
	
	
	
	
	
	
	private InputRepository filterMOI(InputRepository input) {
	
		return null;
	}
	
	
	
	
	
	private InputRepository filterImpact (InputRepository input) {
		

		return null;
	}
	

	
	
	
	private InputRepository filterPanel (InputRepository input) {
		

		return null;
	}
	
	
	
	
	
	private InputRepository lookupGene (InputRepository input) {
		

		return null;
	}
	
	
	
	
	
	
	private InputRepository filterCustom (InputRepository input) {
		

		return null;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	public void checkFilterSettings(FilterMainViewController filterController) {
		
//		if (filterController)
		
		
		
		
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
