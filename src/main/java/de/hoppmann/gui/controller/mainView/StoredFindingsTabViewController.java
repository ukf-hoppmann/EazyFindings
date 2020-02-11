/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.mainView;

import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.dataReadIn.CreateTable;
import de.hoppmann.databases.configDB.config.ConfigDB;
import de.hoppmann.databases.configDB.config.User;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableData;
import de.hoppmann.handleOutput.FileOutWriter;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class StoredFindingsTabViewController implements Initializable {

	@FXML private TableView<TableData> findingsTable = new TableView<TableData>();
	@FXML private Label varNumberLabel;
	
	
	

	
	
	@FXML
	private void fileMakerButtonAction(ActionEvent event) {

//		InputRepository findings = InputRepository.getInstance();
//		User user = ConfigDB.getInstance().getUser();
//
//		if (findings.getRowData() == null) {
//			return;
//		}
//		
//		
//		for (TableData curRow : findings.getRowData()) {
//			if (curRow.isSelected()) {
//				
//				
//				
//				
//			}
//		}
//		
		
		
		
		
		
		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("TO BE IMPLEMENTED");
		alert.setHeaderText(null);
		alert.setContentText("TO BE IMPLEMENTED");
		alert.showAndWait();
		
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
	
	
	
	
	
	
	
	
	
	
	
	
	
	protected void init() {
		
		if (InputRepository.getInstance().getHeader() != null) {
			CreateTable createTable = new CreateTable(findingsTable);
			int numberOfVariants = createTable.fillFindingsTable();
			varNumberLabel.setText(numberOfVariants + " Variants");
		}
		
		
	}
	
	
	
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
	// TODO
    }    
    
}
