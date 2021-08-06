package de.hoppmann.gui.controller.seqManager;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class PatInfoEntryMaskViewController implements Initializable {

	@FXML private TextField famIdField;
	@FXML private TextField patIdField;
	@FXML private TextField firstNameField;
	@FXML private TextField lastNameField;
	@FXML private TextField pizField;
	@FXML private TextArea notesTextArea;
	@FXML private CheckBox seqBox;
	@FXML private CheckBox filterBox;
	@FXML private CheckBox checksBox;
	@FXML private CheckBox reportBox;
	@FXML private CheckBox validationBox;
	@FXML private CheckBox solvedBox;
	@FXML private CheckBox urgentBox;
	@FXML private CheckBox trioBox;
	@FXML private Button saveButton;
	@FXML private Button cancelButton;
	
	// Report related stuff
	@FXML private TextField refDocNameField;
	@FXML private TextField refDocAddresField;
	@FXML private TextField refDocCityField;
	@FXML private TextField indicationField;
	@FXML private ChoiceBox<String> correspondingPhsicianBox;
	@FXML private ComboBox<String> probeBox;
	@FXML private ComboBox<String> diseaseBox;



	private PatientInfo patInfo;
	private PatInfoViewController patInfoViewController;
	private Boolean newPatient;

	
	
	private void nullAlert () {
		Alert alert = new Alert(AlertType.WARNING);
		alert.setTitle("WARNING:");
		alert.setHeaderText(null);
		alert.setContentText("Family ID and Patient ID can not be left empty!");
		alert.showAndWait();
	}
	
	
	private void entryExistsAlert () {
		Alert alert = new Alert(AlertType.WARNING);
		alert.setTitle("WARNING:");
		alert.setHeaderText(null);
		alert.setContentText("Patient ID already exists.");
		alert.showAndWait();
	}
	
	
	
	private void savePatient() {
		retrievFieldEntries();
		DbConnectionHolder.getInstance().getSeqManagerDB().persist(patInfo);
		if (!newPatient) {
			cancelButtonAction(new ActionEvent());
			patInfoViewController.setPatInfo(patInfo);
		}
	}
	
	
	
	@FXML
	protected boolean saveButtonAction (ActionEvent event) {
		boolean isSaved = true;
		if (patIdField.getText() != null && famIdField.getText() != null) {
			String patId = patIdField.getText().replaceAll("\\s+", "");
			String famId = famIdField.getText().replaceAll("\\s+", "");
			
			// check if patient ID is already in use
			
			if (patId.isEmpty() || famId.isEmpty()) {
				nullAlert();
				isSaved = false;
				
			} else if (newPatient && DbConnectionHolder.getInstance().getSeqManagerDB().patIdExists(famId, patId)) {
				entryExistsAlert();
				isSaved = false;
				
			} else if (!newPatient && DbConnectionHolder.getInstance().getSeqManagerDB().patIdExists(famId, patId)) {
				PatientInfo patInfoToCheck = DbConnectionHolder.getInstance().getSeqManagerDB().getPatInfoByPatId(famId, patId);
				if (patInfoToCheck.getPatientId().equals(patInfo.getPatientId())) {
					savePatient();
				} else {
					entryExistsAlert();
					isSaved = false;
				}
				
			} else {
				savePatient();
			}
		} else {
			nullAlert();
			isSaved = false;
		}
		return isSaved;
	}


	@FXML void cancelButtonAction (ActionEvent event) {

		Stage stage = (Stage) famIdField.getScene().getWindow();
		stage.close();
	}


	private void fillFields () {
		pizField.setText(patInfo.getPiz());
		famIdField.setText(patInfo.getFid());
		patIdField.setText(patInfo.getIid());
		firstNameField.setText(patInfo.getFirstName());
		lastNameField.setText(patInfo.getLastName());
		notesTextArea.setText(CheckValues.addNewLine(patInfo.getNotes()));
		seqBox.setSelected(patInfo.getSequencing());
		filterBox.setSelected(patInfo.getFilter());
		checksBox.setSelected(patInfo.getChecks());
		reportBox.setSelected(patInfo.getReported());
		validationBox.setSelected(patInfo.getValidated());
		solvedBox.setSelected(patInfo.getSolved());
		urgentBox.setSelected(patInfo.getUrgent());
		diseaseBox.getSelectionModel().select(patInfo.getPhenotype());
		trioBox.setSelected(patInfo.getTrio());
		
		refDocNameField.setText(patInfo.getRefDocName());
		refDocAddresField.setText(patInfo.getRefDocAddress());
		refDocCityField.setText(patInfo.getRefgDocCity());
		indicationField.setText(patInfo.getIndication());
		correspondingPhsicianBox.setValue(patInfo.getCorrespondingPhysician());
		probeBox.setValue(patInfo.getProbe());
	}
	
	

	private void retrievFieldEntries() {
		patInfo.setPiz(CheckValues.removeWhiteSpace(pizField.getText()));
		patInfo.setFid(CheckValues.removeWhiteSpace(famIdField.getText()));
		patInfo.setIid(CheckValues.removeWhiteSpace(patIdField.getText()));
		patInfo.setFirstName(CheckValues.checkNull(firstNameField.getText()));
		patInfo.setLastName(CheckValues.checkNull(lastNameField.getText()));
		patInfo.setNotes(CheckValues.replaceNewLine(notesTextArea.getText()));
		patInfo.setSequencing(seqBox.isSelected());
		patInfo.setFilter(filterBox.isSelected());
		patInfo.setChecks(checksBox.isSelected());
		patInfo.setReported(reportBox.isSelected());
		patInfo.setValidated(validationBox.isSelected());
		patInfo.setUrgent(urgentBox.isSelected());
		patInfo.setSolved(solvedBox.isSelected());
		patInfo.setPhenotype(CheckValues.replaceNewLine(diseaseBox.getValue()));
		patInfo.setTrio(trioBox.isSelected());
		
		// Report related
		patInfo.setRefDocName(CheckValues.replaceNewLine(refDocNameField.getText()));
		patInfo.setRefDocAddress(CheckValues.replaceNewLine(refDocAddresField.getText()));
		patInfo.setRefgDocCity(CheckValues.replaceNewLine(refDocCityField.getText()));
		patInfo.setIndication(CheckValues.replaceNewLine(indicationField.getText()));
		patInfo.setCorrespondingPhysician(correspondingPhsicianBox.getValue());
		patInfo.setProbe(CheckValues.replaceNewLine(probeBox.getValue()));
	}


	



	public PatientInfo getPatInfo() {
		if (patInfo.getPatientId() != null) {
			return patInfo;
		} else {
			return null;
		}
	}

	
	public void init(PatInfoViewController patInfoViewController,PatientInfo patInfo, Boolean newPat) {
		this.patInfoViewController = patInfoViewController;
		diseaseBox.setEditable(true);
		this.patInfo = patInfo;
		fillFields();
		this.patInfoViewController = patInfoViewController;
		diseaseBox.setEditable(true);
		this.newPatient = newPat;

		if (newPat) {
			saveButton.setVisible(false);
			cancelButton.setVisible(false);
		}
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {

		famIdField.setOnKeyPressed(event -> {if (event.getCode() == KeyCode.ENTER) {saveButtonAction(new ActionEvent());}});
		patIdField.setOnKeyPressed(event -> {if (event.getCode() == KeyCode.ENTER) {saveButtonAction(new ActionEvent());}});
		firstNameField.setOnKeyPressed(event -> {if (event.getCode() == KeyCode.ENTER) {saveButtonAction(new ActionEvent());}});
		lastNameField.setOnKeyPressed(event -> {if (event.getCode() == KeyCode.ENTER) {saveButtonAction(new ActionEvent());}});
		pizField.setOnKeyPressed(event -> {if (event.getCode() == KeyCode.ENTER) {saveButtonAction(new ActionEvent());}});
		seqBox.setOnKeyPressed(event -> {if (event.getCode() == KeyCode.ENTER) {saveButtonAction(new ActionEvent());}});
		filterBox.setOnKeyPressed(event -> {if (event.getCode() == KeyCode.ENTER) {saveButtonAction(new ActionEvent());}});
		checksBox.setOnKeyPressed(event -> {if (event.getCode() == KeyCode.ENTER) {saveButtonAction(new ActionEvent());}});
		reportBox.setOnKeyPressed(event -> {if (event.getCode() == KeyCode.ENTER) {saveButtonAction(new ActionEvent());}});
		validationBox.setOnKeyPressed(event -> {if (event.getCode() == KeyCode.ENTER) {saveButtonAction(new ActionEvent());}});
		solvedBox.setOnKeyPressed(event -> {if (event.getCode() == KeyCode.ENTER) {saveButtonAction(new ActionEvent());}});
		urgentBox.setOnKeyPressed(event -> {if (event.getCode() == KeyCode.ENTER) {saveButtonAction(new ActionEvent());}});
		trioBox.setOnKeyPressed(event -> {if (event.getCode() == KeyCode.ENTER) {saveButtonAction(new ActionEvent());}});
		diseaseBox.setOnKeyPressed(event -> {if (event.getCode() == KeyCode.ENTER) {saveButtonAction(new ActionEvent());}});
		
	}


}
