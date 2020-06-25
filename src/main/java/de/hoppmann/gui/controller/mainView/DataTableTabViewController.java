/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.mainView;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.HashSet;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

import de.hoppmann.databases.dataDB.config.ConfigDB;
import de.hoppmann.databases.dataDB.config.User;
import de.hoppmann.gui.controller.browseView.BrowseMainViewController;
import de.hoppmann.gui.controller.filterView.FilterMainViewController;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableDataNew;
import de.hoppmann.handleOutput.FileOutWriter;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class DataTableTabViewController implements Initializable {
    
	@FXML private AnchorPane inputTableView;
	@FXML private Label varNumberLabel;
	private FilterMainViewController filterMainViewController;
	
	
	@FXML private InputTableViewController inputTableViewController;
	private TableView<TableDataNew> inputTable;
    
    
    
    
    
    
    
    
    @FXML
    private void remarksButton (ActionEvent event) {
    	
        String text = "Automatic classification by:\n"
                + "-> percentDamagin by min 3 totalPredictions\n"
                + "-> ClinVar \"Patho\""
                + "-> Pred45Dec by min 2 total Predictions\n"
                + "-> Pred15Dec by min 2 total Predictions\n"
                + "-> ACMG (When annotated externally)\n"
                + "\n\n"
                + "0 = HOM_REF\n"
                + "2 = missing (mostly HOM_REF)\n"
                + "1 = HET\n"
                + "3 = HOM_ALT\n";
        
        
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information about classification");
        alert.setHeaderText(null);
        alert.setContentText(text);
        alert.showAndWait();
        
    }
    
    
    
    
    
    
    
    
    
    @FXML
    private void exportButtonAction (ActionEvent event) {


    	User user = ConfigDB.getInstance().getUser();

    	FileChooser chooser = new FileChooser();
    	if (user.getLastSavedFilePath() != null && new File(user.getLastSavedFilePath()).exists()) {
    		chooser.setInitialDirectory(new File(user.getLastSavedFilePath()));
    	}
    	chooser.setTitle("Export to file");
    	chooser.getExtensionFilters().add(new ExtensionFilter("Eazy Findings output format", "*.ez"));



    	File fileOut = chooser.showSaveDialog(new Stage());
    	if (!fileOut.getName().endsWith(".ez")) {
    		fileOut = new File(fileOut.getAbsoluteFile().toString() + ".ez");
    	}



    	try {
    		new FileOutWriter().exportToFile(fileOut, true);
    	} catch (Exception e) {
    		Alert errorAlert = new Alert(AlertType.ERROR);
    		errorAlert.setHeaderText(null);
    		errorAlert.setContentText("An error occured while saving the file!");
    		errorAlert.showAndWait();
    	}

    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    private void filterButtonAction (ActionEvent event) {
        
        try {
            FXMLLoader fXMLLoader = new FXMLLoader(getClass().getResource("/fxml/filterView/FilterMainView.fxml"));
            
            Parent root = fXMLLoader.load();
            Stage stage = new Stage();
            stage.setTitle("Choose filter settings");
            stage.setScene(new Scene(root));
            
            filterMainViewController = fXMLLoader.getController();
            filterMainViewController.init(this);
            
            stage.show();
        } catch (IOException ex) {
            Logger.getLogger(DataTableTabViewController.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    
    
    protected void reInitFilterMainView() {
    	if (filterMainViewController != null) {
    		filterMainViewController.init(this);
    	}
    }
    
    
    
    
    
    
    
    
    
    @FXML
    protected void browseButtonAction (ActionEvent event) {
        try {
        	
        	// get current selected line and the gene Names
        	TableDataNew selectedRow = inputTable.getSelectionModel().getSelectedItem();
        	User user = ConfigDB.getInstance().getUser();
        	InputRepository input = InputRepository.getInstance();
        	if (user.getGeneCol() == null || input.getHeader() == null || input.getHeaderMap().get(user.getGeneCol()) == null || selectedRow == null) {
        		return;
        	}
        	
//        	int geneColIndex = input.getHeaderMap().get(user.getGeneCol());
//        	Set<String> geneNameSet = new HashSet<String>(selectedRow.getSplitEntry(geneColIndex, ","));

        	Set<String> geneNameSet = new HashSet<String>();

        	
        	
        	// load browser view
        	FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/browseView/BrowseMainView.fxml"));
        	
        	Parent root = fxmlLoader.load();
        	Stage stage = new Stage();
        	stage.setTitle("Browse gene information");
        	stage.setScene(new Scene(root));
        	
        	BrowseMainViewController browseMainViewController = fxmlLoader.getController();
        	browseMainViewController.init(geneNameSet, input, selectedRow);
        	
            stage.showAndWait();
            
            inputTable.refresh();
            
        } catch (IOException ex) {
            Logger.getLogger(DataTableTabViewController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    
    
    
    
    
    
    
    
    public void refreshTable () {
    	InputRepository inputRepo = InputRepository.getInstance();
    	if (inputRepo.getHeader() != null) {
    		
//    		CreateTable createTable = new CreateTable(inputTable);
//    		int numberOfVariants = createTable.fillInputTable();
    		int numberOfVariants = inputTableViewController.fillInputTable();
    		
    		varNumberLabel.setText(numberOfVariants + " Variants");
    	}
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    	
    	
    	inputTable = inputTableViewController.getInputTableView();
    	
    	inputTable.setOnMouseClicked(new EventHandler<MouseEvent>() {
    		@Override
    		public void handle(MouseEvent event) {
    			if (event.getButton().equals(MouseButton.PRIMARY)) {
    				if (event.getClickCount() == 2) {
    					browseButtonAction(new ActionEvent());
    				}
    			}
    		}
		});
    	
    	
    	
    }    
    
    
    
    
    
    
    
    

	public TableView<TableDataNew> getInputTableView() {
		return inputTable;
	}

	public void setInputTableView(TableView<TableDataNew> inputTableView) {
		this.inputTable = inputTableView;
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
