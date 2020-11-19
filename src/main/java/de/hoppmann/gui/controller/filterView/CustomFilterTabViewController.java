/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.filterView;

import java.net.URL;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;

import de.hoppmann.gui.modelsAndData.FilterSettings;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class CustomFilterTabViewController implements Initializable {

//    @FXML private ComboBox<String> colCBox1;
//    @FXML private ComboBox<String> colCBox2;
//    @FXML private ComboBox<String> colCBox3;
//    @FXML private ComboBox<String> colCBox4;
//    
//    
//    @FXML private ChoiceBox<String> filterTypeChoiceBox1;
//    @FXML private ChoiceBox<String> filterTypeChoiceBox2;
//    @FXML private ChoiceBox<String> filterTypeChoiceBox3;
//    @FXML private ChoiceBox<String> filterTypeChoiceBox4;
//    
//    
//    @FXML private TextField valueField1;
//    @FXML private TextField valueField2;
//    @FXML private TextField valueField3;
//    @FXML private TextField valueField4;
//    
	
	@FXML TableView<CustomFilterPrepareColumns> tableView;
	@FXML TableColumn<CustomFilterPrepareColumns, String> columnCol;
	@FXML TableColumn<CustomFilterPrepareColumns, String> filterTypeCol;
	@FXML TableColumn<CustomFilterPrepareColumns, String> valueCol;

	private FilterSettings filterSettings = FilterSettings.getInstance();
//    private ObservableList<String> possibleHeader = FXCollections.observableArrayList();
    private List<String> possibleHeader = new LinkedList<String>();
    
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
    
    
    
    public void init() {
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