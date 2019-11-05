/**
 * 
 */
package de.hoppmann.gui.modelsAndData;

import java.util.List;

/**
 * @author hoppmann
 *
 */
public class FilterSettings {

	
	
	private boolean dominant = false;
	private boolean recessive = false;
	private boolean compHet = false;
	
	private boolean highImpact = false;
	private boolean medImpact = false;
	
	private boolean trio = false;
	private boolean deNovo = false;
	private boolean paternalInheritance = false;
	private boolean maternalInheritance = false;
	
	private String indexIdCol;
	private String paternalIdCol;
	private String maternalIdCol;
	
	private String disease;
	private String panel;
	
	private String mafThreshold;
	private List<String> lookUpGenes;
	
	
	
	private static FilterSettings instance;
	
	
	
	
	public static synchronized FilterSettings getInstance () {
		if (FilterSettings.instance == null) {
			FilterSettings.instance = new FilterSettings();
		}
		
		return FilterSettings.instance;
	}



	
	
	
	
	
	
	

	/**
	 * @return the dominant
	 */
	public boolean isDominant() {
		return dominant;
	}




	/**
	 * @param dominant the dominant to set
	 */
	public void setDominant(boolean dominant) {
		this.dominant = dominant;
	}




	/**
	 * @return the recessive
	 */
	public boolean isRecessive() {
		return recessive;
	}




	/**
	 * @param recessive the recessive to set
	 */
	public void setRecessive(boolean recessive) {
		this.recessive = recessive;
	}




	/**
	 * @return the compHet
	 */
	public boolean isCompHet() {
		return compHet;
	}




	/**
	 * @param compHet the compHet to set
	 */
	public void setCompHet(boolean compHet) {
		this.compHet = compHet;
	}




	/**
	 * @return the highImpact
	 */
	public boolean isHighImpact() {
		return highImpact;
	}




	/**
	 * @param highImpact the highImpact to set
	 */
	public void setHighImpact(boolean highImpact) {
		this.highImpact = highImpact;
	}




	/**
	 * @return the medImpact
	 */
	public boolean isMedImpact() {
		return medImpact;
	}




	/**
	 * @param medImpact the medImpact to set
	 */
	public void setMedImpact(boolean medImpact) {
		this.medImpact = medImpact;
	}




	/**
	 * @return the trio
	 */
	public boolean isTrio() {
		return trio;
	}




	/**
	 * @param trio the trio to set
	 */
	public void setTrio(boolean trio) {
		this.trio = trio;
	}




	/**
	 * @return the deNovo
	 */
	public boolean isDeNovo() {
		return deNovo;
	}




	/**
	 * @param deNovo the deNovo to set
	 */
	public void setDeNovo(boolean deNovo) {
		this.deNovo = deNovo;
	}




	/**
	 * @return the paternalInheritance
	 */
	public boolean isPaternalInheritance() {
		return paternalInheritance;
	}




	/**
	 * @param paternalInheritance the paternalInheritance to set
	 */
	public void setPaternalInheritance(boolean paternalInheritance) {
		this.paternalInheritance = paternalInheritance;
	}




	/**
	 * @return the maternalInheritance
	 */
	public boolean isMaternalInheritance() {
		return maternalInheritance;
	}




	/**
	 * @param maternalInheritance the maternalInheritance to set
	 */
	public void setMaternalInheritance(boolean maternalInheritance) {
		this.maternalInheritance = maternalInheritance;
	}




	/**
	 * @return the indexIdCol
	 */
	public String getIndexIdCol() {
		return indexIdCol;
	}




	/**
	 * @param indexIdCol the indexIdCol to set
	 */
	public void setIndexIdCol(String indexIdCol) {
		this.indexIdCol = indexIdCol;
	}




	/**
	 * @return the paternalIdCol
	 */
	public String getPaternalIdCol() {
		return paternalIdCol;
	}




	/**
	 * @param paternalIdCol the paternalIdCol to set
	 */
	public void setPaternalIdCol(String paternalIdCol) {
		this.paternalIdCol = paternalIdCol;
	}




	/**
	 * @return the maternalIdCol
	 */
	public String getMaternalIdCol() {
		return maternalIdCol;
	}




	/**
	 * @param maternalIdCol the maternalIdCol to set
	 */
	public void setMaternalIdCol(String maternalIdCol) {
		this.maternalIdCol = maternalIdCol;
	}




	/**
	 * @return the disease
	 */
	public String getDisease() {
		return disease;
	}




	/**
	 * @param disease the disease to set
	 */
	public void setDisease(String disease) {
		this.disease = disease;
	}




	/**
	 * @return the panel
	 */
	public String getPanel() {
		return panel;
	}




	/**
	 * @param panel the panel to set
	 */
	public void setPanel(String panel) {
		this.panel = panel;
	}




	/**
	 * @return the mafThreshold
	 */
	public String getMafThreshold() {
		return mafThreshold;
	}




	/**
	 * @param mafThreshold the mafThreshold to set
	 */
	public void setMafThreshold(String mafThreshold) {
		this.mafThreshold = mafThreshold;
	}




	/**
	 * @return the lookUpGenes
	 */
	public List<String> getLookUpGenes() {
		return lookUpGenes;
	}




	/**
	 * @param lookUpGenes the lookUpGenes to set
	 */
	public void setLookUpGenes(List<String> lookUpGenes) {
		this.lookUpGenes = lookUpGenes;
	}




	/**
	 * @param instance the instance to set
	 */
	public static void setInstance(FilterSettings instance) {
		FilterSettings.instance = instance;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
