/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.mainView;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.dataReadIn.CreateTable;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableData;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableView;
import javafx.scene.control.Alert.AlertType;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class StoredFindingsTabViewController implements Initializable {

	@FXML private TableView<TableData> findingsTable = new TableView<TableData>();
	
	
	
	
	
	
	
	
	@FXML
	private void fileMakerButtonAction(ActionEvent event) {

		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("TO BE IMPLEMENTED");
		alert.setHeaderText(null);
		alert.setContentText("TO BE IMPLEMENTED");
		alert.showAndWait();
		
	}
	
	
	
	
	
	@FXML
	private void exportButtonAction(ActionEvent event) {
		
		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("TO BE IMPLEMENTED");
		alert.setHeaderText(null);
		alert.setContentText("TO BE IMPLEMENTED");
		alert.showAndWait();
		
		
	}
	
	
	
	
	
	protected void init(InputRepository input) {
		if (input != null) {
			CreateTable createTable = new CreateTable(findingsTable, input);
			createTable.fillFindingsTable();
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
