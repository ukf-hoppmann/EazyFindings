/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.mainView;

import de.hoppmann.gui.controller.settingsView.SettingMainViewController;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class MainViewController implements Initializable {

    @FXML Button closeButton;
    
    
    
    
    
    
    
    
    @FXML
    private void settingsButtonAction (ActionEvent event) {
        
        try {
            FXMLLoader fXMLLoader = new FXMLLoader(getClass().getResource("/fxml/settingsView/SettingMainView.fxml"));
            
            Parent root = fXMLLoader.load();
            Stage stage = new Stage();
            stage.setTitle("Settings");
            stage.setScene(new Scene(root));
            
            SettingMainViewController settingController = fXMLLoader.getController();
            
            
            stage.showAndWait();
        } catch (IOException ex) {
            Logger.getLogger(MainViewController.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
        
    }
    
    
    
    
    
    
    
    
    
    
    
    /**
     * Choose a prefiltered file to open
     * @param event 
     */
    
    @FXML
    private void openButtonAction (ActionEvent event) {
        
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Choose file to open");
        File file = chooser.showOpenDialog(new Stage());
	
	
	if (file != null) {
	    
	}
        
    }
    
    
    
    
    /**
     * Closes the entire program
     * @param event 
     */
    @FXML
    private void closeButtonAction (ActionEvent event) {
        Platform.exit();
    }
    
    
    
    
    
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
	// TODO
    }    
    
}
