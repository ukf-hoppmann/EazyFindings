package de.hoppmann.gui.controller.clinicalInformation;

import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.function.UnaryOperator;
import java.util.regex.Pattern;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.clinicalInformation.NephroClinicInfo;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.generalOprations.CheckValues;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;


/**
 * 
 * @author hoppmann
 *
 *
 *	Class controlling the GUI of the nephological clinic informations
 *
 *	The eGFR is estimated using the CKD-Epi formular
 *
 */

public class NephroClinicInfosViewController implements Initializable{

	private NephroClinicInfo nephroClinicInfo;
	
	@FXML private AnchorPane rootPane;
	@FXML private TextField serumCreaField;
	@FXML private TextField ageField;
	@FXML private ComboBox<String> sexBox;
	@FXML private TextField ancestryField;
	@FXML private TextField egfrField;
	@FXML private TextField proteinUriaField;
	@FXML private ComboBox<String> proteinUriaCatagoryBox;
	@FXML private TextField extraClinicalField;
	@FXML private CheckBox africanAcnicityBox;
	@FXML private CheckBox hematoriaBox;
	@FXML private CheckBox hypertensionBox;
	@FXML private TextArea notesArea;
	@FXML private CheckBox responseSteroidBox;
	@FXML private CheckBox responseOtherBox;
	@FXML private TextField responseOtherField;
	@FXML private ComboBox<String> renalBiopsyBox;
	@FXML private ComboBox<String> renalUltrasoundBox;
	
	private List<String> possibleGenders = Arrays.asList(new String[] {"M", "F"});
	private SortedSet<String> renalBiopsyChoices = new TreeSet<>();
	private SortedSet<String> renalUltrasoundChoices = new TreeSet<String>();
			
	
	
	
	private void fillFields() {
		serumCreaField.setText(CheckValues.doubleToString(nephroClinicInfo.getSerumCreatinine()));
		ageField.setText(CheckValues.intToString(nephroClinicInfo.getAge()));
		sexBox.getSelectionModel().select(CheckValues.checkNull(nephroClinicInfo.getSex()));
		ancestryField.setText(CheckValues.checkNull(nephroClinicInfo.getAncestry()));
		egfrField.setText(CheckValues.doubleToString(nephroClinicInfo.getEgfr()));
		proteinUriaField.setText(CheckValues.doubleToString(nephroClinicInfo.getProteinUria()));
		proteinUriaCatagoryBox.setValue(CheckValues.checkNull(nephroClinicInfo.getProteinUriaCatagory()));
		extraClinicalField.setText(CheckValues.checkNull(nephroClinicInfo.getExtraclinical()));
		africanAcnicityBox.setSelected(CheckValues.checkNull(nephroClinicInfo.getAfricanAcnicity()));
		hematoriaBox.setSelected(CheckValues.checkNull(nephroClinicInfo.getHematoria()));
		hypertensionBox.setSelected(CheckValues.checkNull(nephroClinicInfo.getHyperstension()));
		notesArea.setText(CheckValues.addNewLine(nephroClinicInfo.getNotes()));
		responseSteroidBox.setSelected(CheckValues.checkNull(nephroClinicInfo.getResponseSterioid()));
		responseOtherBox.setSelected(CheckValues.checkNull(nephroClinicInfo.getResponseOther()));
		responseOtherField.setText(CheckValues.checkNull(nephroClinicInfo.getResponseOtherText()));
		renalBiopsyBox.setValue(CheckValues.checkNull(nephroClinicInfo.getRenalBiopsy()));
		renalUltrasoundBox.setValue(CheckValues.checkNull(nephroClinicInfo.getRenalUltrasound()));
	}
	
	
	
	
	private void retrieveEntries () {
		nephroClinicInfo.setSerumCreatinine(CheckValues.stringToDouble(serumCreaField.getText()));
		nephroClinicInfo.setAge(CheckValues.stringToInt(ageField.getText()));
		nephroClinicInfo.setSex(sexBox.getValue());
		nephroClinicInfo.setAncestry(ancestryField.getText());
		nephroClinicInfo.setEgfr(CheckValues.stringToDouble(egfrField.getText()));
		nephroClinicInfo.setProteinUria(CheckValues.stringToDouble(proteinUriaField.getText()));
		nephroClinicInfo.setProteinUriaCatagory(proteinUriaCatagoryBox.getValue());
		nephroClinicInfo.setExtraclinical(extraClinicalField.getText());
		nephroClinicInfo.setAfricanAcnicity(africanAcnicityBox.isSelected());
		nephroClinicInfo.setHematoria(hematoriaBox.isSelected());
		nephroClinicInfo.setHyperstension(hypertensionBox.isSelected());
		nephroClinicInfo.setNotes(CheckValues.replaceNewLine(notesArea.getText()));
		nephroClinicInfo.setResponseSterioid(responseSteroidBox.isSelected());
		nephroClinicInfo.setResponseOther(responseOtherBox.isSelected());
		nephroClinicInfo.setResponseOtherText(responseOtherField.getText());
		nephroClinicInfo.setRenalBiopsy(renalBiopsyBox.getValue());
		nephroClinicInfo.setRenalUltrasound(renalUltrasoundBox.getValue());
	}
	
	
	@FXML
	private void estimateEgfrButtonAction() {
		
	}
	
	
	
