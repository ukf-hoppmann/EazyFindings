package de.hoppmann.gui.modelsAndData.browseViewData;

import java.util.LinkedList;
import java.util.List;

public class ClinvarData {
	
	
	
	
	private String variant = "";
	private String clinvarSignificance = "";
	private String lastEvaluated = null;
	private List<String> traitNames = new LinkedList<>();
	private List<String> molecularConsequence = new LinkedList<>();
	
	

	public String getClinvarSignificance() {
		return clinvarSignificance;
	}

	public void setClinvarSignificance(String clinvarSignificance) {
		this.clinvarSignificance = clinvarSignificance;
	}

	public String getVariant() {
		return variant;
	}

	public void setVariant(String variant) {
		this.variant = variant;
	}

	public void addToTraitNames(String traitName) {
		this.traitNames.add(traitName);
	}

	public String getTraitNames() {
		return String.join(";", traitNames);
	}

	public String getMolecularConsequence() {
		return String.join(";", molecularConsequence);
	}

	public void addToMolecularConsequence(String molecularConsequence) {
		this.molecularConsequence.add(molecularConsequence);
	}

	public String getLastEvaluated() {
		return lastEvaluated;
	}

	public void setLastEvaluated(String lastEvaluated) {
		this.lastEvaluated = lastEvaluated;
	}

	
	
	
	
	
	
	
	
	

}
