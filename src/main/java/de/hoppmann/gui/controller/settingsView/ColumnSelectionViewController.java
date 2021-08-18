/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.settingsView;

import java.net.URL;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Set;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.config.User;
import de.hoppmann.gui.modelsAndData.InputRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ListView;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class ColumnSelectionViewController implements Initializable {


	ObservableList<String> header = FXCollections.observableArrayList();

	@FXML private ListView<String> visibleColumnsListView;
	@FXML private ListView<String> excludedColumnsView;
	
	
	
	
	private void loadListViews () {
		User user = DbConnectionHolder.getInstance().getConfigDB().getUser();

		List<String> visibleColumns = user.getVisibleColumns();
		visibleColumnsListView.getItems().clear();
		excludedColumnsView.getItems().clear();
		
		if (visibleColumns == null || visibleColumns.size() == 0) {
			visibleColumnsListView.getItems().addAll(InputRepository.getInstance().getAllVarList());
		} else {
			visibleColumnsListView.getItems().addAll(visibleColumns);
			List<String> excludedColumnsList = new LinkedList<>(InputRepository.getInstance().getAllVarList());
//					new HashSet<String>(InputRepository.getInstance().getAllVarList());
			Collections.sort(excludedColumnsList);
			excludedColumnsList.removeAll(visibleColumns);
			
			excludedColumnsView.getItems().addAll(excludedColumnsList);
			excludedColumnsView.getItems().removeIf(s -> s.startsWith("gtType"));
			excludedColumnsView.getItems().removeIf(s -> s.startsWith("gtDepth"));
		}
		
		
	}
	
	
	
	 @FXML
	 private void addButtonAction() {
		 String curSelection = visibleColumnsListView.getSelectionModel().getSelectedItem();
		 if (curSelection != null) {
			 visibleColumnsListView.getItems().remove(curSelection);
			 excludedColumnsView.getItems().add(curSelection);
		 }
	 }
	 
	 @FXML
	 private void removeButtonAction() {
		String curSelection = excludedColumnsView.getSelectionModel().getSelectedItem();
		if (curSelection != null) {
			Collections.reverse(visibleColumnsListView.getItems());
			visibleColumnsListView.getItems().add(curSelection);
			Collections.reverse(visibleColumnsListView.getItems());
			excludedColumnsView.getItems().remove(curSelection);
		}
	 }
	
	 
	 @FXML
	 private void upButtonAction() {
		 int selectionIndex = visibleColumnsListView.getSelectionModel().getSelectedIndex();
		 if (selectionIndex > 0) {
			 Collections.swap(visibleColumnsListView.getItems(), selectionIndex, selectionIndex - 1);
			 visibleColumnsListView.getSelectionModel().select(selectionIndex - 1);
		 }
	 }
	 
	 @FXML
	 private void downButtonAction () {
		 int selectionIndex = visibleColumnsListView.getSelectionModel().getSelectedIndex();
		 if (selectionIndex < visibleColumnsListView.getItems().size() - 1) {
			 Collections.swap(visibleColumnsListView.getItems(), selectionIndex, selectionIndex + 1);
			 visibleColumnsListView.getSelectionModel().select(selectionIndex + 1);
		 }
	 }

	 
	 protected void storeSettings() {
		 User user = DbConnectionHolder.getInstance().getConfigDB().getUser();
		 user.setVisibleColumns(new LinkedList<String>(visibleColumnsListView.getItems()));
	 }
	 
	 

	public void init () {
		loadListViews();
	}




	/**
	 * Initializes the controller class.
	 */
	@Override
	public void initialize(URL url, ResourceBundle rb) {





	}    

}
