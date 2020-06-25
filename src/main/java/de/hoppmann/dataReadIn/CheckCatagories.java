/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package de.hoppmann.dataReadIn;

import java.util.StringJoiner;

import de.hoppmann.databases.dataDB.config.ConfigDB;
import de.hoppmann.databases.dataDB.config.User;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableData;

/**
 *
 * @author hoppmann
 */
public class CheckCatagories {

	
	
	private User user = ConfigDB.getInstance().getUser();
	private InputRepository inputRepo = InputRepository.getInstance();
	
	
	
	
	
	
	public CheckCatagories() {
		
//		for (TableData curRow : inputRepo.getRowData()) {
//
//			StringJoiner catagoryString = new StringJoiner(";");
//			int numberOfEvidences = 0;
//			
//			if (checkAcmg(curRow)) {
//				catagoryString.add("ACMG");
//				numberOfEvidences++;
//			}
//		
//			if (checkClinVar(curRow)) {
//				catagoryString.add("ClinVar");
//				numberOfEvidences++;
//			}
//			
////			if (checkPredScore(curRow)) {
////				catagoryString.add("PredScores");
////				numberOfEvidences++;
////			}
//			
//			if (checkSplicePredictionScore(curRow)) {
//				catagoryString.add("Splicing");
//				numberOfEvidences++;
//			}
//			
//			// store pathogenic catagories 
//			curRow.setEvidences(catagoryString.toString());
//			curRow.setNumberOfEvidences(Integer.toString(numberOfEvidences));
//		
//		}
		
		

	}


	
	


	
	
	
	
	
	
	
	private boolean checkSplicePredictionScore (TableData curRow) {
		
		boolean isSpliceReduction = false;
		
		if (user == null) {
			return isSpliceReduction;
		}
		
		
		Integer totalSplicePredictionsIndex = inputRepo.getHeaderMap().get(user.getTotSpliceCol());
		Integer splice45ReductionIndex = inputRepo.getHeaderMap().get(user.getSplice45Col());
		
		
		int totPredictions = 0;
		try {
			totPredictions = Integer.valueOf(curRow.getEntry(totalSplicePredictionsIndex));
		} catch (Exception e) {
		}
		
		
		if (totPredictions >= 3) {
			double splice45Pred = Double.valueOf(curRow.getEntry(splice45ReductionIndex));
			if (splice45Pred >= 0.5) {
				isSpliceReduction = true;
			}
		}
		
		
		return isSpliceReduction;
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	private boolean checkPredScore (TableData curRow) {
		
		boolean isDamaging = false;
		
		if (user == null) {
			return isDamaging;
		}
		
		Integer totalPredictionsIndex = inputRepo.getHeaderMap().get(user.getTotPredCol());
		Integer predectionScoreDecIndex = inputRepo.getHeaderMap().get(user.getPredScoreCol());
		
		int totalPredictions = 0;
		try {
			totalPredictions = Integer.valueOf(curRow.getEntry(totalPredictionsIndex));
		} catch (Exception e) {
		}
		
		
		if (totalPredictions >= 3) {
			double predScore = Double.valueOf(curRow.getEntry(predectionScoreDecIndex));
			if (predScore >= 0.5) {
				isDamaging = true;
			}
		}
		
		return isDamaging;
	}
	
	
	
	
	
	private boolean checkClinVar (TableData curRow) {
		
		boolean isPatho = false;
		String filterValue = "Patho";

		
		if (user == null) {
			return isPatho;
		}
		
		Integer clinVarIndex = inputRepo.getHeaderMap().get(user.getClinVarCol());
		
		if (clinVarIndex != null) {
			if (curRow.getEntry(clinVarIndex).toLowerCase().contains(filterValue.toLowerCase())) {
				isPatho = true;
			}
		}
		
		return isPatho;
		
	}
	
	
	
	
	
	
	
	
	
	
	private boolean checkAcmg (TableData curRow) {
				
		boolean isAcmg = false;
		String filterValue = "Patho";
		
		if (user == null) {
			return false;
		}
		
		Integer acmgIndex = inputRepo.getHeaderMap().get(user.getAcmgCol());
		
		
		if (acmgIndex != null) {
			
			
			if (curRow.getEntry(acmgIndex).toLowerCase().contains(filterValue.toLowerCase())) {
				return true;
			}
		}
		return isAcmg;
		
		
	}
	

	
	
	
	
	


}
