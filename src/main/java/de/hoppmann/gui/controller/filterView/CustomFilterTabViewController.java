/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.filterView;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.gui.modelsAndData.FilterSettings;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.FilterSettings.CustomFilterData;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class CustomFilterTabViewController implements Initializable {

	@FXML TableView<CustomFilterPrepareColumns> tableView;
	@FXML TableColumn<CustomFilterPrepareColumns, String> columnCol;
	@FXML TableColumn<CustomFilterPrepareColumns, String> filterTypeCol;
	@FXML TableColumn<CustomFilterPrepareColumns, String> valueCol;

	private FilterSettings filterSettings = FilterSettings.getInstance();

	private List<CustomFilterPrepareColumns> tableRowList =FXCollections.observableArrayList();




	@FXML
	private void newCustomFilter() {
		tableRowList.add(new CustomFilterPrepareColumns());
		refreshTable();
	}


	private void refreshTable() {
		tableView.getItems().clear();
		tableView.getItems().addAll(tableRowList);
	}


	protected void clear() {
		tableRowList.clear();
		refreshTable();
	}



	private String checkString(String string) {

		if (string != null && !string.trim().isEmpty()) {
			return string;
		} else {
			return null;
		}


	}

	protected void storeSettings() {
		filterSettings.getCustomFilterList().clear();
		for (CustomFilterPrepareColumns curRow : tableRowList) {
			if (checkString(curRow.getColumn()) != null && checkString(curRow.getFilterType()) != null && checkString(curRow.getFilterValue()) != null) {
				filterSettings.addCustomFilterData(curRow.getColumn(), curRow.getFilterType(), curRow.getFilterValue());;
			}
		}
	}


	private void restoreTable() {
		tableRowList.clear();
		for (CustomFilterData curRow : filterSettings.getCustomFilterList()) {
			CustomFilterPrepareColumns col = new CustomFilterPrepareColumns();
			col.getColumnBox().setValue(curRow.getColumnName());
			col.getFilterTypeBox().setValue(curRow.getFilterType());
			col.getValueField().setText(curRow.getFilterValue());
			tableRowList.add(col);
		}
		refreshTable();
	}



	public void init() {
		if (filterSettings.getCustomFilterList().size() > 0)
			restoreTable();
		else
			newCustomFilter();
	}




	@Override
	public void initialize(URL url, ResourceBundle rb) {
		columnCol.setCellValueFactory(new PropertyValueFactory<CustomFilterPrepareColumns, String>("columnBox"));
		filterTypeCol.setCellValueFactory(new PropertyValueFactory<CustomFilterPrepareColumns, String>("filterTypeBox"));
		valueCol.setCellValueFactory(new PropertyValueFactory<CustomFilterPrepareColumns, String>("valueField"));
		tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
		//    	tableView.setStyle("-fx-base: transparent;-fx-background-color: white;");
		//    	tableView.setStyle("-fx-background-color: transparent;");

		//    	.table-view {
		//    	    -fx-base: transparent;
		//    	    -fx-background-color: transparent;
		//    	}

	}








	protected class CustomFilterPrepareColumns {


		private ComboBox<String> columnBox = new ComboBox<String>();
		private ChoiceBox<String> filterTypeBox = new ChoiceBox<String>();
		private TextField valueField = new TextField();


		public CustomFilterPrepareColumns () {
			prepareElements();
		}

		private void prepareElements() {
			filterTypeBox.getItems().addAll(FilterSettings.getInstance().getFilterTypeChoiceList());

			columnBox.getItems().addAll(InputRepository.getInstance().getAllVarList());
			TextFields.bindAutoCompletion(columnBox.getEditor(), InputRepository.getInstance().getAllVarList());
		}


		public String getFilterType() {
			return filterTypeBox.getValue();
		}
		public String getColumn() {
			return columnBox.getValue();
		}
		public String getFilterValue() {
			return valueField.getText();
		}
		public ComboBox<String> getColumnBox() {
			return columnBox;
		}
		public ChoiceBox<String> getFilterTypeBox() {
			return filterTypeBox;
		}
		public TextField getValueField() {
			return valueField;
		}

	}
}