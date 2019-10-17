/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.settingsView;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

import org.hibernate.exception.ConstraintViolationException;

import de.hoppmann.databases.configDB.ConfigDB;
import de.hoppmann.gui.controller.mainView.MainViewController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class SettingMainViewController implements Initializable {

	@FXML ConfigViewController configViewController;
	@FXML MainViewController mainViewController;
    @FXML Button cancelButton;
    @FXML ComboBox<String> userNameCBox = new ComboBox<>();
   
    
    
    
    
    
    
    
    
   
    
    
    
    
    @FXML
    private void okButtonAction (ActionEvent event){
        cancelButtonAction(new ActionEvent());
        mainViewController.perpareUserNameCBox(ConfigDB.getInstance().getUser().getUserName());
    }
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    private void cancelButtonAction (ActionEvent event) {
        Stage stage = (Stage) cancelButton.getScene().getWindow();
        stage.close();
    }
    
    
    
    
    
    
    
    
    
    @FXML
    private void saveButtonAction (ActionEvent event) {
    	try {
		
    		configViewController.storeSettings();
        	ConfigDB.getInstance().saveData();
        	configViewController.updateNameList();
        	mainViewController.perpareUserNameCBox(ConfigDB.getInstance().getUser().getUserName());
    		
		} catch (Exception e) {
			Alert alert = new Alert(AlertType.WARNING);
			alert.setTitle("WARNING");
			alert.setHeaderText(null);
			alert.setContentText("Name " + ConfigDB.getInstance().getUser().getUserName() + " allready exists!" );
			alert.showAndWait();
		}
    	
    	
    }
    
    
    
    
    
    
    
    
    
    
    
    public void init() {
    	configViewController.init();
    	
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
