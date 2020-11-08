/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.mainView;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.config.User;
import de.hoppmann.gui.controller.browseView.BrowseMainViewController;
import de.hoppmann.gui.controller.filterView.FilterMainViewController;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;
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
	private TableView<InputRepositoryData> inputTable;
	private Stage filterStage;
    
    
    
    
    
    
    
    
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


    	User user = DbConnectionHolder.getInstance().getConfigDB().getUser();

    	FileChooser chooser = new FileChooser();
    	if (user.getLastSavedFilePath() != null && new File(user.getLastSavedFilePath()).exists()) {
    		chooser.setInitialDirectory(new File(user.getLastSavedFilePath()));
    	}
    	chooser.setTitle("Export to file");
    	chooser.getExtensionFilters().add(new ExtensionFilter("Eazy Findings output format", "*.ez"));



    	File fileOut = chooser.showSaveDialog(new Stage());
    	if (fileOut != null) {
	    	if (!fileOut.getName().endsWith(".ez")) {
	    		fileOut = new File(fileOut.getAbsoluteFile().toString() + ".ez");
	    	}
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
        
    	if (filterStage == null) {
    		try {
    			FXMLLoader fXMLLoader = new FXMLLoader(getClass().getResource("/fxml/filterView/FilterMainView.fxml"));

    			Parent root = fXMLLoader.load();
    			filterStage = new Stage();
    			filterStage.setOnHiding(we -> filterStage = null);
    			filterStage.setTitle("Choose filter settings");
    			filterStage.setScene(new Scene(root));
    			filterStage.setResizable(false);

    			filterMainViewController = fXMLLoader.getController();
    			filterMainViewController.init(this);

    			filterStage.show();
    		} catch (IOException ex) {
    			Logger.getLogger(DataTableTabViewController.class.getName()).log(Level.SEVERE, null, ex);
    		}
    	} else {
    		filterStage.toFront();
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
        	InputRepositoryData selectedRow = inputTable.getSelectionModel().getSelectedItem();
        	InputRepository inputRepo = InputRepository.getInstance();

        	if (selectedRow == null || selectedRow.getAnnotations().getGeneName() == null ) {
        		return;
        	}

        	// load browser view
        	FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/browseView/BrowseMainView.fxml"));
        	
        	Parent root = fxmlLoader.load();
        	Stage stage = new Stage();
        	stage.setTitle("Browse gene information");
        	stage.setScene(new Scene(root));
        	
        	BrowseMainViewController browseMainViewController = fxmlLoader.getController();
        	browseMainViewController.init(inputRepo, selectedRow);
        	
            stage.showAndWait();
            
            inputTable.refresh();
            
        } catch (IOException ex) {
            Logger.getLogger(DataTableTabViewController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    
    
    
    
    
    
    
    
    public void refreshTable () {
		inputTableViewController.addGtColumns();
		List<String> columnSortOrder = DbConnectionHolder.getInstance().getConfigDB().getUser().getVisibleColumns();
		int numberOfVariants = inputTableViewController.fillInputTable(columnSortOrder);
		
		varNumberLabel.setText(numberOfVariants + " Variants");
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
    
    
    
    
    
    
    
    

	public TableView<InputRepositoryData> getInputTableView() {
		return inputTable;
	}

	public void setInputTableView(TableView<InputRepositoryData> inputTableView) {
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


    public InputTableViewController getInputTableViewController () {
    	return inputTableViewController;
    }
	
	
    
    
    
    
    
    
    
    
    
}
