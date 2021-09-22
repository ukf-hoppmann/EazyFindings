package de.hoppmann.gui.controller.clinicalInformation;

import java.net.URL;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.function.UnaryOperator;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import javax.annotation.CheckForNull;

import org.apache.commons.lang3.ObjectUtils;
import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.clinicalInformation.ClinicInfoDB;
import de.hoppmann.databases.dataDB.clinicalInformation.NephroClinicInfo;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.generalOprations.CheckValues;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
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
	@FXML private TextField serumAlbuminField;
	@FXML private ComboBox<String> serumAlbuminCatagoryBox;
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
		serumAlbuminField.setText(CheckValues.doubleToString(nephroClinicInfo.getSerumAlbumin()));
		serumAlbuminCatagoryBox.setValue(CheckValues.checkNull(nephroClinicInfo.getSerumAlbuminCatagory()));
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
		nephroClinicInfo.setSerumAlbumin(CheckValues.stringToDouble(serumAlbuminField.getText()));
		nephroClinicInfo.setSerumAlbuminCatagory(serumAlbuminCatagoryBox.getValue());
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
		Double serumCrea = CheckValues.stringToDouble(serumCreaField.getText());
		Integer age = CheckValues.stringToInt(ageField.getText());
		String sex = sexBox.getValue();
		Boolean isBlack = africanAcnicityBox.isSelected();
		
		Double k = null;
		Double alpha = null;
		
		if (Stream.of(serumCrea, age, sex, isBlack).anyMatch(x -> x == null))
			return;
		
		if (sex.equals("F")) {
			k = 0.7;
			alpha = -0.329;
		} else if (sex.equals("M")) {
			k = 0.9;
			alpha = -0.411;
		}
		
		double egfr = 141 
				* Math.pow(Math.min(serumCrea/k, 1), alpha) 
				* Math.pow(Math.max(serumCrea/k, 1), -1.209)
				* Math.pow(0.993, age);
		if (sex == "F")
			egfr = egfr * 1.018;
		if (isBlack)
			egfr = egfr * 1.159;
		
		egfrField.setText(CheckValues.doubleToString(egfr));
	}
	
	
	
	
	@FXML
	private void okButtonAction () {
		retrieveEntries();
		DbConnectionHolder.getInstance().getClinicInfoDB().persist(nephroClinicInfo);
		cancelButtonAction();
	}
	
		
	
	
	
	@FXML
	private void cancelButtonAction () {
		Stage stage = (Stage) serumCreaField.getScene().getWindow();
		stage.close();
	}
	
	
	private TextFormatter<String> createDoubleFormatter() {
		Pattern doublePattern = Pattern.compile("\\d*|\\d+\\.\\d*");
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
		ClinicInfoDB clinDB = DbConnectionHolder.getInstance().getClinicInfoDB();
		
		nephroClinicInfo = clinDB.getNephorClinicInfo(patInfo) == null ? new NephroClinicInfo() : clinDB.getNephorClinicInfo(patInfo);
		nephroClinicInfo.setPatientInfo(patInfo);
		fillFields();
	}
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		serumCreaField.setTextFormatter(createDoubleFormatter());
		ageField.setTextFormatter(createIntFormatter());
		egfrField.setTextFormatter(createDoubleFormatter());
		proteinUriaField.setTextFormatter(createDoubleFormatter());
		serumAlbuminField.setTextFormatter(createDoubleFormatter());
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
		
		serumAlbuminCatagoryBox.getItems().addAll("Normal","Hypoalbuminimia");
		
		serumAlbuminField.textProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				Double d = CheckValues.stringToDouble(newValue);
				if (d == null)
					serumAlbuminCatagoryBox.getSelectionModel().clearSelection();
				else if (d >= 3.5)
					serumAlbuminCatagoryBox.getSelectionModel().select("Normal");
				else if (d < 3.5)
					serumAlbuminCatagoryBox.getSelectionModel().select("Hypoalbuminimia");
				else
					serumAlbuminCatagoryBox.getSelectionModel().clearSelection();
			}
		});
		
		
		
		
		proteinUriaCatagoryBox.getItems().addAll("Normal", "Subnephrotic", "Nephrotic");
		proteinUriaField.textProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				Double d = CheckValues.stringToDouble(newValue);
				if (d == null)
					proteinUriaCatagoryBox.getSelectionModel().clearSelection();
				else if (d < 0.5)
					proteinUriaCatagoryBox.setValue("Normal");
				else if (d >= 0.5 && d <= 3.5)
					proteinUriaCatagoryBox.setValue("Subnephrotic");
				else if (d > 3.5)
					proteinUriaCatagoryBox.setValue("Nephrotic");
				else
					proteinUriaCatagoryBox.getSelectionModel().clearSelection();
			}
		});
		
		
		
	}


}
