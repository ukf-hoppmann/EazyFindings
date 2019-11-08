/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.settingsView;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.databases.configDB.config.ConfigDB;
import de.hoppmann.gui.controller.mainView.MainViewController;
import de.hoppmann.gui.modelsAndData.InputRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class SettingMainViewController implements Initializable {

	@FXML private ConfigViewController configViewController;
	@FXML private ColumnSelectionViewController columnSelectionViewController;
	@FXML private MainViewController mainViewController;
    @FXML private Button cancelButton;
    @FXML private ComboBox<String> userNameCBox = new ComboBox<>();
    @FXML private TabPane tabPane;
    @FXML private Tab configTab;
    @FXML private Tab columnsTab;
   
    
    
    
    
    
    
    
    
   
    
    
    
    
    @FXML
    private void okButtonAction (ActionEvent event){
    	
    	storeSettings(false);
        cancelButtonAction(new ActionEvent());
    }
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    private void cancelButtonAction (ActionEvent event) {
        Stage stage = (Stage) cancelButton.getScene().getWindow();
        stage.close();
    }
    
    
    
    
    
    
    
    
    
    @FXML
    private void saveButtonAction (ActionEvent event) {
    	
    	storeSettings(true);
    	
    }
    
    
    
    
    
    
    private void storeSettings (Boolean percist) {
    	
    	if (tabPane.getSelectionModel().getSelectedItem() == configTab) {
    		configViewController.storeSettings();
    	} else if (tabPane.getSelectionModel().getSelectedItem() == columnsTab) {
    		columnSelectionViewController.storeSettings();
    	}
    	
		
		if (percist) {
			try {
				ConfigDB.getInstance().saveData();
	        	configViewController.updateNameList();
			} catch (Exception e) {
				Alert alert = new Alert(AlertType.WARNING);
				alert.setTitle("WARNING");
				alert.setHeaderText(null);
				alert.setContentText("Name " + ConfigDB.getInstance().getUser().getUserName() + " allready exists!" );
				alert.showAndWait();
			}
		}
		
		mainViewController.perpareUserNameCBox(ConfigDB.getInstance().getUser().getUserName());
		
    }
    
    
    
    
    
    
    
    public void init(InputRepository inputRepo) {
    	configViewController.init();
    	columnSelectionViewController.init(inputRepo);
    	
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
