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

	private boolean variantInOtherPatients = false;

	private String indexIdCol;
	private String paternalIdCol;
	private String maternalIdCol;

	private boolean filterPanel = false;
	private boolean applyMoi = false;
	private boolean stringentMoi = false;
	private String diseaseName;
	private String panelName;

	private Double publicMafThreshold = 0.01;
	private Double ownMafThreshold;
	private boolean removeArtifacts;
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



	private ObservableList<String> filterTypeChoiceList = FXCollections.observableArrayList(
			"greater", "greater equal", "less", "less equal", 
			"contains", "matches", "contains not", "matches not");




	private FilterSettings () {}


	public static synchronized FilterSettings getInstance () {
		if (FilterSettings.instance == null) {
			FilterSettings.instance = new FilterSettings();
		}

		return FilterSettings.instance;
	}


	public void clear () {
		FilterSettings.instance = new FilterSettings();
	}



	private void mafAlert () {
		Alert alert = new Alert(AlertType.WARNING);
		alert.setTitle("Warning");
		alert.setHeaderText(null);
		alert.setContentText("MAF is not set correctly");
		alert.show();
	}



	public boolean isDominant() {
		return dominant;
	}

	public void setDominant(boolean dominant) {
		this.dominant = dominant;
	}

	public boolean isRecessive() {
		return recessive;
	}

	public void setRecessive(boolean recessive) {
		this.recessive = recessive;
	}

	public boolean isCompHet() {
		return compHet;
	}

	public void setCompHet(boolean compHet) {
		this.compHet = compHet;
	}

	public boolean isHighImpact() {
		return highImpact;
	}

	public void setHighImpact(boolean highImpact) {
		this.highImpact = highImpact;
	}

	public boolean isMedImpact() {
		return medImpact;
	}

	public void setMedImpact(boolean medImpact) {
		this.medImpact = medImpact;
	}

	public boolean isTrio() {
		return trio;
	}

	public void setTrio(boolean trio) {
		this.trio = trio;
	}

	public boolean isDeNovo() {
		return deNovo;
	}

	public void setDeNovo(boolean deNovo) {
		this.deNovo = deNovo;
	}

	public boolean isPaternalInheritance() {
		return paternalInheritance;
	}

	public void setPaternalInheritance(boolean paternalInheritance) {
		this.paternalInheritance = paternalInheritance;
	}

	public boolean isMaternalInheritance() {
		return maternalInheritance;
	}

	public void setMaternalInheritance(boolean maternalInheritance) {
		this.maternalInheritance = maternalInheritance;
	}

	public String getIndexIdCol() {
		return indexIdCol;
	}

	public void setIndexIdCol(String indexIdCol) {
		this.indexIdCol = indexIdCol;
	}

	public String getPaternalIdCol() {
		return paternalIdCol;
	}

	public void setPaternalIdCol(String paternalIdCol) {
		this.paternalIdCol = paternalIdCol;
	}

	public String getMaternalIdCol() {
		return maternalIdCol;
	}

	public void setMaternalIdCol(String maternalIdCol) {
		this.maternalIdCol = maternalIdCol;
	}

	public String getDiseaseName() {
		return diseaseName;
	}

	public void setDiseaseName(String disease) {
		this.diseaseName = disease;
	}

	public String getPanelName() {
		return panelName;
	}

	public void setPanelName(String panel) {
		this.panelName = panel;
	}

	public String getPublicMafThresholdAsString() {

		if (publicMafThreshold != null) {
			return String.valueOf(publicMafThreshold);
		} else {
			return "";
		}
	}

	public Double getPublicMafThreshold() {
		return publicMafThreshold;
	}

	public void setPublicMafThresholdAsString(String publicMafThresholdString) {

		if ( publicMafThresholdString != null && !publicMafThresholdString.isEmpty()) {
			try {
				this.publicMafThreshold = Double.valueOf(publicMafThresholdString);
			} catch (NumberFormatException e) {
				this.publicMafThreshold = null;
				mafAlert();
			}
		} else {
			this.publicMafThreshold = null;
		}
	}

	public void setPublicMafThreshold(Double mafThreshold) {
		this.publicMafThreshold = mafThreshold;
	}

	public List<String> getLookUpGenes() {
		return lookUpGenes;
	}

	public String getLookUpGenesAsString() {

		if (lookUpGenes != null) {
			return String.join(";", lookUpGenes);
		} else {
			return "";
		}
	}

	public void setLookUpGenes(List<String> lookUpGenes) {
		if (lookUpGenes != null) {
			lookUpGenes.replaceAll(String::toUpperCase);
		}
		this.lookUpGenes = lookUpGenes;
	}


	public boolean isLowImpact() {
		return lowImpact;
	}

	public void setLowImpact(boolean lowImpact) {
		this.lowImpact = lowImpact;
	}

	public boolean isFilterPanel() {
		return filterPanel;
	}

	public void setFilterPanel(boolean filterPanel) {
		this.filterPanel = filterPanel;
	}

	public boolean isApplyMoi() {
		return applyMoi;
	}

	public void setApplyMoi(boolean applyMoi) {
		this.applyMoi = applyMoi;
	}

	public boolean isStringentMoi() {
		return stringentMoi;
	}

	public void setStringentMoi(boolean stringentMoi) {
		this.stringentMoi = stringentMoi;
	}


	public boolean isVariantInOtherPatients() {
		return variantInOtherPatients;
	}


	public void setVariantInOtherPatients(boolean variantInOtherPatients) {
		this.variantInOtherPatients = variantInOtherPatients;
	}


	public Double getOwnMafThreshold() {
		return ownMafThreshold;
	}

	public String getOwnMafThresholdAsString() {

		if (ownMafThreshold != null) {
			return String.valueOf(ownMafThreshold);
		} else {
			return "";
		}
	}

	public void setOwnMafThreshold(Double ownMafThreshold) {
		this.ownMafThreshold = ownMafThreshold;
	}

	public void setOwnMafThresholdAsString(String publicMafThresholdString) {

		if ( publicMafThresholdString != null && !publicMafThresholdString.isEmpty()) {
			try {
				this.ownMafThreshold = Double.valueOf(publicMafThresholdString);
			} catch (NumberFormatException e) {
				this.ownMafThreshold = null;
				mafAlert();
			}
		} else {
			this.ownMafThreshold = null;
		}
	}

	public boolean isRemoveArtifacts() {
		return removeArtifacts;
	}


	public void setRemoveArtifacts(boolean removeArtifacts) {
		this.removeArtifacts = removeArtifacts;
	}










	//////// custom filter settings


	public ObservableList<String> getFilterTypeChoiceList() {
		return filterTypeChoiceList;
	}



	public String getCustomCol1() {
		return customCol1;
	}


	public void setCustomCol1(String customCol1) {
		this.customCol1 = customCol1;
	}


	public String getCustomCol2() {
		return customCol2;
	}


	public void setCustomCol2(String customCol2) {
		this.customCol2 = customCol2;
	}


	public String getCustomCol3() {
		return customCol3;
	}


	public void setCustomCol3(String customCol3) {
		this.customCol3 = customCol3;
	}


	public String getCustomCol4() {
		return customCol4;
	}


	public void setCustomCol4(String customCol4) {
		this.customCol4 = customCol4;
	}


	public String getFilterType1() {
		return filterType1;
	}


	public void setFilterType1(String filterType1) {
		this.filterType1 = filterType1;
	}


	public String getFilterType2() {
		return filterType2;
	}


	public void setFilterType2(String filterType2) {
		this.filterType2 = filterType2;
	}


	public String getFilterType3() {
		return filterType3;
	}


	public void setFilterType3(String filterType3) {
		this.filterType3 = filterType3;
	}


	public String getFilterType4() {
		return filterType4;
	}


	public void setFilterType4(String filterType4) {
		this.filterType4 = filterType4;
	}


	public String getFilterValue1() {
		return filterValue1;
	}


	public void setFilterValue1(String filterValue1) {
		this.filterValue1 = filterValue1;
	}


	public String getFilterValue2() {
		return filterValue2;
	}


	public void setFilterValue2(String filterValue2) {
		this.filterValue2 = filterValue2;
	}


	public String getFilterValue3() {
		return filterValue3;
	}


	public void setFilterValue3(String filterValue3) {
		this.filterValue3 = filterValue3;
	}


	public String getFilterValue4() {
		return filterValue4;
	}


	public void setFilterValue4(String filterValue4) {
		this.filterValue4 = filterValue4;
	}


}
