package de.hoppmann.gui.controller.clinicalInformation;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;

public class ClinicalInformationMainViewController implements Initializable {
	
	@FXML private NephroClinicInfosViewController nephroClinicInfosViewController;
	
	private PatientInfo patInfo;
	
	
	
	
	
	public void init(PatientInfo patInfo) {
		this.patInfo = patInfo;
		nephroClinicInfosViewController.init(patInfo);
	}
	
	
	
	
@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		
	}
}
