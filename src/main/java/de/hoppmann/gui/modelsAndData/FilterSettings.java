/**
 * 
 */
package de.hoppmann.gui.modelsAndData;

import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

/**
 * @author hoppmann
 *
 */
public class FilterSettings {

	
	private static FilterSettings instance;
	
	
	// basic filter class
	private boolean dominant = false;
	private boolean recessive = false;
	private boolean compHet = false;
	
	private boolean highImpact = true;
	private boolean medImpact = true;
	private boolean lowImpact = true;
	
	private boolean trio = false;
	private boolean deNovo = false;
	private boolean paternalInheritance = false;
	private boolean maternalInheritance = false;
	
	private String indexIdCol;
	private String paternalIdCol;
	private String maternalIdCol;
	
	private boolean filterPanel;
	private boolean applyMoi;
	private String diseaseName;
	private String panelName;
	
	private Double mafThreshold;
	private List<String> lookUpGenes;
	
	
	
	// custom filter class
	private String customCol1;
	private String customCol2;
	private String customCol3;
	private String customCol4;
	
	private String filterType1;
	private String filterType2;
	private String filterType3;
	private String filterType4;
	
	private String filterValue1;
	private String filterValue2;
	private String filterValue3;
	private String filterValue4;
	
	
	
	private ObservableList<String> filterTypeChoiceList = FXCollections.observableArrayList("greater", "greater equal", "less", "less equal", "contains", "matches");
	
	
	
	
	private FilterSettings () {}
	
	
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
	public String getDiseaseName() {
		return diseaseName;
	}




	/**
	 * @param disease the disease to set
	 */
	public void setDiseaseName(String disease) {
		this.diseaseName = disease;
	}




	/**
	 * @return the panel
	 */
	public String getPanelName() {
		return panelName;
	}




	/**
	 * @param panel the panel to set
	 */
	public void setPanelName(String panel) {
		this.panelName = panel;
	}



	/**
	 * @return the mafThreshold
	 */
	public String getMafThresholdAsString() {
		
		if (mafThreshold != null) {
			return String.valueOf(mafThreshold);
		} else {
			return "";
		}
	}
	
	

	/**
	 * @return the mafThreshold
	 */
	public Double getMafThreshold() {
		return mafThreshold;
	}




	/**
	 * @param mafThreshold the mafThreshold to set
	 */
	public void setMafThresholdAsString(String mafThreshold) {
		
		if ( mafThreshold != null && !mafThreshold.isEmpty()) {
			try {
				this.mafThreshold = Double.valueOf(mafThreshold);
			} catch (NumberFormatException e) {
				this.mafThreshold = null;
				
				Alert alert = new Alert(AlertType.WARNING);
				alert.setTitle("Warning");
				alert.setHeaderText(null);
				alert.setContentText("MAF is not set correctly");
				alert.show();
			}
		} else {
			this.mafThreshold = null;
		}
	}


	/**
	 * @param mafThreshold the mafThreshold to set
	 */
	public void setMafThreshold(Double mafThreshold) {
		this.mafThreshold = mafThreshold;
	}
	
	


	/**
	 * @return the lookUpGenes
	 */
	public List<String> getLookUpGenes() {
		return lookUpGenes;
	}


	
	/**
	 * @return the lookUpGenes as String
	 */
	public String getLookUpGenesAsString() {
		
		if (lookUpGenes != null) {
			return String.join(";", lookUpGenes);
		} else {
			return "";
		}
	}
	
	


	/**
	 * @param lookUpGenes the lookUpGenes to set
	 */
	public void setLookUpGenes(List<String> lookUpGenes) {
		if (lookUpGenes != null) {
			lookUpGenes.replaceAll(String::toUpperCase);
		}
		this.lookUpGenes = lookUpGenes;
	}









	
	
	
	
	//////// custom filter settings


	/**
	 * @return the filterType1
	 */
	public String getFilterType1() {
		return filterType1;
	}



	/**
	 * @param filterType1 the filterType1 to set
	 */
	public void setFilterType1(String filterType1) {
		this.filterType1 = filterType1;
	}


