/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package de.hoppmann.dataReadIn;

import java.util.StringJoiner;

import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableDataNew;

/**
 *
 * @author hoppmann
 */
public class CheckCatagories {

	
	
	private InputRepository inputRepo = InputRepository.getInstance();
	
	
	
	
	
	
	public CheckCatagories() {
		
		for (TableDataNew curRow : inputRepo.getRowData()) {

			StringJoiner catagoryString = new StringJoiner(";");
			int numberOfEvidences = 0;
			
			if (checkAcmg(curRow)) {
				catagoryString.add("ACMG");
				numberOfEvidences++;
			}
		
			if (checkClinVar(curRow)) {
				catagoryString.add("ClinVar");
				numberOfEvidences++;
			}
			
			if (checkSplicePredictionScore(curRow)) {
				catagoryString.add("Splicing");
				numberOfEvidences++;
			}
			
			// store pathogenic catagories 
			curRow.setEvidences(catagoryString.toString());
			curRow.setNumberOfEvidences(Integer.toString(numberOfEvidences));
		
		}
		
		

	}


	
	


	
	
	
	
	
	
	
	private boolean checkSplicePredictionScore (TableDataNew curRow) {
		
		boolean isSpliceReduction = false;
		
		
		int totPredictions = 0;
		try {
			totPredictions = Integer.valueOf(curRow.getAllSSPred());
		} catch (Exception e) {
		}
		
		
		if (totPredictions >= 3) {
			double splice45Pred = Double.valueOf(curRow.getSSPred45Dec());
			if (splice45Pred >= 0.5) {
				isSpliceReduction = true;
			}
		}
		
		
		return isSpliceReduction;
		
	}
	
	
	
	
	
	
	
	private boolean checkClinVar (TableDataNew curRow) {
		String filterValue = "Patho";

		if (curRow.getClinVarClinSignifs().toLowerCase().contains(filterValue.toLowerCase()))
			return true;
		else
			return false;
	}
	
	
	
	
	
	
	
	
	
	
	private boolean checkAcmg (TableDataNew curRow) {
		String filterValue = "Patho";
		
		if (curRow.getACMG().toLowerCase().contains(filterValue.toLowerCase())) {
			return true;
		}
		return false;
	}
	

	
	
	
	
	


}
