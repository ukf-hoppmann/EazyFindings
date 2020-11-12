package de.hoppmann.gui.controller.tableToDbConnection;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

@SuppressWarnings("rawtypes")
public class AddToDbPrepareColumns {

	
	
	private TextField patIdInInputField = new TextField();
	private ChoiceBox<String> patIdInDbBox = new ChoiceBox<String>();
	private ChoiceBox<String> runNumberBox = new ChoiceBox<String>();
	private CheckBox addToDbBox = new CheckBox();
	
	private AddToDbTableData tableData;
	private TableView tableView;
	
	
	
	public AddToDbPrepareColumns(AddToDbTableData tableData, TableView tableView) {
		this.tableData = tableData;
		this.tableView = tableView;
		
		addListener();
		preparePatIdInInputFiled();
		preparePatIdInDbBox();
		prepareAddToDbBox();
	}
	
	
	
	
	
	private void addListener () {
		patIdInDbBox.valueProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				tableData.setPatInfo(tableData.getPatIdPatInfoMap().get(newValue));
				prepareRunNumberBox();
				prepareAddToDbBox();
			}
		});
		
		
		
		runNumberBox.valueProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				tableData.setRunInfo(tableData.getRunNumberRunInfoMap().get(newValue));
			}
		});
		
		
		addToDbBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				tableData.setAddToDb(newValue);
			}
		});
		
		
	}
	
	
	
	
	
	
	private void preparePatIdInInputFiled () {
		patIdInInputField.setText(tableData.getPatIdInTable());
		patIdInInputField.setEditable(false);
		patIdInInputField.prefWidthProperty().bind(tableView.widthProperty().divide(4));
	}
	
	
	
	
	private void preparePatIdInDbBox () {
		patIdInDbBox.getItems().clear();
		patIdInDbBox.getItems().addAll(tableData.getFullPatIdInDbList());
		if (tableData.getPatIdInTable() != null &&  tableData.getFullPatIdInDbList().contains(tableData.getPatIdInTable())) {
			patIdInDbBox.getSelectionModel().select(tableData.getPatIdInTable());
		}
		patIdInDbBox.prefWidthProperty().bind(tableView.widthProperty().divide(4));
	}
	
	
	
	
	private void prepareRunNumberBox () {
		runNumberBox.getItems().clear();
		runNumberBox.getItems().addAll(tableData.getRunNumberList());
		if (tableData.getRunNumberList() != null && tableData.getRunNumberList().size() > 0) {
			runNumberBox.getSelectionModel().selectLast();
		}
		runNumberBox.prefWidthProperty().bind(tableView.widthProperty().divide(4));
	}
	
	
	
	
	private void prepareAddToDbBox () {
		if (tableData.getPatInfo() != null && tableData.getRunInfo() != null) {
			addToDbBox.setSelected(true);
		} else {
			addToDbBox.setSelected(false);
		}
	}

	
	
	
	
	
	
	

	public TextField getPatIdInInputField() {
		return patIdInInputField;
	}


	public void setPatIdInInputField(TextField patIdInInputField) {
		this.patIdInInputField = patIdInInputField;
	}


	public ChoiceBox<String> getPatIdInDbBox() {
		return patIdInDbBox;
	}


	public void setPatIdInDbBox(ChoiceBox<String> patIdInDbBox) {
		this.patIdInDbBox = patIdInDbBox;
	}


	public ChoiceBox<String> getRunNumberBox() {
		return runNumberBox;
	}


	public void setRunNumberBox(ChoiceBox<String> runNumberBox) {
		this.runNumberBox = runNumberBox;
	}


	public CheckBox getAddToDbBox() {
		return addToDbBox;
	}


	public void setAddToDbBox(CheckBox addToDbBox) {
		this.addToDbBox = addToDbBox;
	}


	public AddToDbTableData getTableData() {
		return tableData;
	}





	
	
	
}
