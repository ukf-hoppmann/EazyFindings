/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package de.hoppmann.dataReadIn;

import java.util.List;

import de.hoppmann.gui.modelsAndData.TableData;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.util.Callback;

/**
 *
 * @author hoppmann
 */
public class CreateTable {

	private TableView<TableData> tableView;


	
	
	
	
	
	public CreateTable(TableView<TableData> tableView) {
		this.tableView = tableView;
	}

	
	
	
	
	
	public void prepareTable () {
		
		tableView.getColumns().clear();
		tableView.getColumns().add(prepareStoreCol());
		
		
	}
	
	
	
	
	
	/////////////////////////////////////////////////////////////////
	/*
	 * 
	 * TRY IF A COLUMN ENTRY IS NUMERIC IF SO CREATE COLUMN AS NUMERIC
	 * IF NOT CREATE STRING COLUMN
	 * 
	 * ELSE 
	 * 
	 * IN SETTING COLUMN SELECTION PREPARE TO SELECT COLUMNS THAT SHOULD BE READ AS NUMERIC 
	 * 
	 * 
	 */
	////////////////////////////////////////////////////////////////
	
	
	
	
	
	private void fillHeader(List<String> header) {
		
		// add header from imput file
		for (int i = 0; i < header.size(); i++) {
			
			
			final int finalIdx = i;
			
			// create table column and load header
			TableColumn<TableData, String> column = new TableColumn<TableData, String>(header.get(i));
			column.setPrefWidth(60);
			column.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getEntry(finalIdx)));
			
			// add column to table
			tableView.getColumns().add(column);
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	private TableColumn<TableData, Boolean> prepareStoreCol() {
		
		TableColumn<TableData, Boolean> storeCol = new TableColumn<TableData, Boolean>("Store");
		
		
		// define cell value facotry
		storeCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<TableData,Boolean>, ObservableValue<Boolean>>() {
			
			@Override
			public ObservableValue<Boolean> call(CellDataFeatures<TableData, Boolean> param) {
				TableData tableData = param.getValue();
				SimpleBooleanProperty boolProp = new SimpleBooleanProperty(tableData.isStored());
				
				// add listener to check if box is marked
				boolProp.addListener(new ChangeListener<Boolean>() {
					@Override
					public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
						tableData.setStored(newValue);
					}
				});
				
				return boolProp;
			}
		});

		
		
		
		// define cell factory
		storeCol.setCellFactory(new Callback<TableColumn<TableData,Boolean>, TableCell<TableData,Boolean>>() {

			@Override
			public TableCell<TableData, Boolean> call(TableColumn<TableData, Boolean> param) {
				CheckBoxTableCell<TableData, Boolean> cell = new CheckBoxTableCell<TableData, Boolean>();
				return cell;
			}
			
		});
		
		return storeCol;
	}
	
	

    


}
