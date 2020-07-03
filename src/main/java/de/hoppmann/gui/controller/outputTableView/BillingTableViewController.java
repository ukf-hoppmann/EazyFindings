/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.outputTableView;

import java.net.URL;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Set;

import de.hoppmann.gui.controller.mainView.InputTableViewController;
import de.hoppmann.gui.modelsAndData.BillingTableData;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableData;
import de.hoppmann.handleOutput.CreateBillingTables;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */

public class BillingTableViewController implements Initializable {
	@SuppressWarnings("rawtypes")
	@FXML private TableView tableView;
	@FXML private Button closeButton;
	@FXML private TextField panelSizeTextField;
	@FXML private TextField sumMultiplyerTextField;
	@FXML private Label panelSizeLable;
	@FXML private Label sumMultiplyerLabel;
	
    
	
	
	
	
	
	@FXML
	private void closeButtonAction (ActionEvent event) {
		Stage stage = (Stage) closeButton.getScene().getWindow();
		stage.close();
	}
	
	
	
    @SuppressWarnings("unchecked")
	public void init (Set<String> geneSet) {
    	
    	panelSizeTextField.setEditable(false);
    	sumMultiplyerTextField.setEditable(false);
    	CreateBillingTables.createBillingTable(tableView, geneSet, panelSizeTextField, sumMultiplyerTextField);
    	
    }
    
    
    
	public void init (List<String> headerList) {
    	
    	panelSizeTextField.setVisible(false);
    	panelSizeLable.setVisible(false);
    	sumMultiplyerLabel.setVisible(false);
    	sumMultiplyerTextField.setVisible(false);
    	
    	
    	
    	System.out.println("NEED TO IMPLEMENT NEW TABLE WITH REDUCED HEADER");
    	
//		new CreateTable(tableView, headerList);
    }
	
	
	
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    	
    	
        
    }    
    
}
