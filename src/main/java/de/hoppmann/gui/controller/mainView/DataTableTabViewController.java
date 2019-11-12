/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.mainView;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

import de.hoppmann.dataReadIn.CreateTable;
import de.hoppmann.gui.controller.filterView.FilterMainViewController;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableData;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class DataTableTabViewController implements Initializable {
    
	@FXML private TableView<TableData> inputTableView = new TableView<TableData>();
	@FXML private Label varNumberLabel;
	
	private MainViewController mainViewController;
	
    
    
    
    
    
    
    
    
    
    
    @FXML
    private void remarksButton (ActionEvent event) {
        
        String text = "Automatic classification by:\n"
                + "-> percentDamagin by min 3 totalPredictions\n"
                + "-> ClinVar \"Patho\""
                + "-> Pred45Dec by min 2 total Predictions\n"
                + "-> Pred15Dec by min 2 total Predictions\n"
                + "-> ACMG (When annotated externally)";
        
        
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information about classification");
        alert.setContentText(text);
        alert.showAndWait();
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    private void filterButtonAction (ActionEvent event) {
        
        try {
            FXMLLoader fXMLLoader = new FXMLLoader(getClass().getResource("/fxml/filterView/FilterMainView.fxml"));
            
            Parent root = fXMLLoader.load();
            Stage stage = new Stage();
            stage.setTitle("Choose filter settings");
            stage.setScene(new Scene(root));
            
            FilterMainViewController filterMainViewController = fXMLLoader.getController();
            filterMainViewController.init(mainViewController.getInputRepo(), this);
            
            stage.show();
        } catch (IOException ex) {
            Logger.getLogger(DataTableTabViewController.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    private void browseButtonAction (ActionEvent event) {
        try {
            FXMLLoader fXMLLoader = new FXMLLoader(getClass().getResource("/fxml/browseView/BrowseView.fxml"));
            
            Parent root = fXMLLoader.load();
            Stage stage = new Stage();
            stage.setTitle("Open genen in browser");
            stage.setScene(new Scene(root));
            
//            BrowseViewController browseViewController = fXMLLoader.getController();
            
            stage.showAndWait();
            
        } catch (IOException ex) {
            Logger.getLogger(DataTableTabViewController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    
    
    
    
    
    
    public void refreshTable (InputRepository inputRepo) {
    	if (inputRepo != null) {
    		CreateTable createTable = new CreateTable(inputTableView, inputRepo);
    		int numberOfVariants = createTable.fillInputTable();
    		varNumberLabel.setText(numberOfVariants + " Variants");
    	}
    }
    
    
    
    
    public void inject (MainViewController mainViewController) {
    	this.mainViewController = mainViewController;
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
	// TODO
    }    
    
    
    
    
    
    
    
    

	public TableView<TableData> getInputTableView() {
		return inputTableView;
	}

	public void setInputTableView(TableView<TableData> inputTableView) {
		this.inputTableView = inputTableView;
	}




	/**
	 * @return the varNumberLabel
	 */
	public Label getVarNumberLabel() {
		return varNumberLabel;
	}





	/**
	 * @param varNumberLabel the varNumberLabel to set
	 */
	public void setVarNumberLabel(Label varNumberLabel) {
		this.varNumberLabel = varNumberLabel;
	}


    
	
	
    
    
    
    
    
    
    
    
    
}
