/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.filterView;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.dataReadIn.CreateTable;
import de.hoppmann.filter.Filter;
import de.hoppmann.gui.controller.mainView.DataTableTabViewController;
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

    @FXML private Button closeButton;
    @FXML private BasicFilterTabViewController basicFilterTabViewController;
    @FXML private CustomFilterTabViewController customFilterTabViewController;
    private DataTableTabViewController dataTableTabViewController;
    
    
    private InputRepository inputRepo;
    
    
    
    
    
    
    
    @FXML
    private void closeButtonAction (ActionEvent event) {
    	
    	Stage stage = (Stage) closeButton.getScene().getWindow();
    	stage.close();
    }
    
    
    
    @FXML
    private void applyButtonAction (ActionEvent event) {
        
    	Filter filter = new Filter();
    	filter.applyFilter(inputRepo);
    	dataTableTabViewController.getVarNumberLabel().setText(filter.getNumberOfVariantsLeft() + " Variants");
    	
    	CreateTable createTable = new CreateTable(dataTableTabViewController.getInputTableView(), inputRepo);
    	int numberOfVariants = createTable.fillInputTable();
    	dataTableTabViewController.getVarNumberLabel().setText(numberOfVariants + " Variants");
    	
    }
    
    
    
    
    
    
    
    @FXML 
    private void clearButtonAction (ActionEvent event) {
    	
    	basicFilterTabViewController.clearAllFields();

    }
    
    
    
    
    
    
    
    
    
    public void init(InputRepository inputRepo, DataTableTabViewController dataTableTabViewController) {
    	this.inputRepo = inputRepo;
    	this.dataTableTabViewController = dataTableTabViewController;
    	basicFilterTabViewController.loadStoredSettings();
    	basicFilterTabViewController.loadZygocityBoxes(inputRepo);
    	customFilterTabViewController.fillBoxes(inputRepo);
    }
    
    
    
    
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    	
    }

    
}
