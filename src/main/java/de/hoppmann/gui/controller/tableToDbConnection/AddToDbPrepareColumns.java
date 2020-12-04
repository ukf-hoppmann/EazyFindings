package de.hoppmann.gui.controller.tableToDbConnection;

import de.hoppmann.databases.DbConnectionHolder;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

@SuppressWarnings("rawtypes")
public class AddToDbPrepareColumns {



	private TextField patIdInInputField = new TextField();
	private TextField patIdInDbField = new TextField();
	private ChoiceBox<String> runNumberBox = new ChoiceBox<String>();
	private CheckBox addToDbBox = new CheckBox();

	private AddToDbTableData tableData;
	private TableView tableView;



	public AddToDbPrepareColumns(AddToDbTableData tableData, TableView tableView) {
		this.tableData = tableData;
		this.tableView = tableView;

		addListener();
		preparePatIdInInputFiled();
		preparePatIdInDbField();
		prepareRunNumberBox();
		prepareAddToDbBox();
	}





	private void addListener () {


		runNumberBox.valueProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				tableData.setRunInfo(tableData.getRunNumberRunInfoMap().get(newValue));
				prepareAddToDbBox();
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
	}




	private void preparePatIdInDbField () {
		if (tableData.getPatIdInTable() != null &&  tableData.getFullPatIdInDbList().contains(tableData.getPatIdInTable())) {
			patIdInDbField.setText(tableData.getPatIdInTable());
			tableData.setPatInfo(tableData.getPatIdPatInfoMap().get(tableData.getPatIdInTable()));
		}
		patIdInDbField.setEditable(false);
	}




	private void prepareRunNumberBox () {
		if (patIdInDbField != null) {
			runNumberBox.getItems().clear();
			runNumberBox.getItems().addAll(tableData.getRunNumberList());
			if (tableData.getRunNumberList() != null && tableData.getRunNumberList().size() > 0) {
				runNumberBox.getSelectionModel().selectLast();
			}
			runNumberBox.prefWidthProperty().bind(tableView.widthProperty().divide(4));
		}
	}


	private boolean isInDb () {
		if (tableData.getPatInfo() != null && tableData.getRunInfo() != null && !DbConnectionHolder.getInstance().getVariantsDB().patientHasVariants(tableData.getPatInfo(), tableData.getRunInfo())) {
			return true;
		} else {
			return false;
		}
	}


	private void prepareAddToDbBox () {
		if (isInDb()) {
			addToDbBox.setSelected(true);
			addToDbBox.setDisable(false);
		} else {
			addToDbBox.setSelected(false);
			addToDbBox.setDisable(true);
//			addToDbBox.setVisible(false);
		}
	}





	public TextField getPatIdInInputField() {
		return patIdInInputField;
	}


	public void setPatIdInInputField(TextField patIdInInputField) {
		this.patIdInInputField = patIdInInputField;
	}


	public ChoiceBox<String> getRunNumberBox() {
		return runNumberBox;
	}

	public TextField getPatIdInDbField() {
		return patIdInDbField;
	}

	public void setPatIdInDbField(TextField patIdInDbField) {
		this.patIdInDbField = patIdInDbField;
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
