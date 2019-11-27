/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.settingsView;

import java.net.URL;
import java.util.Arrays;
import java.util.HashSet;
import java.util.ResourceBundle;
import java.util.Set;

import de.hoppmann.databases.configDB.config.ConfigDB;
import de.hoppmann.databases.configDB.config.User;
import de.hoppmann.gui.modelsAndData.InputRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.util.Callback;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class FilemakerColumnsViewController implements Initializable {

	
	
	@FXML private ListView<String> headerColumns;
	@FXML private ListView<String> chosenColumns;
	private Set<String> selectedItemsSet = new HashSet<String>();
	
	
	
	
	
	private void loadHeaderColumn() {
		
		InputRepository input = InputRepository.getInstance();
		
		ObservableList<String> headerList = FXCollections.observableArrayList(input.getHeader());
		headerColumns.setItems(headerList);
		
	}
	
	
	
	
	
	
	private void loadChosenColumn() {
		
		User user = ConfigDB.getInstance().getUser();
		
		if (user.getFileMakerExportListCol() != null || !user.getFileMakerExportListCol().isEmpty()) {
			selectedItemsSet.clear();
			selectedItemsSet.addAll(Arrays.asList(user.getFileMakerExportListCol().split(",")));
		}
		
		chosenColumns.setItems(FXCollections.observableArrayList(selectedItemsSet));
		
	}
	
	
	
	
	
	
	
	@FXML
	private void addButtonAction () {
	
		String curSelection = headerColumns.getSelectionModel().getSelectedItem();
		if (curSelection != null) {
			selectedItemsSet.add(curSelection);
		}
		
		loadChosenColumn();
	}
	
	
	
	
	
	
	@FXML
	private void removeButtonAction () {
		
		String curSelection = chosenColumns.getSelectionModel().getSelectedItem();
		selectedItemsSet.remove(curSelection);
		loadChosenColumn();
		
	}
	
	
	
	
	
	
	@FXML
	private void checkEntriesButtonAction () {

		String defaultBackground = "-fx-control-inner-background: derive(-fx-base,80%);";
		String highlightedBackground = "-fx-control-inner-background: derive(palegreen, 50%)";
		
		Set<String> headerSet = new HashSet<String>(InputRepository.getInstance().getHeader());
		Set<String> falseEntries = selectedItemsSet;
		
		falseEntries.removeAll(headerSet);
		
		for (String curEntry : falseEntries) {
			
			System.out.println(curEntry);
			
			
			
			
			
			chosenColumns.setCellFactory(new Callback<ListView<String>, ListCell<String>>() {
				
				@Override
				public ListCell<String> call(ListView<String> arg0) {
					return new ListCell<String>() {
						@Override
						protected void updateItem(String item, boolean empty) {
							super.updateItem(item, empty);
							
							if (selectedItemsSet.contains(item)) {
								setStyle(highlightedBackground);
								setText(curEntry);
							} else {
								setStyle(defaultBackground);
								setText(curEntry);
							}
						}
					};
				}
			});
			
			
			
			
			
			
		}
		
		
	
	}
	
	
	
	
	
	
	private void initChosenColumn() {
		
		User user = ConfigDB.getInstance().getUser();
		if (user.getFileMakerExportListCol() != null) {
			selectedItemsSet = new HashSet<String>(Arrays.asList(user.getFileMakerExportListCol().split(",")));
		}
		loadChosenColumn();
	}
	
	
	
	
	
	
	
	protected void storeSettings() {
		
		User user = ConfigDB.getInstance().getUser();
		
		String columListString = String.join(",", selectedItemsSet);
		
		user.setFileMakerExportListCol(columListString);
		
	}
	
	
	
	
	
	
	
	
	protected void init() {
		loadHeaderColumn();
		loadChosenColumn();
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {

    	
    	
    	
    	
    	
    	
    
    }    
    
}
