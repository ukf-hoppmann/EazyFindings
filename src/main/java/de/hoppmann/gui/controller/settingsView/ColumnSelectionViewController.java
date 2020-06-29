/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.settingsView;

import java.net.URL;
import java.util.Arrays;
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

	@FXML private ListView<String> allVarListView;
	@FXML private ListView<String> chosenColumnsView;
	private Set<String> selectedColumnsSet = new HashSet<String>();

	
	
	
	private void fillAllVarList () {
		ObservableList<String> allVarList = FXCollections.observableArrayList(InputRepository.getInstance().getAllVarList());
		System.out.println(allVarList);
		allVarList.addAll(allVarList);
	}
	
	
	
	
	private void loadChosenColumns () {
		chosenColumnsView.setItems(FXCollections.observableArrayList(selectedColumnsSet));
	}
	
	
	
	 @FXML
	 private void addButtonAction() {
		 String curSelection = allVarListView.getSelectionModel().getSelectedItem();
		 if (curSelection != null) {
			 selectedColumnsSet.add(curSelection);
		 }
		 
		 loadChosenColumns();
	 }
	 
	 @FXML
	 private void removeButtonAction() {
		String curSelection = chosenColumnsView.getSelectionModel().getSelectedItem();
		selectedColumnsSet.remove(curSelection);
		loadChosenColumns();
	 }
	

	 
	 private void fillSelectedItemSet () {
		 User user = DbConnectionHolder.getConfigDB().getUser();
		 System.out.println(user);
		 if ( user.getVisibleColumns() != null) {
			 selectedColumnsSet = new HashSet<String>(user.getVisibleColumns());
		 }
	 }
	 
	 
	 
//	 private void initChosenColumn() {
//		 fillSelectedItemSet();
//		 loadChosenColumns();
//	 }
	 
	 
	 
	 protected void storeSettings() {
		 User user = DbConnectionHolder.getConfigDB().getUser();
		 user.setVisibleColumns(new LinkedList<String>(selectedColumnsSet));
	 }
	 
	 

	public void init () {
		fillAllVarList();
		fillSelectedItemSet();
		loadChosenColumns();
	}




	/**
	 * Initializes the controller class.
	 */
	@Override
	public void initialize(URL url, ResourceBundle rb) {





	}    

}
