/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.mainView;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.HashSet;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

import de.hoppmann.databases.dataDB.config.ConfigDB;
import de.hoppmann.databases.dataDB.config.User;
import de.hoppmann.gui.controller.browseView.BrowseMainViewController;
import de.hoppmann.gui.controller.outputTableView.BillingTableViewController;
import de.hoppmann.gui.controller.panel.PanelTabViewController;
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
public class StoredFindingsTabViewController implements Initializable {

//	@FXML private TableView<TableData> findingsTable = new TableView<TableData>();
	@FXML private AnchorPane inputTableView;
	@FXML private InputTableViewController inputTableViewController;
	@FXML private Label varNumberLabel;
	@FXML private DataTableTabViewController dataTableTabViewController;
	
	private TableView<TableDataNew> findingsTable;
	
	

	
	
	@FXML
	private void fileMakerButtonAction(ActionEvent event) {

		InputRepository findings = InputRepository.getInstance();
		User user = ConfigDB.getInstance().getUser();
		
		if (findings.getRowData() == null) {
			return;
		}
		
		
		
		try {
			
			FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/mainView/panel/BillingTableView.fxml"));
			
			Parent root;	
			root = fxmlLoader.load();
			
			Stage stage = new Stage();
			stage.setTitle("FileMaker Table");
			stage.setScene(new Scene(root));
			
			BillingTableViewController billingTableViewController = fxmlLoader.getController();
			billingTableViewController.init(user.getFileMakerExportListColAsList());
			
			stage.show();
			
		} catch (IOException e) {
			Logger.getLogger(PanelTabViewController.class.getName()).log(Level.SEVERE, null, e);
		}
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	@FXML
	private void exportButtonAction(ActionEvent event) {
		
		User user = ConfigDB.getInstance().getUser();
		
		FileChooser chooser = new FileChooser();
		if (user.getLastSavedFilePath() != null && new File(user.getLastSavedFilePath()).exists()) {
			chooser.setInitialDirectory(new File(user.getLastSavedFilePath()));
		}
		chooser.setTitle("Save filtered file");
		chooser.getExtensionFilters().add(new ExtensionFilter("Eazy Findings output format", "*.ez"));
		
		
		
		File fileOut = chooser.showSaveDialog(new Stage());
		if (!fileOut.getName().endsWith(".ez")) {
			fileOut = new File(fileOut.getAbsoluteFile().toString() + ".ez");
		}
		
		
		
		try {
			new FileOutWriter().exportToFile(fileOut, false);
		} catch (Exception e) {
			Alert errorAlert = new Alert(AlertType.ERROR);
			errorAlert.setHeaderText(null);
			errorAlert.setContentText("An error occured while saving the file!");
			errorAlert.showAndWait();
		}
		
		
	}
	
	
	
	
	


	@FXML
	protected void browseButtonAction (ActionEvent event) {
		try {

			// get current selected line and the gene Names
			TableDataNew selectedRow = findingsTable.getSelectionModel().getSelectedItem();
			User user = ConfigDB.getInstance().getUser();
			InputRepository input = InputRepository.getInstance();
			if (user.getGeneCol() == null || input.getHeader() == null || input.getHeaderMap().get(user.getGeneCol()) == null || selectedRow == null) {
				return;
			}

			Set<String> geneNameSet = new HashSet<String>(Arrays.asList(selectedRow.getGene().split(",")));


			// load browser view
			FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/browseView/BrowseMainView.fxml"));

			Parent root = fxmlLoader.load();
			Stage stage = new Stage();
			stage.setTitle("Browse gene information");
			stage.setScene(new Scene(root));

			BrowseMainViewController browseMainViewController = fxmlLoader.getController();
			browseMainViewController.init(geneNameSet, input, selectedRow);

			stage.showAndWait();
			
			refreshTable();


		} catch (IOException ex) {
			Logger.getLogger(DataTableTabViewController.class.getName()).log(Level.SEVERE, null, ex);
		}
	}



	
	
	

	public void refreshTable () {
		if (InputRepository.getInstance().getHeader() != null) {
			int numberOfVariants = inputTableViewController.fillFindingsTable();
			varNumberLabel.setText(numberOfVariants + " Variants");
		}
	}




	
	
	
	
	
	protected void init() {
		
		refreshTable();
		
		
	}
	
	
	
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    	
    	
    	findingsTable = inputTableViewController.getInputTableView();
    	
    	findingsTable.setOnMouseClicked(new EventHandler<MouseEvent>() {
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
    
}
