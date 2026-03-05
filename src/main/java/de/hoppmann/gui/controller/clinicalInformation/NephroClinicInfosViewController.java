package de.hoppmann.gui.controller.clinicalInformation;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.stream.Stream;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.clinicalInformation.ClinicalInfo;
import de.hoppmann.generalOprations.CheckValues;
import de.hoppmann.generalOprations.PrepareFieldChecks;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;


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

	public NephroClinicInfosViewController() {
		super();
	}

	private ClinicalInfo clinInfo;
	
	@FXML private AnchorPane rootPane;
	@FXML private TextField serumCreaField;
	@FXML private TextField egfrField;
	@FXML private TextField proteinUriaField;
	@FXML private TextField ageField;
	@FXML private ComboBox<String> proteinUriaCatagoryBox;
	@FXML private TextField serumAlbuminField;
	@FXML private ComboBox<String> serumAlbuminCatagoryBox;
	@FXML private TextField extraClinicalField;
	@FXML private CheckBox africanAcnicityBox;
	@FXML private CheckBox hematoriaBox;
	@FXML private CheckBox hypertensionBox;
	@FXML private TextArea notesArea;
	@FXML private RadioButton responseSteroidPositive;
	@FXML private RadioButton responseSteroidNegative;
	@FXML private RadioButton responseSteroidUnknown;
	@FXML private CheckBox responseOtherBox;
	@FXML private TextField responseOtherField;
	@FXML private ComboBox<String> renalBiopsyBox;
	@FXML private ComboBox<String> renalUltrasoundBox;
	
	
	private SortedSet<String> renalBiopsyChoices = new TreeSet<>();
	private SortedSet<String> renalUltrasoundChoices = new TreeSet<String>();
			
	
	
	
	private void fillFields() {
		ageField.setText(CheckValues.intToString(clinInfo.getAge()));
		serumCreaField.setText(CheckValues.doubleToString(clinInfo.getSerumCreatinine()));
		egfrField.setText(CheckValues.doubleToString(clinInfo.getEgfr()));
		proteinUriaField.setText(CheckValues.doubleToString(clinInfo.getProteinUria()));
		proteinUriaCatagoryBox.setValue(CheckValues.checkNull(clinInfo.getProteinUriaCatagory()));
		serumAlbuminField.setText(CheckValues.doubleToString(clinInfo.getSerumAlbumin()));
		serumAlbuminCatagoryBox.setValue(CheckValues.checkNull(clinInfo.getSerumAlbuminCatagory()));
		extraClinicalField.setText(CheckValues.checkNull(clinInfo.getExtraclinical()));
		africanAcnicityBox.setSelected(CheckValues.checkNull(clinInfo.getAfricanAcnicity()));
		hematoriaBox.setSelected(CheckValues.checkNull(clinInfo.getHematoria()));
		hypertensionBox.setSelected(CheckValues.checkNull(clinInfo.getHyperstension()));
		notesArea.setText(CheckValues.addNewLine(clinInfo.getNotes()));
		responseOtherBox.setSelected(CheckValues.checkNull(clinInfo.getResponseOther()));
		responseOtherField.setText(CheckValues.checkNull(clinInfo.getResponseOtherText()));
		renalBiopsyBox.setValue(CheckValues.checkNull(clinInfo.getRenalBiopsy()));
		renalUltrasoundBox.setValue(CheckValues.checkNull(clinInfo.getRenalUltrasound()));
		
		
		if (clinInfo.getResponseSterioid() == null)
			responseSteroidUnknown.setSelected(true);
		else if (clinInfo.getResponseSterioid())
			responseSteroidPositive.setSelected(true);
		else if (!clinInfo.getResponseSterioid())
			responseSteroidNegative.setSelected(true);
		
		
	}
	
	
	
	
	@FXML
	private void estimateEgfrButtonAction() {
		Double serumCrea = CheckValues.stringToDouble(serumCreaField.getText());
		Integer age = clinInfo.getAge();
		String sex = clinInfo.getPatientInfo().getSex();
		Boolean isBlack = africanAcnicityBox.isSelected();
		
		Double k = null;
		Double alpha = null;
		
		if (Stream.of(serumCrea, age, sex, isBlack).anyMatch(x -> x == null)) {
			Alert alert = new Alert(AlertType.WARNING);
			alert.setHeaderText(null);
			alert.setContentText("Not all needed information is given. Obligatory informations are:\n"
					+ "- Sex \n"
					+ "- Age \n"
					+ "- Serum creatinine level \n"
					+ "Resvise your settings.");
			alert.showAndWait();
			return;
		}
			
		
		if (sex.equals("F")) {
			k = 0.7;
			alpha = -0.329;
		} else if (sex.equals("M")) {
			k = 0.9;
			alpha = -0.411;
		}
		
		if (k == null || alpha == null) {
			return;
		}
		
		double egfr = 141 
				* Math.pow(Math.min(serumCrea / k, 1), alpha) 
				* Math.pow(Math.max(serumCrea / k, 1), -1.209)
				* Math.pow(0.993, age);
		
		if ("F".equals(sex))
			egfr = egfr * 1.018;
		if (isBlack)
			egfr = egfr * 1.159;
		
		egfrField.setText(CheckValues.doubleToString(egfr, 3));
	}
	
	
	
	
	public void init(ClinicalInfo clinicInfo) {
		this.clinInfo = clinicInfo;
		fillFields();
	}
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		serumCreaField.setTextFormatter(PrepareFieldChecks.createDoubleFormatter());
		egfrField.setTextFormatter(PrepareFieldChecks.createDoubleFormatter());
		proteinUriaField.setTextFormatter(PrepareFieldChecks.createDoubleFormatter());
		serumAlbuminField.setTextFormatter(PrepareFieldChecks.createDoubleFormatter());
		ageField.setTextFormatter(PrepareFieldChecks.createIntFormatter());
		
		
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
		
		
		
		// save entries in clinicalInfo class variables
		serumCreaField.textProperty().addListener((observble, oldValue, newValue) -> {clinInfo.setSerumCreatinine(CheckValues.stringToDouble(newValue));});
		egfrField.textProperty().addListener((observble, oldValue, newValue) -> {clinInfo.setEgfr(CheckValues.stringToDouble(newValue));});
		proteinUriaField.textProperty().addListener((observble, oldValue, newValue) -> {clinInfo.setProteinUria(CheckValues.stringToDouble(newValue));});
		proteinUriaCatagoryBox.valueProperty().addListener((observble, oldValue, newValue) -> {clinInfo.setProteinUriaCatagory(CheckValues.checkNull(newValue));});
		serumAlbuminField.textProperty().addListener((observble, oldValue, newValue) -> {clinInfo.setSerumAlbumin(CheckValues.stringToDouble(newValue));});
		serumAlbuminCatagoryBox.valueProperty().addListener((observble, oldValue, newValue) -> {clinInfo.setSerumAlbuminCatagory(CheckValues.checkNull(newValue));});
		extraClinicalField.textProperty().addListener((observble, oldValue, newValue) -> {clinInfo.setExtraclinical(CheckValues.checkNull(newValue));});
		africanAcnicityBox.selectedProperty().addListener((observble, oldValue, newValue) -> {clinInfo.setAfricanAcnicity(newValue);});
		hematoriaBox.selectedProperty().addListener((observble, oldValue, newValue) -> {clinInfo.setHematoria(newValue);});
		hypertensionBox.selectedProperty().addListener((observble, oldValue, newValue) -> {clinInfo.setHyperstension(newValue);});
		notesArea.textProperty().addListener((observble, oldValue, newValue) -> {clinInfo.setNotes(CheckValues.replaceNewLine(newValue));});
		responseSteroidPositive.selectedProperty().addListener((observble, oldValue, newValue) -> {if (newValue) clinInfo.setResponseSterioid(true);});
		responseSteroidNegative.selectedProperty().addListener((observble, oldValue, newValue) -> {if (newValue) clinInfo.setResponseSterioid(false);});
		responseSteroidUnknown.selectedProperty().addListener((observble, oldValue, newValue) -> {if (newValue) clinInfo.setResponseSterioid(null);});
		responseOtherBox.selectedProperty().addListener((observble, oldValue, newValue) -> {clinInfo.setResponseOther(newValue);});
		responseOtherField.textProperty().addListener((observble, oldValue, newValue) -> {clinInfo.setResponseOtherText(CheckValues.checkNull(newValue));});
		renalBiopsyBox.valueProperty().addListener((observble, oldValue, newValue) -> {clinInfo.setRenalBiopsy(CheckValues.checkNull(newValue));});
		renalUltrasoundBox.valueProperty().addListener((observble, oldValue, newValue) -> {clinInfo.setRenalUltrasound(CheckValues.checkNull(newValue));});
		ageField.textProperty().addListener((observble, oldValue, newValue) -> {clinInfo.setAge(CheckValues.stringToInt(newValue));});
		

	}


}
