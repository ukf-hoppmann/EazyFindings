/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.settingsView;

import java.net.URL;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.config.User;
import de.hoppmann.gui.modelsAndData.InputRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ListView;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class FilemakerColumnsViewController implements Initializable {



	@FXML private ListView<String> headerColumns;
	@FXML private ListView<String> chosenColumns;



	private void fillTables() {
		
		chosenColumns.getItems().clear();
		headerColumns.getItems().clear();
		
		User user = DbConnectionHolder.getInstance().getConfigDB().getUser();
		if (user != null && user.getFileMakerExportListCol() != null && user.getFileMakerExportListColAsList().size() > 0) {
			List<String> headerList = new LinkedList<String>(InputRepository.getInstance().getAllVarList()); 
			List<String> selectedHeaderList = new LinkedList<String>(user.getFileMakerExportListColAsList());
			
			headerList.removeAll(selectedHeaderList);
			Collections.sort(headerList);
			
			chosenColumns.getItems().addAll(selectedHeaderList);
			chosenColumns.getItems().removeIf(item -> item.isEmpty());
			headerColumns.getItems().addAll(headerList);
		} else {
			headerColumns.getItems().addAll(InputRepository.getInstance().getAllVarList());
		}
	}

	
	





	@FXML
	private void upButtonAction (ActionEvent event) {
		int selectionIndex = chosenColumns.getSelectionModel().getSelectedIndex();
		if (selectionIndex > 0) {
			Collections.swap(chosenColumns.getItems(), selectionIndex, selectionIndex - 1);
			chosenColumns.getSelectionModel().select(selectionIndex - 1); 
		}
	}
	
	
	
	@FXML
	private void downButtonAction (ActionEvent event) {
		int selectionIndex = chosenColumns.getSelectionModel().getSelectedIndex();
		if (selectionIndex < chosenColumns.getItems().size() - 1) {
			Collections.swap(chosenColumns.getItems(), selectionIndex, selectionIndex + 1);
			chosenColumns.getSelectionModel().select(selectionIndex + 1);
		}
	}



	@FXML
	private void addButtonAction (ActionEvent event) {
		String curSelection = headerColumns.getSelectionModel().getSelectedItem();
		if (curSelection != null) {
			chosenColumns.getItems().add(curSelection);
			headerColumns.getItems().remove(curSelection);
		}
	}






	@FXML
	private void removeButtonAction (ActionEvent event) {
		
		String curSelection = chosenColumns.getSelectionModel().getSelectedItem();
		if (curSelection != null) {
			headerColumns.getItems().add(curSelection);
			Collections.sort(headerColumns.getItems());
			chosenColumns.getItems().remove(curSelection);
			
		}
	}





	protected void storeSettings() {
		User user = DbConnectionHolder.getInstance().getConfigDB().getUser();
		String columListString = String.join(",", chosenColumns.getItems());
		user.setFileMakerExportListCol(columListString);
	}








	protected void init() {
		fillTables();
	}














	/**
	 * Initializes the controller class.
	 */
	@Override
	public void initialize(URL url, ResourceBundle rb) {


	}    

}
