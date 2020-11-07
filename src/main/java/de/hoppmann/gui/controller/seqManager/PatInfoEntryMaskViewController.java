package de.hoppmann.gui.controller.seqManager;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class PatInfoEntryMaskViewController implements Initializable {

    @FXML private TextField famIdField = new TextField();
    @FXML private TextField patIdField = new TextField();
    @FXML private TextField firstNameField = new TextField();
    @FXML private TextField lastNameField = new TextField();
    @FXML private TextField pizField;
    @FXML private TextArea notesTextArea = new TextArea();
    @FXML private CheckBox seqBox = new CheckBox();
    @FXML private CheckBox filterBox = new CheckBox();
    @FXML private CheckBox checksBox = new CheckBox();
    @FXML private CheckBox reportBox = new CheckBox();
    @FXML private CheckBox validationBox = new CheckBox();
    @FXML private CheckBox solvedBox = new CheckBox();
    @FXML private CheckBox urgentBox = new CheckBox();
    
	
	private PatientInfo patInfo;
	private PatInfoViewController patInfoViewController;
	
	@FXML
	private void saveButtonAction (ActionEvent event) {
		
		retrievFieldEntries();
		DbConnectionHolder.getInstance().getSeqManagerDB().persist(patInfo);
		cancelButtonAction(new ActionEvent());
		patInfoViewController.setPatInfo(patInfo);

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
		notesTextArea.setText(patInfo.getNotes());
		seqBox.setSelected(patInfo.getSequencing());
		filterBox.setSelected(patInfo.getFilter());
		checksBox.setSelected(patInfo.getChecks());
		reportBox.setSelected(patInfo.getReported());
		validationBox.setSelected(patInfo.getValidated());
		solvedBox.setSelected(patInfo.getSolved());
		urgentBox.setSelected(patInfo.getUrgent());
	}
	
	
	
	private void retrievFieldEntries() {
		patInfo.setPiz(pizField.getText());
		patInfo.setFid(famIdField.getText());
		patInfo.setIid(patIdField.getText());
		patInfo.setFirstName(checkNull(firstNameField.getText()));
		patInfo.setLastName(checkNull(lastNameField.getText()));
		patInfo.setNotes(checkNull(notesTextArea.getText()));
		patInfo.setSequencing(seqBox.isSelected());
		patInfo.setFilter(filterBox.isSelected());
		patInfo.setChecks(checksBox.isSelected());
		patInfo.setReported(reportBox.isSelected());
		patInfo.setValidated(validationBox.isSelected());
		patInfo.setUrgent(urgentBox.isSelected());
		patInfo.setSolved(solvedBox.isSelected());
	}
	
	
	private String checkNull (String string){
		if (string == null) {
			return "";
		} else {
			return string;
		}
	}
	
	
	public void init(PatientInfo patInfo) {
		this.patInfo = patInfo;
		fillFields();
	}
	
	
	
	
	public PatientInfo getPatInfo() {
		if (patInfo.getPatientId() != null) {
			return patInfo;
		} else {
			return null;
		}
	}

	
	public void init(PatInfoViewController patInfoViewController) {
		this.patInfoViewController = patInfoViewController;
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		
	}
	
	
}
