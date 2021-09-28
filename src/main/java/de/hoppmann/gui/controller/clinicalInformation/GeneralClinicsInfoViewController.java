package de.hoppmann.gui.controller.clinicalInformation;

import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.clinicalInformation.ClinicalInfo;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.generalOprations.CheckValues;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

public class GeneralClinicsInfoViewController implements Initializable{

	private PatientInfo patInfo;
	private ClinicalInfo clinInfo;
	
	
	@FXML private TextField ancestryField;
	@FXML private ComboBox<String> sexBox;
	@FXML private DatePicker dobPicker;
	@FXML private ComboBox<String> diseaseBox;
	@FXML private ComboBox<String> probeBox;
	@FXML private DatePicker probeDatePicker;
	@FXML private TextField indicationField;
	
	
	
	
	private void fillFields() {
		
		sexBox.getSelectionModel().select(CheckValues.checkNull(patInfo.getSex()));
		ancestryField.setText(CheckValues.checkNull(clinInfo.getAncestry()));
		dobPicker.setValue(patInfo.getDob());
		probeBox.setValue(CheckValues.checkNull(clinInfo.getProbe()));
		probeDatePicker.setValue(clinInfo.getProbeEntryDate());
		diseaseBox.setValue(CheckValues.checkNull(clinInfo.getDisease()));
		indicationField.setText(CheckValues.checkNull(clinInfo.getIndication()));
		
	}
	
	
	
	public void init(ClinicalInfo clinInfo) {
		this.clinInfo = clinInfo;
		this.patInfo = clinInfo.getPatientInfo();
		fillFields();
	}
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		List<String> possibleGenders = Arrays.asList(new String[] {"M", "F"});
		sexBox.getItems().addAll(possibleGenders);
		diseaseBox.setEditable(true);
		diseaseBox.getItems().addAll(DbConnectionHolder.getInstance().getClinicInfoDB().getDiseaseList());
		TextFields.bindAutoCompletion(diseaseBox.getEditor(), DbConnectionHolder.getInstance().getClinicInfoDB().getDiseaseList());
		probeBox.setEditable(true);
		probeBox.getItems().addAll(DbConnectionHolder.getInstance().getClinicInfoDB().getProbeList());
		TextFields.bindAutoCompletion(probeBox.getEditor(), DbConnectionHolder.getInstance().getClinicInfoDB().getProbeList());
		
		
		sexBox.valueProperty().addListener((observble, oldValue, newValue) -> {patInfo.setSex(CheckValues.checkNull(newValue));});
		ancestryField.textProperty().addListener((observble, oldValue, newValue) -> {clinInfo.setAncestry(CheckValues.checkNull(newValue));});
		dobPicker.valueProperty().addListener((observble, oldValue, newValue) -> {patInfo.setDob(newValue);});
		diseaseBox.valueProperty().addListener((observble, oldValue, newValue) -> {clinInfo.setDisease(CheckValues.checkNull(newValue));});
		probeBox.valueProperty().addListener((observble, oldValue, newValue) -> {clinInfo.setProbe(CheckValues.checkNull(newValue));});
		indicationField.textProperty().addListener((observble, oldValue, newValue) -> {clinInfo.setIndication(CheckValues.checkNull(newValue));});
		probeDatePicker.valueProperty().addListener((observable, oldValue, newValue) -> {clinInfo.setProbeEntryDate(newValue);});
	}
}
