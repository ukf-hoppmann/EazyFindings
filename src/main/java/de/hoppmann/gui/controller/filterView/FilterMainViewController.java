/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.filterView;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.filter.ApplyFilter;
import de.hoppmann.gui.modelsAndData.FilterSettings;
import de.hoppmann.gui.modelsAndData.InputRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class FilterMainViewController implements Initializable {

    @FXML private Button okButton;
    @FXML private BasicFilterTabViewController basicFilterTabViewController;
    
    
    
    private InputRepository inputRepo;
    private InputRepository filterdRepo;
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    private void okButtonAction (ActionEvent event) {
        
    	new ApplyFilter().filter(inputRepo);
    	
    	Stage stage = (Stage) okButton.getScene().getWindow();
    	stage.close();
        
        
    }
    
    
    
    
    
    
    
    @FXML 
    private void clearButtonAction (ActionEvent event) {
    	
    	System.out.println("TODO");
    	
    }
    
    
    
    
    
    
    
    
    
    public void init(InputRepository inputRepo) {
    	this.inputRepo = inputRepo;
    	basicFilterTabViewController.init();
    }
    
    
    
    
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    	
    }


    
    
    
    
    
	/**
	 * @return the filterdRepo
	 */
	public InputRepository getFilterdRepo() {
		return filterdRepo;
	}    
    
}
