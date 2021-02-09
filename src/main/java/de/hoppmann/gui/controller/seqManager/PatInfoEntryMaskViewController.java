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
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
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
	@FXML private ComboBox<String> diseaseBox;


	private PatientInfo patInfo;
	private PatInfoViewController patInfoViewController;

	
	
	private void nullAlert () {
		Alert alert = new Alert(AlertType.WARNING);
		alert.setTitle("WARNING:");
		alert.setHeaderText(null);
		alert.setContentText("Family ID and Patient ID can not be left empty!");
		alert.showAndWait();
	}
	
	@FXML
	private void saveButtonAction (ActionEvent event) {

		if (patIdField.getText() != null && famIdField.getText() != null) {
			String patId = patIdField.getText().replaceAll("\\s+", "");
			String famId = famIdField.getText().replaceAll("\\s+", "");
			if (patId.isEmpty() || famId.isEmpty()) {
				nullAlert();
			} else {
				retrievFieldEntries();
				DbConnectionHolder.getInstance().getSeqManagerDB().persist(patInfo);
				cancelButtonAction(new ActionEvent());
				patInfoViewController.setPatInfo(patInfo);
			}
		} else {
			nullAlert();
		}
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
		notesTextArea.setText(addNewLine(patInfo.getNotes()));
		seqBox.setSelected(patInfo.getSequencing());
		filterBox.setSelected(patInfo.getFilter());
		checksBox.setSelected(patInfo.getChecks());
		reportBox.setSelected(patInfo.getReported());
		validationBox.setSelected(patInfo.getValidated());
		solvedBox.setSelected(patInfo.getSolved());
		urgentBox.setSelected(patInfo.getUrgent());
		diseaseBox.getSelectionModel().select(patInfo.getPhenotype());
	}
	
	
	private String removeWhiteSpace (String string) {
		string = checkNull(string);
		string = string.replaceAll("\\s+", "");
		return string;
	}
	
	private String replaceNewLine (String string) {
		string = checkNull(string);
		string = string.replaceAll("\n", "<br>");
		return string;
	}
	
	private String addNewLine (String string) {
		string = checkNull(string);
		string = string.replaceAll("<br>", "\n");
		return string;
	}

	private String checkNull (String string){
		if (string == null) {
			return "";
		} else {
			return string;
		}
	}


	private void retrievFieldEntries() {
		patInfo.setPiz(removeWhiteSpace(pizField.getText()));
		patInfo.setFid(removeWhiteSpace(famIdField.getText()));
		patInfo.setIid(removeWhiteSpace(patIdField.getText()));
		patInfo.setFirstName(checkNull(firstNameField.getText()));
		patInfo.setLastName(checkNull(lastNameField.getText()));
		patInfo.setNotes(replaceNewLine(notesTextArea.getText()));
		patInfo.setSequencing(seqBox.isSelected());
		patInfo.setFilter(filterBox.isSelected());
		patInfo.setChecks(checksBox.isSelected());
		patInfo.setReported(reportBox.isSelected());
		patInfo.setValidated(validationBox.isSelected());
		patInfo.setUrgent(urgentBox.isSelected());
		patInfo.setSolved(solvedBox.isSelected());
		patInfo.setPhenotype(replaceNewLine(diseaseBox.getValue()));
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
		diseaseBox.setEditable(true);
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub

	}


}
