/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.filterView;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.dataReadIn.CreateTable;
import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.config.User;
import de.hoppmann.filterOperarions.Filter;
import de.hoppmann.gui.controller.mainView.DataTableTabViewController;
import de.hoppmann.gui.modelsAndData.FilterSettings;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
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
    @FXML private TabPane filterTabPane; 
    @FXML private Tab basicFilterTab;
    @FXML private Tab customFilterTab;
    protected DataTableTabViewController dataTableTabViewController;
    
    
    
    
    
    
    @FXML
    private void closeButtonAction (ActionEvent event) {
    	
    	Stage stage = (Stage) closeButton.getScene().getWindow();
    	stage.close();
    }
    
    
    
    @SuppressWarnings("rawtypes")
	@FXML
    private void applyButtonAction (ActionEvent event) {
        
    	Filter filter = new Filter();
    	filter.applyFilter();
    	
    	CreateTable createTable = new CreateTable(dataTableTabViewController.getInputTableView());
    	int numberOfVariants = createTable.fillInputTable();
    	dataTableTabViewController.getVarNumberLabel().setText(numberOfVariants + " Variants");
    	
    	
    	User user = DbConnectionHolder.getConfigDB().getUser();
    	String prefix = user.getZygocityPrefix();
    	String indexId = null;
    	String patId = null;
    	String matId = null;
    	
    	FilterSettings fs = FilterSettings.getInstance();
    	if (fs.getIndexIdCol() != null) {
    		indexId = fs.getIndexIdCol().replace(prefix, "");
    	}
    	if (fs.getPaternalIdCol() != null) {
    		patId = fs.getPaternalIdCol().replace(prefix, "");
    	}
    	if (fs.getMaternalIdCol() != null) {
    		matId = fs.getMaternalIdCol().replace(prefix, "");
    	}

    	for (TableColumn curCol : dataTableTabViewController.getInputTableView().getColumns()) {
    		
    		if (curCol.getText().contains("gt_types") || curCol.getText().contains("gt_depth")) {
    			curCol.setVisible(false);
    		}
    		if (indexId != null &&  curCol.getText().contains(indexId)) {
    			curCol.setVisible(true);
    		}
    		if (patId != null && curCol.getText().contains(patId)) {
    			curCol.setVisible(true);
    		}
    		if (matId != null && curCol.getText().contains(matId)) {
    			curCol.setVisible(true);
    		}
    	}
    }
    
    
    
    
    
    
    
    @FXML 
    private void clearButtonAction (ActionEvent event) {
    	
    	if ( filterTabPane.getSelectionModel().getSelectedItem() == basicFilterTab) {
    		basicFilterTabViewController.clearAllFields();
    	} else if (filterTabPane.getSelectionModel().getSelectedItem() == customFilterTab) {
    		customFilterTabViewController.clearAllFields();
    	}

    }
    
    
    
    
    
    
    
    
    
    public void init(DataTableTabViewController dataTableTabViewController) {
    	this.dataTableTabViewController = dataTableTabViewController;
    	basicFilterTabViewController.loadStoredSettings();
    	basicFilterTabViewController.loadZygocityBoxes();
    	basicFilterTabViewController.loadDiseaseCBox();
    	customFilterTabViewController.fillBoxes();
    }
    
    
    
    
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    	
    }

    
}
