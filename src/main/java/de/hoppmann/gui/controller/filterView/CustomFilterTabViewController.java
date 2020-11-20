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

	//    private void prepareBox(ComboBox<String> cBox, String selection) {
	//    	
	//    	cBox.getItems().addAll(possibleHeader);
	//    	cBox.setEditable(true);
	//    	TextFields.bindAutoCompletion(cBox.getEditor(), possibleHeader);
	//    	
	//    	if (possibleHeader.contains(selection)) {
	//    		cBox.getSelectionModel().select(selection);
	//    	} else {
	//    		cBox.getSelectionModel().clearSelection();
	//    	}
	//    	
	//    }
	//    
	//    
	//    
	//    
	//    
	//    private void prepareValueField (TextField textField, String selection) {
	//    	if (selection != null) {
	//    		textField.setText(selection);
	//    	} else {
	//    		textField.setText(null);
	//    	}
	//    }
	//
	//    
	//    
	//    
	//    private void prepareFilterType (ChoiceBox<String> choiceBox, String selection) {
	//
	//    	if (selection != null) {
	//    		if (filterSettings.getFilterTypeChoiceList().contains(selection)) {
	//    			choiceBox.getSelectionModel().select(selection);
	//    		}
	//    	} else {
	//    		choiceBox.getSelectionModel().clearSelection();
	//    	}
	//    	
	//    	
	//    }





	//    protected void fillBoxes() {
	//    	
	//    	ObservableList<String> choiceList = filterSettings.getFilterTypeChoiceList();
	//    	possibleHeader = InputRepository.getInstance().getAllVarList();
	//    	
	//    	filterTypeChoiceBox1.setItems(choiceList);
	//        filterTypeChoiceBox2.setItems(choiceList);
	//        filterTypeChoiceBox3.setItems(choiceList);
	//        filterTypeChoiceBox4.setItems(choiceList);
	//        
	//        prepareBox(colCBox1, filterSettings.getCustomCol1());
	//        prepareBox(colCBox2, filterSettings.getCustomCol2());
	//        prepareBox(colCBox3, filterSettings.getCustomCol3());
	//        prepareBox(colCBox3, filterSettings.getCustomCol4());
	//        
	//        
	//        prepareFilterType(filterTypeChoiceBox1, filterSettings.getFilterType1());
	//        prepareFilterType(filterTypeChoiceBox2, filterSettings.getFilterType2());
	//        prepareFilterType(filterTypeChoiceBox3, filterSettings.getFilterType3());
	//        prepareFilterType(filterTypeChoiceBox4, filterSettings.getFilterType4());
	//        
	//        
	//        prepareValueField(valueField1, filterSettings.getFilterValue1());
	//        prepareValueField(valueField2, filterSettings.getFilterValue2());
	//        prepareValueField(valueField3, filterSettings.getFilterValue3());
	//        prepareValueField(valueField4, filterSettings.getFilterValue4());
	//        
	//    }






	//    protected void clearAllFields () {
	//    	filterSettings.setCustomCol1(null);
	//    	filterSettings.setCustomCol2(null);
	//    	filterSettings.setCustomCol3(null);
	//    	filterSettings.setCustomCol4(null);
	//    	
	//    	filterSettings.setFilterType1(null);
	//    	filterSettings.setFilterType2(null);
	//    	filterSettings.setFilterType3(null);
	//    	filterSettings.setFilterType4(null);
	//    	
	//    	filterSettings.setFilterValue1(null);
	//    	filterSettings.setFilterValue2(null);
	//    	filterSettings.setFilterValue3(null);
	//    	filterSettings.setFilterValue4(null);
	//    	
	//    	
	//    	fillBoxes();
	//    }




	//    public void preparePossibleHeader() {
	//    	
	//    	
	//    	
	//    	
	//    	
	//    }








	/**
	 * Initializes the controller class.
	 */
	//    @Override
	//    public void initialize(URL url, ResourceBundle rb) {


	//    	// add listener to comboboxes
	//    	colCBox1.setEditable(true);
	//    	colCBox1.valueProperty().addListener(new ChangeListener<String>() {
	//    		@Override
	//    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
	//    			if (newValue != null) {
	//    				filterSettings.setCustomCol1(newValue);
	//    			}
	//    		}
	//		});
	//    	
	//    	
	//    	
	//    	colCBox2.setEditable(true);
	//    	colCBox2.valueProperty().addListener(new ChangeListener<String>() {
	//    		@Override
	//    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
	//    			if (newValue != null) {
	//    				filterSettings.setCustomCol2(newValue);
	//    			}
	//    		}
	//		});
	//    	
	//    	
	//    	
	//    	
	//    	colCBox3.setEditable(true);
	//    	colCBox3.valueProperty().addListener(new ChangeListener<String>() {
	//    		@Override
	//    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
	//    			if (newValue != null) {
	//    				filterSettings.setCustomCol3(newValue);
	//    			}
	//    		}
	//		});
	//    	
	//    	
	//    	
	//    	colCBox4.setEditable(true);
	//    	colCBox4.valueProperty().addListener(new ChangeListener<String>() {
	//    		@Override
	//    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
	//    			filterSettings.setCustomCol4(newValue);
	//    		}
	//		});
	//    	
	//    	
	//    	
	//    	
	//    	
	//    	
	//    	
	//    	// add listener to choice boxes
	//    	filterTypeChoiceBox1.valueProperty().addListener(new ChangeListener<String>() {
	//    		@Override
	//    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
	//    			if (newValue != null) {
	//    				filterSettings.setFilterType1(newValue);
	//    			}
	//    		}
	//		});
	//    	
	//    	
	//    	
	//    	filterTypeChoiceBox2.valueProperty().addListener(new ChangeListener<String>() {
	//    		@Override
	//    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
	//    			if (newValue != null) {
	//    				filterSettings.setFilterType2(newValue);
	//    			}
	//    		}
	//		});
	//    	
	//    	
	//    	filterTypeChoiceBox3.valueProperty().addListener(new ChangeListener<String>() {
	//    		@Override
	//    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
	//    			if (newValue != null) {
	//    				filterSettings.setFilterType3(newValue);
	//    			}
	//    		}
	//		});
	//    	
	//    	
	//    	filterTypeChoiceBox4.valueProperty().addListener(new ChangeListener<String>() {
	//    		@Override
	//    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
	//    			if (newValue != null) {
	//    				filterSettings.setFilterType4(newValue);
	//    			}
	//    		}
	//		});
	//    	
	//    	
	//    	
	//    	
	//    	
	//    	// add listener to textFields
	//    	valueField1.focusedProperty().addListener(new ChangeListener<Boolean>() {
	//    		@Override
	//    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
	//    			if (oldValue == true) {
	//    				filterSettings.setFilterValue1(valueField1.getText());
	//    			}
	//    		}
	//		});
	//    	
	//    	
	//    	valueField2.focusedProperty().addListener(new ChangeListener<Boolean>() {
	//    		@Override
	//    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
	//    			if (oldValue == true) {
	//    				filterSettings.setFilterValue2(valueField2.getText());
	//    			}
	//    		}
	//		});
	//    	
	//    	
	//    	valueField3.focusedProperty().addListener(new ChangeListener<Boolean>() {
	//    		@Override
	//    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
	//    			if (oldValue == true) {
	//    				filterSettings.setFilterValue3(valueField3.getText());
	//    			}
	//    		}
	//		});
	//    	
	//    	
	//    	valueField4.focusedProperty().addListener(new ChangeListener<Boolean>() {
	//    		@Override
	//    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
	//    			if (oldValue == true) {
	//    				filterSettings.setFilterValue4(valueField4.getText());
	//    			}
	//    		}
	//		});
	//    	





	//    }    

}