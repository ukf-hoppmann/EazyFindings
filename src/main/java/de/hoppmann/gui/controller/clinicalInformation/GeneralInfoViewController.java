package de.hoppmann.gui.controller.clinicalInformation;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class GeneralInfoViewController implements Initializable {


	@FXML private TextField refDocNameField;
	@FXML private TextField refDocAddressField;
	@FXML private TextField refDocCityField;
	@FXML private ComboBox<String> correspondingPhsicianBox;
	
	
	
	
	private void fillFields() {
		
	}
	
	
	
	
	public void init () {
		fillFields();
	}
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		
	}
}
