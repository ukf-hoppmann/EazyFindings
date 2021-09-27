package de.hoppmann.gui.controller.clinicalInformation;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.generalOprations.CheckValues;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class ContactInfoViewController implements Initializable {

	@FXML private PatientInfo patInfo;

	@FXML private TextField refDocTitleField;
	@FXML private TextField refDocNameField;
	@FXML private TextField refDocAddressField;
	@FXML private TextField refDocCityField;
	@FXML private ComboBox<String> correspondingPhsicianBox;
	
	
	
	
	private void fillFields() {
		refDocTitleField.setText(CheckValues.checkNull(patInfo.getRefDocTitle()));
		refDocNameField.setText(CheckValues.checkNull(patInfo.getRefDocName()));
		refDocAddressField.setText(CheckValues.checkNull(patInfo.getRefDocAddress()));
		refDocCityField.setText(CheckValues.checkNull(patInfo.getRefgDocCity()));
	}
	
	
	
	
	public void init (PatientInfo patInfo) {
		this.patInfo = patInfo;
		fillFields();
	}
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		refDocTitleField.textProperty().addListener((observble, oldValue, newValue) -> {patInfo.setRefDocTitle(CheckValues.checkNull(newValue));});
		refDocNameField.textProperty().addListener((observble, oldValue, newValue) -> {patInfo.setRefDocName(CheckValues.checkNull(newValue));});
		refDocAddressField.textProperty().addListener((observble, oldValue, newValue) -> {patInfo.setRefDocAddress(CheckValues.checkNull(newValue));});
		refDocCityField.textProperty().addListener((observble, oldValue, newValue) -> {patInfo.setRefgDocCity(CheckValues.checkNull(newValue));});
	}
}
