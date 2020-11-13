/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.mainView;

import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.dataReadIn.CheckCatagories;
import de.hoppmann.dataReadIn.OpenFile;
import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.gui.controller.panel.PanelTabViewController;
import de.hoppmann.gui.controller.seqManager.SeqManagerMainViewController;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.AnchorPane;

/**	
 * FXML Controller class
 *
 * @author hoppmann
 * 
 * 
 * 
 * 
 */
public class MainViewController implements Initializable {

	
    @FXML private Button closeButton;
    @FXML private Label userLable;
    @FXML private AnchorPane dataTableTabView;
    @FXML protected DataTableTabViewController dataTableTabViewController;
    @FXML protected AnchorPane storedFindingsTabView;
    @FXML protected StoredFindingsTabViewController storedFindingsTabViewController;
    @FXML private AnchorPane panelTabView;
    @FXML private PanelTabViewController panelTabViewController;
    @FXML private ReportSnipletsMainViewController reportSnipletsMainViewController;
    @FXML private SeqManagerMainViewController seqManagerMainViewController;
    @FXML private TabPane tabPane;
    @FXML private Tab findingsTab;
    @FXML private Tab dataTab;
    @FXML private Tab panelTab;
    @FXML private Tab snipletTab;
    @FXML private Tab seqManagerTab;
    @FXML protected Label openedFileLable;
    @FXML private MenuItem remarksMItem;
    
    private MenuItemActions menuItemActions;
    
    
    
    @FXML
	private void exportItemAction () {
		menuItemActions.fileExportItem();
	}
    
    
    @FXML
    private void closeItemAction () {
    	menuItemActions.fileCloseProgramItem();
    }
    
    
    @FXML
    private void openFileItemAction () {
    	menuItemActions.fileOpenFromFileItem();
    }
    
    
    @FXML
    private void loadFromDbItemAction () {
    	menuItemActions.fileOpenFromDbItem();
    }
    
    @FXML
    private void remarksItemAction () {
    	menuItemActions.settingsRemarksItem();
    }
    
    @FXML
    private void settingsItemAction () {
    	menuItemActions.settingSettingsItem();
    }
    
    
    @FXML
    private void saveItemAction () {
    	menuItemActions.fileSaveItem();
    }
    
    
    
    public Label getUserLable() {
		return userLable;
	}

	public void setUserLable(Label userLable) {
		this.userLable = userLable;
	}

	
	
	
	
	public DataTableTabViewController getDataTableTabViewController() {
		return dataTableTabViewController;
	}


	/**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    	
    	menuItemActions = new MenuItemActions(this);
    	
    	
    	userLable.setText(DbConnectionHolder.getInstance().getConfigDB().getUser().getUserName());
    	
    	tabPane.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Tab>() {
    		@Override
    		public void changed(ObservableValue<? extends Tab> observable, Tab oldValue, Tab newValue) {
    			if (newValue != null) {
    				if (newValue == findingsTab) {
    					storedFindingsTabViewController.init();
    				} else if (newValue == dataTab) {
    					dataTableTabViewController.refreshTable();
    				} else if (newValue == panelTab) {
    					panelTabViewController.fillDiseaseBox();
    				} else if (newValue == snipletTab) {
    					reportSnipletsMainViewController.init();
    				} else if (newValue == seqManagerTab) {
    					seqManagerMainViewController.init();
    				}
    			}
    		}
		});
    	
    	
    	
    	
//    	File fileIn = new File("D:\\tmp\\test.out");
//    	fileIn = new File("C:\\Data\\test\\test.out");
//    	new OpenFile(fileIn);
//		new CheckCatagories();
//		dataTableTabViewController.refreshTable();
//		dataTableTabViewController.reInitFilterMainView();
//		
//		openedFileLable.setText(fileIn.getName());
    	
    	
    	
    	
    }


    






	
    
}
