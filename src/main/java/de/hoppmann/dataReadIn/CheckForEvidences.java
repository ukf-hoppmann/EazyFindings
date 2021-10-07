/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package de.hoppmann.dataReadIn;

import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;
import java.util.stream.Stream;

import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;

/**
 *
 * @author hoppmann
 * 
 * check thourgh different annotations and
 * 	1. Create mark in Evidence column if certain criteria are met
 * 		(ClinVar, Splicesite, ACMG)
 * 
 * 	2. add to evidence score if criteria is met according to weighting scheme
 * 	ClinVar 			-> 	4
 * 	Causal				->	3
 * 	IMPACT	HIGH		->	2
 * 			MED			->	1
 * 	Protein Pred		->	1
 * 	SS Pred				->	2
 * 	OWN MAF	< 0.01		->	2
 * 	Public MAF < 0.001	->	2
 * 
 * MOI
 * 		HET[DOM]		->	1
 * 		HOM[REC]]		->	1
 * 
 */
public class CheckForEvidences {

	
	
	private InputRepository inputRepo = InputRepository.getInstance();
	
	
	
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
			
			checkForImpactSeverity(curRow);
			checkForProteinPredictions(curRow);
			checkOwnMaf(curRow);
			checkPublicMaf(curRow);
			
			
			
			// store pathogenic catagories 
			curRow.setEvidences(catagoryString.toString());
		
		}
		

	}

	
	
	
	private void checkPublicMaf(InputRepositoryData curRow) {
		if (curRow.getAnnotation().getGnomadAltFreqAll() != null && curRow.getAnnotation().getGnomadAltFreqAll() < 0.001 &&
				curRow.getAnnotation().getGnomadAltFreqAfr() != null && curRow.getAnnotation().getGnomadAltFreqAfr() < 0.001 &&
				curRow.getAnnotation().getGnomadAltFreqEas() != null && curRow.getAnnotation().getGnomadAltFreqEas() < 0.001 &&
				curRow.getAnnotation().getGnomadAltFreqNfe() != null && curRow.getAnnotation().getGnomadAltFreqNfe() < 0.001 &&
				curRow.getAnnotation().getGnomadAltFreqSas() != null && curRow.getAnnotation().getGnomadAltFreqSas() < 0.001)
			curRow.addEvidenceScore(1);
	}
	
	private void checkOwnMaf (InputRepositoryData curRow) {
		if (curRow.getAnnotation().getOwnMaf() < 0.01)
			curRow.addEvidenceScore(2);
	}
	
	
	
	private void checkForImpactSeverity(InputRepositoryData curRow) {
		
		switch (curRow.getAnnotation().getImpactSeverity()) {
		case "HIGH":
			curRow.addEvidenceScore(2);
			break;
		case "MED":
			curRow.addEvidenceScore(1);
			break;

		default:
			break;
		}
		
	}
	
	
	
	
	
	
	private void checkForProteinPredictions(InputRepositoryData curRow) {
		if (curRow.getAnnotation().getTotalVariantPredictions() != null && curRow.getAnnotation().getTotalVariantPredictions() > 2 
				&& curRow.getAnnotation().getPercentDamagingPredictions() !=null && curRow.getAnnotation().getPercentDamagingPredictions() >= 0.5)
			curRow.addEvidenceScore(2);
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
				curRow.addEvidenceScore(2);
			}
		}
		
		
		return isSpliceReduction;
		
	}
	
	
	
	
	
	
	
	private boolean checkClinVar (InputRepositoryData curRow) {
		String filterValue = "Pathogenic";
		String fullClinVarString = curRow.getAnnotation().getClinVarSignificance();
		List<String> clinVarSigSplit = Arrays.asList(fullClinVarString.split(",|\\|"));
		if (clinVarSigSplit.contains(filterValue)) {
			curRow.addEvidenceScore(4);
			return true;
		}else {
			return false;
		}
		
	}
	
	
	
	private boolean checkAcmg (InputRepositoryData curRow) {
		String filterValue = "Patho";
		
		if (curRow.getAnnotation().getAcmg().toLowerCase().contains(filterValue.toLowerCase())) {
			curRow.addEvidenceScore(3);
			return true;
		}
		return false;
	}
	

	
	
	
	
	


}