	/**
	 * @return the filterType2
	 */
	public String getFilterType2() {
		return filterType2;
	}



	/**
	 * @param filterType2 the filterType2 to set
	 */
	public void setFilterType2(String filterType2) {
		this.filterType2 = filterType2;
	}


	/**
	 * @return the filterType3
	 */
	public String getFilterType3() {
		return filterType3;
	}



	/**
	 * @param filterType3 the filterType3 to set
	 */
	public void setFilterType3(String filterType3) {
		this.filterType3 = filterType3;
	}


	/**
	 * @return the filterType4
	 */
	public String getFilterType4() {
		return filterType4;
	}


	/**
	 * @param filterType4 the filterType4 to set
	 */
	public void setFilterType4(String filterType4) {
		this.filterType4 = filterType4;
	}



	/**
	 * @return the filterValue1
	 */
	public String getFilterValue1() {
		return filterValue1;
	}



	/**
	 * @param filterValue1 the filterValue1 to set
	 */
	public void setFilterValue1(String filterValue1) {
		this.filterValue1 = filterValue1;
	}


	
	/**
	 * @return the filterValue2
	 */
	public String getFilterValue2() {
		return filterValue2;
	}



	/**
	 * @param filterValue2 the filterValue2 to set
	 */
	public void setFilterValue2(String filterValue2) {
		this.filterValue2 = filterValue2;
	}



	/**
	 * @return the filterValue3
	 */
	public String getFilterValue3() {
		return filterValue3;
	}


	/**
	 * @param filterValue3 the filterValue3 to set
	 */
	public void setFilterValue3(String filterValue3) {
		this.filterValue3 = filterValue3;
	}



	/**
	 * @return the filterValue4
	 */
	public String getFilterValue4() {
		return filterValue4;
	}



	/**
	 * @param filterValue4 the filterValue4 to set
	 */
	public void setFilterValue4(String filterValue4) {
		this.filterValue4 = filterValue4;
	}






	/**
	 * @return the customCol1
	 */
	public String getCustomCol1() {
		return customCol1;
	}




	/**
	 * @param customCol1 the customCol1 to set
	 */
	public void setCustomCol1(String customCol1) {
		this.customCol1 = customCol1;
	}





	/**
	 * @return the customCol2
	 */
	public String getCustomCol2() {
		return customCol2;
	}





	/**
	 * @param customCol2 the customCol2 to set
	 */
	public void setCustomCol2(String customCol2) {
		this.customCol2 = customCol2;
	}



	/**
	 * @return the customCol3
	 */
	public String getCustomCol3() {
		return customCol3;
	}



	/**
	 * @param customCol3 the customCol3 to set
	 */
	public void setCustomCol3(String customCol3) {
		this.customCol3 = customCol3;
	}



	/**
	 * @return the customCol4
	 */
	public String getCustomCol4() {
		return customCol4;
	}




	/**
	 * @param customCol4 the customCol4 to set
	 */
	public void setCustomCol4(String customCol4) {
		this.customCol4 = customCol4;
	}







	/**
	 * @return the filterTypeChoiceList
	 */
	public ObservableList<String> getFilterTypeChoiceList() {
		return filterTypeChoiceList;
	}






	/**
	 * @return the lowImpact
	 */
	public boolean isLowImpact() {
		return lowImpact;
	}






	/**
	 * @param lowImpact the lowImpact to set
	 */
	public void setLowImpact(boolean lowImpact) {
		this.lowImpact = lowImpact;
	}


	/**
	 * @return the filterPanel
	 */
	public boolean isFilterPanel() {
		return filterPanel;
	}


	/**
	 * @param filterPanel the filterPanel to set
	 */
	public void setFilterPanel(boolean filterPanel) {
		this.filterPanel = filterPanel;
	}


	/**
	 * @return the applyMoi
	 */
	public boolean isApplyMoi() {
		return applyMoi;
	}


	/**
	 * @param applyMoi the applyMoi to set
	 */
	public void setApplyMoi(boolean applyMoi) {
		this.applyMoi = applyMoi;
	}



	
	
	
	
	
	
	
	
	
	
	
	
	
}
