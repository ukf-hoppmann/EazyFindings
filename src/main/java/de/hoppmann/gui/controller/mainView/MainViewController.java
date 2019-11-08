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

import de.hoppmann.dataReadIn.CreateTable;
import de.hoppmann.dataReadIn.OpenFile;
import de.hoppmann.databases.configDB.config.ConfigDB;
import de.hoppmann.gui.controller.settingsView.SettingMainViewController;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableData;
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
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableView;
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
    @FXML private SettingMainViewController settingMainViewController;
    @FXML private AnchorPane dataTableTabView;
    @FXML private DataTableTabViewController dataTableTabViewController;
    @FXML private AnchorPane storedFindingsTabView;
    @FXML private StoredFindingsTabViewController storedFindingsTabViewController;
    @FXML private TabPane tabPane;
    @FXML private Tab findingsTab;
    @FXML private Tab dataTab;
    
    private InputRepository inputRepo;
    
    
    
    
    
    
    
    
    @FXML
    private void settingsButtonAction (ActionEvent event) {
        
        try {
            FXMLLoader fXMLLoader = new FXMLLoader(getClass().getResource("/fxml/settingsView/SettingMainView.fxml"));
            
            Parent root = fXMLLoader.load();
            Stage stage = new Stage();
            stage.setTitle("Settings");
            stage.setScene(new Scene(root));
            
            settingMainViewController = fXMLLoader.getController();
            settingMainViewController.inject(this);
            settingMainViewController.init(inputRepo);
            
            
            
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
        
        // open previous directory if available
        String lastUsedDir = ConfigDB.getInstance().getUser().getLastUsedFile();
        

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
			ConfigDB.getInstance().getUser().setLastUsedFile(fileIn.getAbsoluteFile().getParent());
			ConfigDB.getInstance().saveFilePath();
			
			inputRepo = new InputRepository();
			
			new OpenFile(fileIn, inputRepo);
			dataTableTabViewController.refreshTable(inputRepo);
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
    	userCBox.getItems().setAll(ConfigDB.getInstance().getNameList());
    	if (userName != null) {
    		userCBox.getSelectionModel().select(userName);
    	} else {
    		userCBox.getSelectionModel().selectFirst();
    	}
    	
    }
    
    
    
    
    
    
    
    
    
    
    public InputRepository getInputRepo() {
		return inputRepo;
	}    

    
    
    
    
    
    
    
    
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    	
    	dataTableTabViewController.inject(this);
    	
    	
    	
    	userCBox.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			ConfigDB.getInstance().getData(newValue);
    		}
		});
    
    	
    	
    	
    	
    	
    	tabPane.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Tab>() {
    		@Override
    		public void changed(ObservableValue<? extends Tab> observable, Tab oldValue, Tab newValue) {
    			if (newValue != null) {
    				if (newValue == findingsTab) {
    					storedFindingsTabViewController.init(inputRepo);
    				} else if (newValue == dataTab) {
    					dataTableTabViewController.refreshTable(inputRepo);
    				}
    			}
    		}
		});
    	
    	
    	
    }









	
    
}
