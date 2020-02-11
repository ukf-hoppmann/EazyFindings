/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.billingTableView;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.Set;

import de.hoppmann.gui.modelsAndData.BillingTableData;
import de.hoppmann.handleOutput.CreateBillingTables;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class BillingTableViewController implements Initializable {
    
	@FXML private TableView<BillingTableData> billingTable = new TableView<BillingTableData>();
	@FXML private Button closeButton;
	
	
    
	
	
	@FXML
	private void copyButtonAction (ActionEvent event) {
		
		
		
	}
	
	
	
	
	
	@FXML
	private void closeButtonAction (ActionEvent event) {
		Stage stage = (Stage) closeButton.getScene().getWindow();
		stage.close();
	}
	
	
	
	
    
    public void init (Set<String> geneSet) {
    	CreateBillingTables.createBillingTable(billingTable, geneSet);
    }
	
	
	
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }    
    
}
