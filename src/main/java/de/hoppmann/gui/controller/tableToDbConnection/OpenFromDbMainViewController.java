package de.hoppmann.gui.controller.tableToDbConnection;

import javafx.fxml.FXML;

public class OpenFromDbMainViewController {
	
	private boolean okButtonPressed = false;
	@FXML private OpenFromDbByPatientViewController openFromDbByPatientViewController;
	@FXML private OpenFromDbByGeneViewController openFromDbByGeneViewController;
	
	
	
	public void init () {
		openFromDbByPatientViewController.init(this);
		openFromDbByGeneViewController.init(this);
	}




	public boolean isOkButtonPressed() {
		return okButtonPressed;
	}

	public void setOkButtonPressed(boolean okButtonPressed) {
		this.okButtonPressed = okButtonPressed;
	}
	

}
