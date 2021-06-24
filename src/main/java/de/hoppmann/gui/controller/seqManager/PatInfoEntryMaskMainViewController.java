package de.hoppmann.gui.controller.seqManager;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class PatInfoEntryMaskMainViewController implements Initializable {

	
	@FXML private PatInfoEntryMaskViewController patInfoEntryMaskViewController;
	@FXML private RunInfoEntryMaskController runInfoEntryMaskController;
	@FXML private Button cancelButton;

	PatInfoViewController patInfoViewController;
	private PatientInfo patInfo;
	private RunInfo runInfo;
	
	@FXML 
	private void saveButtonAction () {
		
		boolean isSaved = patInfoEntryMaskViewController.saveButtonAction(new ActionEvent());
		if (isSaved) {
			runInfoEntryMaskController.saveButtonAction(new ActionEvent());
			patInfoViewController.setPatInfo(patInfo);
			cancelButtonAction();
		}
	}
	
	@FXML
	private void cancelButtonAction () {
		Stage stage = (Stage) cancelButton.getScene().getWindow();
		stage.close();
	}
	
	
	
	protected void init (PatInfoViewController patInfoViewController, PatientInfo patInfo) {
		this.patInfo = patInfo;
		this.runInfo = new RunInfo();
		this.patInfoViewController = patInfoViewController;
		patInfoEntryMaskViewController.init(patInfoViewController, this.patInfo, true);
		runInfoEntryMaskController.init(patInfo, runInfo, true);
		
	}
	
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		
	}
}
