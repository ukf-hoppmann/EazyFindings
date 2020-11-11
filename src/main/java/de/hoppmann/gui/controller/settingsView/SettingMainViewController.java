/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.settingsView;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.gui.controller.mainView.MainViewController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class SettingMainViewController implements Initializable {

	@FXML private ConfigViewController configViewController;
	@FXML private ColumnSelectionViewController columnSelectionViewController;
	@FXML private FilemakerColumnsViewController filemakerColumnsViewController;
	@FXML private MainViewController mainViewController;
	@FXML private Button cancelButton;
	@FXML private ComboBox<String> userNameCBox = new ComboBox<>();







	@FXML
	private void okButtonAction (ActionEvent event){
		storeSettings();
		cancelButtonAction(new ActionEvent());
	}







	@FXML
	private void cancelButtonAction (ActionEvent event) {
//		mainViewController.perpareUserNameCBox(DbConnectionHolder.getInstance().getConfigDB().getUser().getUserName());
		Stage stage = (Stage) cancelButton.getScene().getWindow();
		stage.close();
	}







	private void storeSettings () {
		configViewController.storeSettings();
		columnSelectionViewController.storeSettings();
		filemakerColumnsViewController.storeSettings();

		try {
			DbConnectionHolder.getInstance().getConfigDB().persist();
			configViewController.updateNameList();
		} catch (Exception e) {
			Alert alert = new Alert(AlertType.WARNING);
			alert.setTitle("WARNING");
			alert.setHeaderText(null);
			alert.setContentText("Name " + DbConnectionHolder.getInstance().getConfigDB().getUser().getUserName() + " allready exists!" );
			alert.showAndWait();
		}

//		mainViewController.perpareUserNameCBox(DbConnectionHolder.getInstance().getConfigDB().getUser().getUserName());
		mainViewController.getUserLable().setText(DbConnectionHolder.getInstance().getConfigDB().getUser().getUserName());

	}







	public void init() {
		configViewController.init(columnSelectionViewController, filemakerColumnsViewController);
		columnSelectionViewController.init(	);
		filemakerColumnsViewController.init();

	}







	public void inject(MainViewController mainViewController) {
		this.mainViewController = mainViewController;

	}



	/**
	 * Initializes the controller class.
	 */
	@Override
	public void initialize(URL url, ResourceBundle rb) {

	}    

}
