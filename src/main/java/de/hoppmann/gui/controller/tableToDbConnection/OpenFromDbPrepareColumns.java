package de.hoppmann.gui.controller.tableToDbConnection;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.addRetrieveVariantDB.ILoadInformation;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import de.hoppmann.databases.dataDB.variants.VariantDB;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class OpenFromDbPrepareColumns implements ILoadInformation {
	
	
	
	private ComboBox<String> patIdBox = new ComboBox<String>();
	private ChoiceBox<String> runNumberBox = new ChoiceBox<String>();
	private TextField mafField = new TextField();
	private ChoiceBox<String> impactBox = new ChoiceBox<String>();
	private PatientInfo patInfo;
	private RunInfo runInfo;
	private Double mafFilter = 0.01;
	private String impact = "LOW";
	private List<String> patIdList = new LinkedList<String>();
	private List<String> runNumberList;
	private Map<String, PatientInfo> patIdPatInfoMap = new HashMap<String, PatientInfo>();
	private Map<String, RunInfo> runNumberRunInfoMap = new HashMap<String, RunInfo>();
	private TableView<OpenFromDbPrepareColumns> tableView;
	private Set<String> geneSet = null;
	
	
	public OpenFromDbPrepareColumns (TableView<OpenFromDbPrepareColumns> tableView) {
		this.tableView = tableView;
		addListener();
		loadPatInfo();
		preparePatIdBox();
		prepareImpactBox();
		prepareMafFilterField();
	}
	
	
	
	
	private void addListener () {
		
		patIdBox.valueProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				if (patIdList.contains(newValue)) {
					patInfo = patIdPatInfoMap.get(newValue);
					loadRunInfo();
					prepareRunNumberBox();
				}
			}
		});
		
		
		runNumberBox.valueProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				runInfo = runNumberRunInfoMap.get(newValue);
			}
		});
		
		mafField.focusedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				if (oldValue ) {
					try {
						mafFilter = Double.valueOf(mafField.getText().replace(",", "."));
					} catch (Exception e) {
						Alert alert = new Alert(AlertType.WARNING);
						alert.setHeaderText(null);
						alert.setContentText("You entered a non numeric number. Please correct!");
					}
				}
			}
		});
		
		impactBox.valueProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				impact = newValue;
			}
		});
	}

	
	
	
	
	
	
	
	
	
	private void loadPatInfo () {
		patIdPatInfoMap = new HashMap<String, PatientInfo>();
		List<PatientInfo> patInfoList = DbConnectionHolder.getInstance().getSeqManagerDB().getPatientInfoList();
		for (PatientInfo curPat : patInfoList) {
			patIdPatInfoMap.put(curPat.getFid() + "_" + curPat.getIid(), curPat);
		}
		patIdList = new LinkedList<String>(patIdPatInfoMap.keySet());
		Collections.sort(patIdList);
	}
	
	
	
	private void loadRunInfo () {
		List<RunInfo> runInfoList = DbConnectionHolder.getInstance().getSeqManagerDB().getRunInfoList(patInfo);
		runNumberList = new LinkedList<String>();
		VariantDB varDb = DbConnectionHolder.getInstance().getVariantsDB();
		for (RunInfo curRun : runInfoList) {
			if (varDb.patientHasVariants(patInfo, curRun)) {
				runNumberRunInfoMap.put(curRun.getRunNumber(), curRun);
				runNumberList.add(curRun.getRunNumber());
			}
		}
		Collections.sort(runNumberList);
	}
	
	
	
	private void preparePatIdBox () {
		patIdBox.getItems().clear();
		patIdBox.getItems().addAll(patIdList);
		patIdBox.setEditable(true);
		TextFields.bindAutoCompletion(patIdBox.getEditor(), patIdList);
		patIdBox.prefWidthProperty().bind(tableView.widthProperty().divide(4));
	}
	
	
	
	private void prepareRunNumberBox () {
		runNumberBox.getItems().clear();
		runNumberBox.getItems().addAll(runNumberList);
		runNumberBox.getSelectionModel().selectLast();
		runNumberBox.prefWidthProperty().bind(tableView.widthProperty().divide(4));
	}

	
	private void prepareMafFilterField() {
		mafField.setText("0.01");
		mafField.prefWidthProperty().bind(tableView.widthProperty().divide(4));
		mafField.setEditable(true);
	}
	
	
	
	private void prepareImpactBox () {
		List<String> possibleChoices = new LinkedList<String>();
		possibleChoices.add("HIGH");
		possibleChoices.add("MED");
		possibleChoices.add("LOW");
		
		impactBox.getItems().clear();
		impactBox.getItems().addAll(possibleChoices);
		impactBox.getSelectionModel().select("MED");
		impactBox.prefWidthProperty().bind(tableView.widthProperty().divide(4));
	}
	
	
	

	
	public String getPatId () {
		return patIdBox.getValue();
	}

	public PatientInfo getPatInfo() {
		return patInfo;
	}

	public void setPatInfo(PatientInfo patInfo) {
		this.patInfo = patInfo;
	}

	public RunInfo getRunInfo() {
		return runInfo;
	}

	public void setRunInfo(RunInfo runInfo) {
		this.runInfo = runInfo;
	}

	public ComboBox<String> getPatIdBox() {
		return patIdBox;
	}

	public void setPatIdBox(ComboBox<String> patIdBox) {
		this.patIdBox = patIdBox;
	}

	public ChoiceBox<String> getRunNumberBox() {
		return runNumberBox;
	}

	public void setRunNumberBox(ChoiceBox<String> runNumberBox) {
		this.runNumberBox = runNumberBox;
	}

	public TextField getMafField() {
		return mafField;
	}

	public void setMafField(TextField mafField) {
		this.mafField = mafField;
	}

	public ChoiceBox<String> getImpactBox() {
		return impactBox;
	}

	public void setImpactBox(ChoiceBox<String> impactBox) {
		this.impactBox = impactBox;
	}

	public Double getMafFilter() {
		return mafFilter;
	}

	public void setMafFilter(Double mafFilter) {
		this.mafFilter = mafFilter;
	}

	public String getImpact() {
		return impact;
	}

	public void setImpact(String impact) {
		this.impact = impact;
	}
	public Set<String> getGeneSet() {
		return geneSet;
	}

	
	
	

	

}
