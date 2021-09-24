package de.hoppmann.gui.controller.clinicalInformation;

import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;

import de.hoppmann.databases.dataDB.clinicalInformation.ClinicalInfo;
import de.hoppmann.generalOprations.CheckValues;
import de.hoppmann.generalOprations.PrepareFieldChecks;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class MiscClinicsInfoViewController implements Initializable{

	private ClinicalInfo clinicInfo;
	
	@FXML private TextField ageField;
	@FXML private TextField ancestryField;
	@FXML private ComboBox<String> sexBox;
	
	
	
	
	private void fillFields() {
		ageField.setText(CheckValues.intToString(clinicInfo.getAge()));
		sexBox.getSelectionModel().select(CheckValues.checkNull(clinicInfo.getSex()));
		ancestryField.setText(CheckValues.checkNull(clinicInfo.getAncestry()));
	}
	
	
	
	public void init(ClinicalInfo clinInfo) {
		this.clinicInfo = clinInfo;
		fillFields();
	}
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		List<String> possibleGenders = Arrays.asList(new String[] {"M", "F"});
		ageField.setTextFormatter(PrepareFieldChecks.createIntFormatter());
		sexBox.getItems().addAll(possibleGenders);
		
		ageField.textProperty().addListener((observble, oldValue, newValue) -> {clinicInfo.setAge(CheckValues.stringToInt(newValue));});
		sexBox.valueProperty().addListener((observble, oldValue, newValue) -> {clinicInfo.setSex(CheckValues.checkNull(newValue));});
		ancestryField.textProperty().addListener((observble, oldValue, newValue) -> {clinicInfo.setAncestry(CheckValues.checkNull(newValue));});
	}
}
