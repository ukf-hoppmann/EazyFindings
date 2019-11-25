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
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class CustomFilterTabViewController implements Initializable {

    @FXML private ComboBox<String> colCBox1;
    @FXML private ComboBox<String> colCBox2;
    @FXML private ComboBox<String> colCBox3;
    @FXML private ComboBox<String> colCBox4;
    
    
    @FXML private ChoiceBox<String> filterTypeChoiceBox1;
    @FXML private ChoiceBox<String> filterTypeChoiceBox2;
    @FXML private ChoiceBox<String> filterTypeChoiceBox3;
    @FXML private ChoiceBox<String> filterTypeChoiceBox4;
    
    
    @FXML private TextField valueField1;
    @FXML private TextField valueField2;
    @FXML private TextField valueField3;
    @FXML private TextField valueField4;
    
    
    FilterSettings settings = FilterSettings.getInstance();
    
    
    
    
    
    
    private void prepareBox(ComboBox<String> cBox, List<String> list, String selection) {
    	
    	cBox.getItems().addAll(list);
    	cBox.setEditable(true);
    	TextFields.bindAutoCompletion(cBox.getEditor(), list);
    	
    	if (list.contains(selection)) {
    		cBox.getSelectionModel().select(selection);
    	}
    	
    }
    
    
    
    
    
    private void prepareValueField (TextField textField, String selection) {
    	if (selection != null) {
    		textField.setText(selection);
    	}
    }

    
    
    
    private void prepareFilterType (ChoiceBox<String> choiceBox, String selection) {

    	if (selection != null) {
    		if (settings.getFilterTypeChoiceList().contains(selection)) {
    			choiceBox.getSelectionModel().select(selection);
    		}
    	}
    	
    	
    }
    
    
    
    
    
    protected void fillBoxes() {
    	
    	
    	
    	ObservableList<String> choiceList = settings.getFilterTypeChoiceList();
    	filterTypeChoiceBox1.setItems(choiceList);
        filterTypeChoiceBox2.setItems(choiceList);
        filterTypeChoiceBox3.setItems(choiceList);
        filterTypeChoiceBox4.setItems(choiceList);
        
        InputRepository input = InputRepository.getInstance();

        if (input.getHeader() == null) {
        	return;
        }
        
        prepareBox(colCBox1, input.getHeader(), settings.getCustomCol1());
        prepareBox(colCBox2, input.getHeader(), settings.getCustomCol2());
        prepareBox(colCBox3, input.getHeader(), settings.getCustomCol3());
        prepareBox(colCBox3, input.getHeader(), settings.getCustomCol4());
        
        
        prepareFilterType(filterTypeChoiceBox1, settings.getFilterType1());
        prepareFilterType(filterTypeChoiceBox2, settings.getFilterType2());
        prepareFilterType(filterTypeChoiceBox3, settings.getFilterType3());
        prepareFilterType(filterTypeChoiceBox4, settings.getFilterType4());
        
        
        prepareValueField(valueField1, settings.getFilterValue1());
        prepareValueField(valueField2, settings.getFilterValue2());
        prepareValueField(valueField3, settings.getFilterValue3());
        prepareValueField(valueField4, settings.getFilterValue4());

        
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    	

    	
    	// add listener to comboboxes
    	colCBox1.setEditable(true);
    	colCBox1.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			if (newValue != null) {
    				settings.setCustomCol1(newValue);
    			}
    		}
		});
    	
    	
    	
    	colCBox2.setEditable(true);
    	colCBox2.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			if (newValue != null) {
    				settings.setCustomCol2(newValue);
    			}
    		}
		});
    	
    	
    	
    	
    	colCBox3.setEditable(true);
    	colCBox3.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			if (newValue != null) {
    				settings.setCustomCol3(newValue);
    			}
    		}
		});
    	
    	
    	
    	colCBox4.setEditable(true);
    	colCBox4.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			settings.setCustomCol4(newValue);
    		}
		});
    	
    	
    	
    	
    	
    	
    	
    	// add listener to choice boxes
    	filterTypeChoiceBox1.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			if (newValue != null) {
    				settings.setFilterType1(newValue);
    			}
    		}
		});
    	
    	
    	
    	filterTypeChoiceBox2.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			if (newValue != null) {
    				settings.setFilterType2(newValue);
    			}
    		}
		});
    	
    	
    	filterTypeChoiceBox3.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			if (newValue != null) {
    				settings.setFilterType3(newValue);
    			}
    		}
		});
    	
    	
    	filterTypeChoiceBox4.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			if (newValue != null) {
    				settings.setFilterType4(newValue);
    			}
    		}
		});
    	
    	
    	
    	
    	
    	// add listener to textFields
    	valueField1.focusedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			if (oldValue == true) {
    				settings.setFilterValue1(valueField1.getText());
    			}
    		}
		});
    	
    	
    	valueField2.focusedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			if (oldValue == true) {
    				settings.setFilterValue2(valueField2.getText());
    			}
    		}
		});
    	
    	
    	valueField3.focusedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			if (oldValue == true) {
    				settings.setFilterValue3(valueField3.getText());
    			}
    		}
		});
    	
    	
    	valueField4.focusedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			if (oldValue == true) {
    				settings.setFilterValue4(valueField4.getText());
    			}
    		}
		});
    	
    	
    	
    }    
    
}
