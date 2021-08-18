/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package de.hoppmann.dataReadIn;

import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;

import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;

/**
 *
 * @author hoppmann
 */
public class CheckForEvidences {

	
	
	private InputRepository inputRepo = InputRepository.getInstance();
	
	private int evidenceScore = 0;
	
	
	
	
	public CheckForEvidences() {
		
		for (InputRepositoryData curRow : inputRepo.getRowDataList()) {

			StringJoiner catagoryString = new StringJoiner(";");
			
			if (checkAcmg(curRow))
				catagoryString.add("ACMG");
		
			if (checkClinVar(curRow))
				catagoryString.add("ClinVar");
			
			if (checkSplicePredictionScore(curRow))
				catagoryString.add("Splicing");
			
			if (curRow.getAnnotation().getAnnotationNotes().getCausal())
				catagoryString.add("Causal");
			
			// store pathogenic catagories 
			curRow.setEvidences(catagoryString.toString());
		
		}
		
		

	}


	
	

	
	
	
	private boolean checkSplicePredictionScore (InputRepositoryData curRow) {
		
		boolean isSpliceReduction = false;
		
		
		int totPredictions = 0;
		try {
			totPredictions = curRow.getAnnotation().getAllSSPredictions();
		} catch (Exception e) {
		}
		
		
		if (totPredictions >= 3) {
			double splice45Pred = curRow.getAnnotation().getSsPred45();
			if (splice45Pred >= 0.5) {
				isSpliceReduction = true;
			}
		}
		
		
		return isSpliceReduction;
		
	}
	
	
	
	
	
	
	
	private boolean checkClinVar (InputRepositoryData curRow) {
		String filterValue = "Pathogenic";
		String fullClinVarString = curRow.getAnnotation().getClinVarSignificance();
		List<String> clinVarSigSplit = Arrays.asList(fullClinVarString.split(",|\\|"));
		if (clinVarSigSplit.contains(filterValue)) {
			return true;
		}else {
			return false;
		}
		
	}
	
	
	
	private boolean checkAcmg (InputRepositoryData curRow) {
		String filterValue = "Patho";
		
		if (curRow.getAnnotation().getAcmg().toLowerCase().contains(filterValue.toLowerCase())) {
			return true;
		}
		return false;
	}
	

	
	
	
	
	


}
