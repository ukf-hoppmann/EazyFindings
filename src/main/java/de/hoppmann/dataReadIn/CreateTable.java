/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package de.hoppmann.dataReadIn;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableData;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.TablePosition;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.util.Callback;

/**
 *
 * @author hoppmann
 */
public class CreateTable {

	private TableView<TableData> tableView;
	private InputRepository inputRepo = InputRepository.getInstance();

	
	
	
	
	
	public CreateTable(TableView<TableData> tableView) {
		this.tableView = tableView;
		
		prepareTable();
		List<String> header = inputRepo.getHeader();
		fillHeader(header);
		
	}

	
	public CreateTable(TableView<TableData> tableView, List<String> includededHeader) {
		
		this.tableView = tableView;
		
		prepareFileMakerTable();
		fillHeader(includededHeader);
		fillFindingsTable();
		
	}
	
	
	
	
	
	private void prepareFileMakerTable () {
		// make entries copyable
		tableView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
		tableView.setEditable(true);



		final KeyCodeCombination keyCodeCopy = new KeyCodeCombination(KeyCode.C, KeyCodeCombination.CONTROL_ANY);
		tableView.setOnKeyPressed(event -> {
			if (keyCodeCopy.match(event)) {
				copySelectionToClipboard(tableView);
			}
		});
	}
	
	
	
	
	
	private void prepareTable () {
		tableView.getColumns().clear();
		tableView.getColumns().add(prepareStoreCol());
		tableView.getColumns().add(prepareNotesColumn());
		tableView.getColumns().add(prepareNumEvidenceColumn());
		tableView.getColumns().add(preparePathoColumn());
		
		
		
		// make entries copyable
		tableView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        tableView.setEditable(true);
		
		
        
        final KeyCodeCombination keyCodeCopy = new KeyCodeCombination(KeyCode.C, KeyCodeCombination.CONTROL_ANY);
        tableView.setOnKeyPressed(event -> {
        	if (keyCodeCopy.match(event)) {
        		copySelectionToClipboard(tableView);
        	}
        });
		
	}
	

	
	
	
	
	
	
	
	
	@SuppressWarnings("rawtypes")
	private void copySelectionToClipboard (TableView<TableData> table) {
		
		
		ObservableList<TablePosition> posList = table.getSelectionModel().getSelectedCells();
		StringBuilder clipboardString = new StringBuilder();
		int oldRow = -1;
		
		
		
		for (TablePosition p : posList) {
			int row = p.getRow();
			int col = p.getColumn();
			
			Object cell  = table.getColumns().get(col).getCellData(row);
			
			
			if (cell == null)
				cell = "";
			
			
			if (oldRow == row)
				clipboardString.append('\t');
			else if (oldRow != -1)
				clipboardString.append('\n');
			
			clipboardString.append(cell);
			
			oldRow = row;
		}
		
		
		
		
		
		final ClipboardContent clipboardContent = new ClipboardContent();
		clipboardContent.putString(clipboardString.toString().trim());
		Clipboard.getSystemClipboard().setContent(clipboardContent);
		
	}
	
	
	
	
	
	
	
	
	
	private TableColumn<TableData, Boolean> prepareNotesColumn() {

		TableColumn<TableData, Boolean> notesColumn = new TableColumn<TableData, Boolean>("Notes");

		notesColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<TableData,Boolean>, ObservableValue<Boolean>>() {
			@Override
			public ObservableValue<Boolean> call(CellDataFeatures<TableData, Boolean> param) {
				TableData tableData = param.getValue();
				SimpleBooleanProperty booleanProperty = new SimpleBooleanProperty(tableData.hasNotes());
				return booleanProperty;
			}
		});

		
		
		notesColumn.setCellFactory(new Callback<TableColumn<TableData,Boolean>, TableCell<TableData,Boolean>>() {
			@Override
			public TableCell<TableData, Boolean> call(TableColumn<TableData, Boolean> param) {

				return new TableCell<TableData, Boolean>() {
					@Override
					protected void updateItem(Boolean item, boolean empty) {
						super.updateItem(item, empty);
						
						if (item == null || !item) {
							setText("");
							setStyle("");
						} else if (item) {
							setStyle("-fx-background-color: green");
						}
					}
				};
			}
		});



