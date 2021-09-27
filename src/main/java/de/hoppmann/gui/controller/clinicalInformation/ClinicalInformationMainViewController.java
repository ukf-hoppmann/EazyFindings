package de.hoppmann.gui.controller.clinicalInformation;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.clinicalInformation.ClinicalInfo;
import de.hoppmann.databases.dataDB.clinicalInformation.ClinicInfoDB;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.stage.Stage;


/**
 * 
 * @author Anselm
 *
 *	Class controlling the GUI of general clinical informations
 *
 */
public class ClinicalInformationMainViewController implements Initializable {
	
	@FXML private NephroClinicInfosViewController nephroClinicInfosViewController;
	@FXML private GeneralClinicsInfoViewController generalClinicsInfoViewController;
	@FXML private ContactInfoViewController contactInfoViewController;
	
	@FXML private Button closeButton;
	private ClinicalInfo clinInfo;
	
	
	@FXML private void saveButtonAction() {
		DbConnectionHolder.getInstance().getClinicInfoDB().persist(clinInfo);
	}
	
	@FXML private void closeButtonAction () {
		Stage stage = (Stage) closeButton.getScene().getWindow();
		stage.close();
	}
	
	
	public void init(PatientInfo patInfo) {
		ClinicInfoDB clinDB = DbConnectionHolder.getInstance().getClinicInfoDB();
		clinInfo = clinDB.getclinicInfo(patInfo) == null ? new ClinicalInfo() : clinDB.getclinicInfo(patInfo);
		clinInfo.setPatientInfo(patInfo);
		nephroClinicInfosViewController.init(clinInfo);
		generalClinicsInfoViewController.init(clinInfo);
		contactInfoViewController.init(patInfo);
	}
	
	
	
	
@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		
	}
}
