/**
 * 
 */
package de.hoppmann.gui.modelsAndData;

import java.util.LinkedList;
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
	private boolean homRecDeNovo = false;
	private boolean paternalInheritance = false;
	private boolean maternalInheritance = false;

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
	private Double readDepth;
	private boolean excludeMissingDepth;
	
	private boolean hemiDenovo;





	// custom filter class
	List<CustomFilterData> customFilterList = new LinkedList<FilterSettings.CustomFilterData>();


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








	public class CustomFilterData {

		String columnName = "";
		String filterType = "";
		String filterValue = "";

		public CustomFilterData() {}



		public CustomFilterData(String columnName, String filterType, String filterValue) {
			super();
			this.columnName = columnName;
			this.filterType = filterType;
			this.filterValue = filterValue;
		}



		public String getColumnName() {
			return columnName;
		}
		public void setColumnName(String columnName) {
			this.columnName = columnName;
		}
		public String getFilterType() {
			return filterType;
		}
		public void setFilterType(String filterType) {
			this.filterType = filterType;
		}
		public String getFilterValue() {
			return filterValue;
		}
		public void setFilterValue(String filterValue) {
			this.filterValue = filterValue;
		}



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

	public boolean isHomRecDeNovo() {
		return homRecDeNovo;
	}

	public void setHomRecDeNovo(boolean homRecDeNovo) {
		this.homRecDeNovo = homRecDeNovo;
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

		if (publicMafThresholdString != null && !publicMafThresholdString.isEmpty()) {
			try {
				publicMafThresholdString = publicMafThresholdString.replace(",", ".");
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

	public void setOwnMafThresholdAsString(String ownMafThresholdString) {

		if (ownMafThresholdString != null && !ownMafThresholdString.isEmpty()) {
			try {
				ownMafThresholdString = ownMafThresholdString.replace(",", ".");
				this.ownMafThreshold = Double.valueOf(ownMafThresholdString);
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

	public boolean isHemiDenovo() {
		return hemiDenovo;
	}

	public void setHemiDenovo(boolean hemiDenovo) {
		this.hemiDenovo = hemiDenovo;
	}

	public Double getReadDepth() {
		return readDepth;
	}


	public void setReadDepth(Double readDepth) {
		this.readDepth = readDepth;
	}


	public boolean isExcludeMissingDepth() {
		return excludeMissingDepth;
	}


	public void setExcludeMissingDepth(boolean excludeMissingDepth) {
		this.excludeMissingDepth = excludeMissingDepth;
	}

	//////// custom filter settings

	


	public ObservableList<String> getFilterTypeChoiceList() {
		return filterTypeChoiceList;
	}

	public List<CustomFilterData> getCustomFilterList() {
		return customFilterList;
	}

	public void setCustomFilterList(List<CustomFilterData> customFilterList) {
		this.customFilterList = customFilterList;
	}

	public void addCustomFilterData(String columnName, String filterType, String filterValue) {
		if (customFilterList == null) {
			customFilterList = new LinkedList<FilterSettings.CustomFilterData>();
		}
		customFilterList.add(new CustomFilterData(columnName, filterType, filterValue));
	}

}