		return notesColumn;
		}
	
	
	
	
	
	
	
	
	
	private TableColumn<TableData, String> prepareNumEvidenceColumn () {
		
		
		TableColumn<TableData, String> numEvidecnceCol = new TableColumn<TableData, String>("# Evidences");
		numEvidecnceCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<TableData,String>, ObservableValue<String>>() {
			
			@Override
			public ObservableValue<String> call(CellDataFeatures<TableData, String> param) {
				TableData tableData = param.getValue();
				SimpleStringProperty stringProperty = new SimpleStringProperty(tableData.getNumberOfEvidences());
				
				return stringProperty;
			}
		});
		
		return numEvidecnceCol;
	}
	
	
	
	
	
	
	
	
	private TableColumn<TableData, String> preparePathoColumn () {
		
		
		TableColumn<TableData,String> pathoCol = new TableColumn<TableData, String>("Evidences");
		
		pathoCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<TableData,String>, ObservableValue<String>>() {
			@Override
			public ObservableValue<String> call(CellDataFeatures<TableData, String> param) {
				TableData tableData = param.getValue();
				SimpleStringProperty stringProperty = new SimpleStringProperty(tableData.getEvidences());
				
				return stringProperty;
			}
		});
		
		
		return pathoCol;
	}
	
	
	
	
	

	
	
	
	
	private TableColumn<TableData, Boolean> prepareStoreCol() {
		
		TableColumn<TableData, Boolean> storeCol = new TableColumn<TableData, Boolean>("Store");
		
		
		// define cell value facotry
		storeCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<TableData,Boolean>, ObservableValue<Boolean>>() {
			
			@Override
			public ObservableValue<Boolean> call(CellDataFeatures<TableData, Boolean> param) {
				TableData tableData = param.getValue();
				SimpleBooleanProperty boolProp = new SimpleBooleanProperty(tableData.isSelected());
				
				// add listener to check if box is marked
				boolProp.addListener(new ChangeListener<Boolean>() {
					@Override
					public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
						tableData.setSelected(newValue);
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
	
	

	
	private void fillHeader(List<String> reducedHeaderList) {

		if (inputRepo.getHeader() == null) {
			return;
		}

		List <String> fullHeader = inputRepo.getHeader();
		List<String> header = new LinkedList<String>();

		Map<String, Integer> headerMap = new HashMap<String, Integer>();
		header = fullHeader.stream().distinct().filter(reducedHeaderList::contains).collect(Collectors.toList());
		
		for (String curHeader : header) {
			
			final int finalIdx = fullHeader.indexOf(curHeader);
			TableColumn<TableData, String> column = new TableColumn<TableData, String>(curHeader);
			column.setPrefWidth(60);
			column.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getEntry(finalIdx)));
			
			tableView.getColumns().add(column);
		}
	}
	
	
	
	
	
	
	
	
	
	public int fillInputTable () {
		
		int numberOfVariants = 0;
		
		if (inputRepo.getRowData() == null) {
			return numberOfVariants;
		}
		
		List<TableData> lines = inputRepo.getRowData();
		
		tableView.getItems().clear();

		lines.forEach(curLine -> {
			if(curLine.isKeep()) {
				tableView.getItems().add(curLine);
			}
		});
		
		
		for (TableData curRow : inputRepo.getRowData()) {
			if (curRow.isKeep()) {
				numberOfVariants++;
			}
		}
		
		return numberOfVariants;
	}
	
	
	
	
	
	
	
	
	public int fillFindingsTable() {

		int numberOfVariants = 0;
		
		if (inputRepo.getRowData() == null) {
			return numberOfVariants;
		}
		
		List<TableData> lines = inputRepo.getRowData();

		tableView.getItems().clear();
		lines.forEach(curLine -> {
			if (curLine.isSelected()) {
				tableView.getItems().add(curLine);
			}
		});
		

		for (TableData curRow : inputRepo.getRowData()) {
			if (curRow.isSelected()) {
				numberOfVariants++;
			}
		}
		
		return numberOfVariants;
		
	}
	
	
	
	
	
	
	

}
