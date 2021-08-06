package de.hoppmann.gui.controller.settingsView;

import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.config.User;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;
import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class ExternalProgramsViewController implements Initializable{


	@FXML private TextField igvPathField;
	@FXML private TextField igvStarterField;
	@FXML private TextField igvPortField;
	@FXML private TextField bamFileDirectoryField;
	@FXML private TextField refFileField;
	
	
	
	protected void storeSettings () {
		User user = DbConnectionHolder.getInstance().getConfigDB().getUser();
		user.setIgvPath(igvPathField.getText());
		user.setIgvPort(Integer.valueOf(igvPortField.getText()));
		user.setIgvStarter(igvStarterField.getText());
		user.setBamFileDirectory(bamFileDirectoryField.getText());
		user.setIgvRefFilePath(refFileField.getText());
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
		if (user.getIgvPort() != null)
			igvPortField.setText(user.getIgvPort().toString());
		else
			igvPortField.setText("60151");
		
		bamFileDirectoryField.setText(user.getBamFileDirectory());
		refFileField.setText(user.getIgvRefFilePath());
	}
	
	
	
	
	
	
	public void init() {
		fillFields();
	}
	
	
	@FXML
	private void chooseRefFileButtonAction (ActionEvent event) {
		FileChooser chooser = new FileChooser();
		chooser.setTitle("Choose reference file, for IGV.");
		File file = chooser.showOpenDialog(new Stage());
		if (file != null) {
			refFileField.setText(file.getAbsolutePath());
		}
	}
	
	
	@FXML
	private void chooseDirectoryButtonAction (ActionEvent event) {
		DirectoryChooser chooser = new DirectoryChooser();
		chooser.setTitle("Choose directory for bam-files.");
		File selectedDirecotry = chooser.showDialog(new Stage());
		bamFileDirectoryField.setText(selectedDirecotry.getAbsolutePath());
	}
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		bamFileDirectoryField.textProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				bamFileDirectoryField.setText(newValue);
			}
		});
		
	}
	
}
