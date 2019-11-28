/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.mainView;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.databases.configDB.panels.Disease;
import de.hoppmann.databases.configDB.panels.PanelDB;
import de.hoppmann.databases.configDB.panels.Panels;
import de.hoppmann.gui.controller.editorView.EditorViewController;
import de.hoppmann.gui.modelsAndData.FilterSettings;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class PanelTabViewController implements Initializable {

	@FXML private ComboBox<String> diseaseCBox;
	@FXML private ComboBox<String> panelCBox;
	@FXML private TextArea geneTextArea;
	
	private PanelDB panelDB = new PanelDB();
    
	
    
    
    
    
    
    
    
    
    
	@FXML
	private void newPanelButtonAction (ActionEvent event) {
		panelCBox.getSelectionModel().clearSelection();
		geneTextArea.clear();
		
		Panels panel = new Panels();
		
	}
	
	
	
	
    
	
	
	@FXML
	private void newDiseaseButtonAction (ActionEvent event) {
		diseaseCBox.getSelectionModel().clearSelection();
		panelCBox.getSelectionModel().clearSelection();
		geneTextArea.clear();
		
		Disease disease = new Disease();
		Panels panel = new Panels();
	}
	
	
    
    
    
    
    
    @FXML
    private void findingsTableButtonAction (ActionEvent event) {
        
        try {
            FXMLLoader fXMLLoader = new FXMLLoader(getClass().getResource("/fxml/editorView/EditorView.fxml"));
            
            Parent root = fXMLLoader.load();
            Stage stage = new Stage();
            stage.setTitle("Findings Table");
            stage.setScene(new Scene(root));
            
            EditorViewController editorViewController = fXMLLoader.getController();
            
            stage.showAndWait();
        } catch (IOException ex) {
            Logger.getLogger(PanelTabViewController.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML 
    private void billingTableButtonAction (ActionEvent event) {
        
        try {
            FXMLLoader fXMLLoader = new FXMLLoader(getClass().getResource("/fxml/editorView/EditorView.fxml"));
            
            Parent root = fXMLLoader.load();
            Stage stage = new Stage();
            stage.setTitle("Billing Table");
            stage.setScene(new Scene(root));
            
            EditorViewController editorViewController = fXMLLoader.getController();
            
            stage.showAndWait();
        } catch (IOException ex) {
            Logger.getLogger(PanelTabViewController.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    
    
    
    
    
    
    
    private void fillPanelBox (Disease disease) {
    	
    	List<String> panelNameList = panelDB.getPanelNameList(disease);
    	panelCBox.setEditable(true);
    	panelCBox.getItems().clear();
    	panelCBox.getItems().addAll(panelNameList);
    	panelCBox.getSelectionModel().clearSelection();
    	
    	FilterSettings settings = FilterSettings.getInstance();
    	
    	if (settings.getPanel() != null) {
    		panelCBox.getSelectionModel().select(settings.getPanel());
    	} else {
    		panelCBox.getSelectionModel().selectFirst();
    	}
    
    	TextFields.bindAutoCompletion(panelCBox.getEditor(), panelNameList);
    }
    
    
    
    
    
    
    
    
    private void fillDiseaseBox () {
    	List<String> diseaseNames = panelDB.getDiseaseNameList();
    	
    	diseaseCBox.setEditable(true);
    	diseaseCBox.getItems().clear();
    	diseaseCBox.getItems().addAll(diseaseNames);
    	diseaseCBox.getSelectionModel().clearSelection();
    	
    	FilterSettings settings = FilterSettings.getInstance();
    	
    	if (settings.getDisease() != null) {
    		diseaseCBox.getSelectionModel().select(settings.getDisease());
    	} else {
    		diseaseCBox.getSelectionModel().selectFirst();
    	}
    	TextFields.bindAutoCompletion(diseaseCBox.getEditor(), diseaseNames);
    }
    
    
    
    
    
    
    private void fillGeneTextArea (Panels panel) {
    	geneTextArea.setText(String.join(System.lineSeparator(), panel.parseGeneNames()));
    }
    
    
    
    
    
    
    
    
    
    
   
    protected void init() {
    	
    	fillDiseaseBox();
    	
    }
    
    
    
    
    
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {

    	
    	
    	
    	
    	
    	diseaseCBox.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			if (newValue != null) {
    				fillPanelBox(panelDB.getDiseaseByName(newValue));
    			}
    		}
		});
    	
    	
    	
    	panelCBox.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			if (newValue != null) {
    				fillGeneTextArea(panelDB.getPanelByName(newValue));
    			}
    		}
		});
    	
    	
    	
    
    }    
    
}