	private boolean validityChecks() {
		boolean valid = responseOtherBox.isSelected() && (responseOtherField.getText() != null && !responseOtherField.getText().equals("")) ? true : false;
		return valid;
	}
	
	
	@FXML
	private void okButtonAction () {
		retrieveEntries();
		if (validityChecks())
			DbConnectionHolder.getInstance().getClinicInfoDB().persist(nephroClinicInfo);
		cancelButtonAction();
	}
	
		
	
	
	
	@FXML
	private void cancelButtonAction () {
		Stage stage = (Stage) serumCreaField.getScene().getWindow();
		stage.close();
	}
	
	
	private TextFormatter<String> createDoubleFormatter() {
		Pattern doublePattern = Pattern.compile("\\d*|\\d+\\,\\d*");
		return new TextFormatter<String>((UnaryOperator<TextFormatter.Change>) change -> {
		    return doublePattern.matcher(change.getControlNewText()).matches() ? change : null;
		});
	}
	
	
	private TextFormatter<String> createIntFormatter () {
		Pattern intPattern = Pattern.compile("\\d*");
		return new TextFormatter<String>((UnaryOperator<TextFormatter.Change>) change -> {
		    return intPattern.matcher(change.getControlNewText()).matches() ? change : null;
		});
		
	}
	
	
	
	public void init(PatientInfo patInfo) {
		nephroClinicInfo = patInfo.getNephroClinicInfo() == null ? new NephroClinicInfo() : patInfo.getNephroClinicInfo();
		nephroClinicInfo.setPatientInfo(patInfo);
		fillFields();
	}
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		serumCreaField.setTextFormatter(createDoubleFormatter());
		ageField.setTextFormatter(createIntFormatter());
		egfrField.setTextFormatter(createDoubleFormatter());
		proteinUriaField.setTextFormatter(createDoubleFormatter());
		sexBox.getItems().addAll(possibleGenders);
		rootPane.setOnKeyPressed(event -> {
			if (event.getCode() == KeyCode.ENTER)
				okButtonAction();
		});
		
		renalUltrasoundChoices.addAll(DbConnectionHolder.getInstance().getClinicInfoDB().getRenalUltrasoundChoices());
		renalUltrasoundBox.getItems().addAll(renalUltrasoundChoices);
		renalUltrasoundBox.setEditable(true);
		TextFields.bindAutoCompletion(renalUltrasoundBox.getEditor(), renalUltrasoundChoices);
		
		renalBiopsyChoices.addAll(DbConnectionHolder.getInstance().getClinicInfoDB().getRenalBiobsyChoices());
		renalBiopsyBox.getItems().addAll(renalBiopsyChoices);
		renalBiopsyBox.setEditable(true);
		TextFields.bindAutoCompletion(renalBiopsyBox.getEditor(), renalBiopsyChoices);
		
	}


}
