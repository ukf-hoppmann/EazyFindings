/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.mainView;

import de.hoppmann.gui.controller.editorView.HtmlEditorViewController;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class PanelTabViewController implements Initializable {

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    private void findingsTableButtonAction (ActionEvent event) {
        
        try {
            FXMLLoader fXMLLoader = new FXMLLoader(getClass().getResource("/fxml/editorView/HtmlEditorView.fxml"));
            
            Parent root = fXMLLoader.load();
            Stage stage = new Stage();
            stage.setTitle("Findings Table");
            stage.setScene(new Scene(root));
            
            HtmlEditorViewController editorViewController = fXMLLoader.getController();
            
            stage.showAndWait();
        } catch (IOException ex) {
            Logger.getLogger(PanelTabViewController.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
        
        
        
        
        
        
        
        
        
    }
    
    
    
    
    
    
    @FXML 
    private void billingTableButtonAction (ActionEvent event) {
        
        try {
            FXMLLoader fXMLLoader = new FXMLLoader(getClass().getResource("/fxml/editorView/HtmlEditorView.fxml"));
            
            Parent root = fXMLLoader.load();
            Stage stage = new Stage();
            stage.setTitle("Billing Table");
            stage.setScene(new Scene(root));
            
            HtmlEditorViewController editorViewController = fXMLLoader.getController();
            
            stage.showAndWait();
        } catch (IOException ex) {
            Logger.getLogger(PanelTabViewController.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
