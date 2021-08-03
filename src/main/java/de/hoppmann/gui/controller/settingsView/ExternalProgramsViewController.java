package de.hoppmann.gui.controller.settingsView;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.config.User;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;

public class ExternalProgramsViewController implements Initializable{


	@FXML private TextField igvPathField;
	@FXML private TextField igvStarterField;
	@FXML private TextField igvPortField;
	
	
	
	protected void storeSettings () {
		User user = DbConnectionHolder.getInstance().getConfigDB().getUser();
		user.setIgvPath(igvPathField.getText());
		user.setIgvPort(Integer.valueOf(igvPortField.getText()));
		user.setIgvStarter(igvStarterField.getText());
	}
	
	
	
	
	
	private void fillFields () {
		User user = DbConnectionHolder.getInstance().getConfigDB().getUser();
		if (user.getIgvStarter() != null)
			igvStarterField.setText(user.getIgvStarter());
		else 
			igvStarterField.setText("igv-launcher.bat");
		
		if (user.getIgvPath() != null)
			igvPathField.setText(user.getIgvPath());
		else
			igvPathField.setText("./IGV");
		System.out.println();
		if (user.getIgvPort() != null)
			igvPortField.setText(user.getIgvPort().toString());
		else
			igvPortField.setText("60151");
		
	}
	
	
	
	
	
	
	public void init() {
		fillFields();
	}
	
	
	
	
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
	
	}
	
}
