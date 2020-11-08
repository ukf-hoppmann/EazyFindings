/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.mainView;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

import de.hoppmann.dataReadIn.CheckCatagories;
import de.hoppmann.dataReadIn.OpenFile;
import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.gui.controller.addVarToDb.AddToDbController;
import de.hoppmann.gui.controller.panel.PanelTabViewController;
import de.hoppmann.gui.controller.seqManager.SeqManagerMainViewController;
import de.hoppmann.gui.controller.settingsView.SettingMainViewController;
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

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
    @FXML private ComboBox<String> userCBox = new ComboBox<String>();
    @FXML private AnchorPane dataTableTabView;
    @FXML private DataTableTabViewController dataTableTabViewController;
    @FXML private AnchorPane storedFindingsTabView;
    @FXML private StoredFindingsTabViewController storedFindingsTabViewController;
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
    @FXML private Label openedFileLable;
    
    
    
    
    
    
    
    
    
    
    @FXML
    private void addToDbButtonAction (ActionEvent event) {
//    	TableDataDBConversion.rowDataToDb();
    	
    	try {
	    	FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/mainView/AddToDb.fxml"));
	    	
	    	Parent root = fxmlLoader.load();
	    	Stage stage = new Stage();
	    	stage.setTitle("Add variants to database");
	    	stage.setScene(new Scene(root));
	    	
	    	AddToDbController addToDbController = fxmlLoader.getController();
	    	addToDbController.init();
	    	
	    	
	    	stage.showAndWait();
	    	
	    	
	//    	System.out.println(InputRepository.getInstance().getAllVarList());
//	    	TableDataDBConversion.rowDataToDb();
	    } catch (IOException ex) {
	    	Logger.getLogger(MainViewController.class.getName()).log(Level.SEVERE, null, ex);
	    }
    }
    
    
    
    
    
    
    @FXML
    private void settingsButtonAction (ActionEvent event) {
        
        try {
            FXMLLoader fXMLLoader = new FXMLLoader(getClass().getResource("/fxml/settingsView/SettingMainView.fxml"));
            
            Parent root = fXMLLoader.load();
            Stage stage = new Stage();
            stage.setTitle("Settings");
            stage.setScene(new Scene(root));
            
            SettingMainViewController settingMainViewController = fXMLLoader.getController();
            settingMainViewController.inject(this);
            settingMainViewController.init();
            
            
            
            stage.showAndWait();
            
            storedFindingsTabViewController.refreshTable();
            dataTableTabViewController.refreshTable();
            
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
        
        // open previous directory if available
        String lastUsedDir = DbConnectionHolder.getInstance().getConfigDB().getUser().getLastUsedFilePath(); 
        
        // choose last used directory
        if (lastUsedDir != null ) {
        	if (new File(lastUsedDir).exists()) {
        		chooser.setInitialDirectory(new File(lastUsedDir));
        	}
        }
        
        
        File fileIn = chooser.showOpenDialog(new Stage());
	
	
        
        // save in configDB	
		if (fileIn != null) {
			
			// remember folder
			DbConnectionHolder.getInstance().getConfigDB().getUser().setLastUsedFilePath(fileIn.getAbsoluteFile().getParent());
			DbConnectionHolder.getInstance().getConfigDB().persistFileInPath();
			
			new OpenFile(fileIn, false);
			new CheckCatagories();
			
			dataTableTabViewController.refreshTable();
			dataTableTabViewController.reInitFilterMainView();
			
			openedFileLable.setText(fileIn.getName());
			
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
    
    
    
    
    
    
    
    
    public void perpareUserNameCBox(String userName) {
    	userCBox.getItems().setAll(DbConnectionHolder.getInstance().getConfigDB().getNameList());
    	if (userName != null) {
    		userCBox.getSelectionModel().select(userName);
    	} else {
    		userCBox.getSelectionModel().selectFirst();
    	}
    	
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    	
    	
    	userCBox.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			DbConnectionHolder.getInstance().getConfigDB().getData(newValue);
    		}
		});
    
    	
    	
    	
    	
    	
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
    	
    	
    	
    }


    






	
    
}
