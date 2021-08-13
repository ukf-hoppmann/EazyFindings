package de.hoppmann.gui.controller.laboratory;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.gui.controller.laboratory.primer.PrimerTabViewController;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;

public class LaboratoryTabViewController implements Initializable {

	@FXML PrimerTabViewController primerTabViewController;
	
	
	
	
	public void init () {
		primerTabViewController.init(true);
	}
	
	
	
	
	public PrimerTabViewController getPrimerTabViewController() {
		return primerTabViewController;
	}

	public void setPrimerTabViewController(PrimerTabViewController primerTabViewController) {
		this.primerTabViewController = primerTabViewController;
	}




	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		
	}
	
}
