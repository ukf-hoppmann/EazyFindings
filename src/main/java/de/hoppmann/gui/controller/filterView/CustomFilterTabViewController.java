/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.filterView;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.Set;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.gui.modelsAndData.FilterSettings;
import de.hoppmann.gui.modelsAndData.InputRepository;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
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
    
    
    private FilterSettings filterSettings = FilterSettings.getInstance();
    private ObservableList<String> possibleHeader = FXCollections.observableArrayList();
    
    
    
    
    
    
    private void prepareBox(ComboBox<String> cBox, String selection) {
    	
    	cBox.getItems().addAll(possibleHeader);
    	cBox.setEditable(true);
    	TextFields.bindAutoCompletion(cBox.getEditor(), possibleHeader);
    	
    	if (possibleHeader.contains(selection)) {
    		cBox.getSelectionModel().select(selection);
    	} else {
    		cBox.getSelectionModel().clearSelection();
    	}
    	
    }
    
    
    
    
    
    private void prepareValueField (TextField textField, String selection) {
    	if (selection != null) {
    		textField.setText(selection);
    	} else {
    		textField.setText(null);
    	}
    }

    
    
    
    private void prepareFilterType (ChoiceBox<String> choiceBox, String selection) {

    	if (selection != null) {
    		if (filterSettings.getFilterTypeChoiceList().contains(selection)) {
    			choiceBox.getSelectionModel().select(selection);
    		}
    	} else {
    		choiceBox.getSelectionModel().clearSelection();
    	}
    	
    	
    }
    
    
    
    
    
    protected void fillBoxes() {
    	
    	ObservableList<String> choiceList = filterSettings.getFilterTypeChoiceList();
    	preparePossibleHeader();
    	
    	filterTypeChoiceBox1.setItems(choiceList);
        filterTypeChoiceBox2.setItems(choiceList);
        filterTypeChoiceBox3.setItems(choiceList);
        filterTypeChoiceBox4.setItems(choiceList);
        
        prepareBox(colCBox1, filterSettings.getCustomCol1());
        prepareBox(colCBox2, filterSettings.getCustomCol2());
        prepareBox(colCBox3, filterSettings.getCustomCol3());
        prepareBox(colCBox3, filterSettings.getCustomCol4());
        
        
        prepareFilterType(filterTypeChoiceBox1, filterSettings.getFilterType1());
        prepareFilterType(filterTypeChoiceBox2, filterSettings.getFilterType2());
        prepareFilterType(filterTypeChoiceBox3, filterSettings.getFilterType3());
        prepareFilterType(filterTypeChoiceBox4, filterSettings.getFilterType4());
        
        
        prepareValueField(valueField1, filterSettings.getFilterValue1());
        prepareValueField(valueField2, filterSettings.getFilterValue2());
        prepareValueField(valueField3, filterSettings.getFilterValue3());
        prepareValueField(valueField4, filterSettings.getFilterValue4());
        
    }
    
    
    
    
    
    
    protected void clearAllFields () {
    	filterSettings.setCustomCol1(null);
    	filterSettings.setCustomCol2(null);
    	filterSettings.setCustomCol3(null);
    	filterSettings.setCustomCol4(null);
    	
    	filterSettings.setFilterType1(null);
    	filterSettings.setFilterType2(null);
    	filterSettings.setFilterType3(null);
    	filterSettings.setFilterType4(null);
    	
    	filterSettings.setFilterValue1(null);
    	filterSettings.setFilterValue2(null);
    	filterSettings.setFilterValue3(null);
    	filterSettings.setFilterValue4(null);
    	
    	
    	fillBoxes();
    }
    
    
    
    
    public void preparePossibleHeader() {
    	possibleHeader.clear();
    	possibleHeader.add("gene");
    	possibleHeader.add("omim");
    	possibleHeader.add("acmg");
    	possibleHeader.add("gNomen");
    	possibleHeader.add("cNomen");
    	possibleHeader.add("pNomen");
    	possibleHeader.add("rsId");
    	possibleHeader.add("clinVarClinSignifs");
    	possibleHeader.add("clinVarPhenotypes");
    	possibleHeader.add("percentDamagingPredictions");
    	possibleHeader.add("totalPredictions");
    	possibleHeader.add("damagingPredictions");
    	possibleHeader.add("siftScore");
    	possibleHeader.add("siftPred");
    	possibleHeader.add("polyPhenScore");
    	possibleHeader.add("polyphenPred");
    	possibleHeader.add("fathmmScore");
    	possibleHeader.add("fathmmPred	");
    	possibleHeader.add("metalrScore");
    	possibleHeader.add("metalrPred");
    	possibleHeader.add("metasvmScore");
    	possibleHeader.add("metasvmPred");
    	possibleHeader.add("revelScore");
    	possibleHeader.add("revelPred");
    	possibleHeader.add("caddScore");
    	possibleHeader.add("caddPred");
    	possibleHeader.add("ssPred15");
    	possibleHeader.add("ssPred45");
    	possibleHeader.add("allSSPred");
    	possibleHeader.add("ssPred15Dec");
    	possibleHeader.add("ssPred45Dec");
    	possibleHeader.add("gnomadAll");
    	possibleHeader.add("gnomadNfe");
    	possibleHeader.add("gnomadAfr");
    	possibleHeader.add("gnomadEas");
    	possibleHeader.add("gnomadSas");
    	possibleHeader.add("start");
    	possibleHeader.add("end");
    	possibleHeader.add("chr");
    	possibleHeader.add("impactSeverity");
    	possibleHeader.add("impact");
    	possibleHeader.add("varType");
    	possibleHeader.add("codingEffect");
    	possibleHeader.add("exon");
    	possibleHeader.add("intron");
    	possibleHeader.add("transLen");
    	possibleHeader.add("localSpliceEffect");
    	possibleHeader.add("rmsk");
    	possibleHeader.add("isConserved");
    	possibleHeader.add("pubmed");
    	possibleHeader.add("ar");
    	possibleHeader.add("ad");
    	possibleHeader.add("xlr");
    	possibleHeader.add("xld");
    	
    	
    	InputRepository input = InputRepository.getInstance();
    	if (input.getRowData() != null && input.getRowData().size() > 0) {
	    	Set<String> patIds = input.getPatIds();
	    	for (String curPat : patIds) {
	    		possibleHeader.add("gtType " + curPat);
	    		possibleHeader.add("gtDepth " + curPat);
	    	}
    	}
    	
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
    				filterSettings.setCustomCol1(newValue);
    			}
    		}
		});
    	
    	
    	
    	colCBox2.setEditable(true);
    	colCBox2.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			if (newValue != null) {
    				filterSettings.setCustomCol2(newValue);
    			}
    		}
		});
    	
    	
    	
    	
    	colCBox3.setEditable(true);
    	colCBox3.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			if (newValue != null) {
    				filterSettings.setCustomCol3(newValue);
    			}
    		}
		});
    	
    	
    	
    	colCBox4.setEditable(true);
    	colCBox4.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			filterSettings.setCustomCol4(newValue);
    		}
		});
    	
    	
    	
    	
    	
    	
    	
    	// add listener to choice boxes
    	filterTypeChoiceBox1.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			if (newValue != null) {
    				filterSettings.setFilterType1(newValue);
    			}
    		}
		});
    	
    	
    	
    	filterTypeChoiceBox2.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			if (newValue != null) {
    				filterSettings.setFilterType2(newValue);
    			}
    		}
		});
    	
    	
    	filterTypeChoiceBox3.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			if (newValue != null) {
    				filterSettings.setFilterType3(newValue);
    			}
    		}
		});
    	
    	
    	filterTypeChoiceBox4.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			if (newValue != null) {
    				filterSettings.setFilterType4(newValue);
    			}
    		}
		});
    	
    	
    	
    	
    	
    	// add listener to textFields
    	valueField1.focusedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			if (oldValue == true) {
    				filterSettings.setFilterValue1(valueField1.getText());
    			}
    		}
		});
    	
    	
    	valueField2.focusedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			if (oldValue == true) {
    				filterSettings.setFilterValue2(valueField2.getText());
    			}
    		}
		});
    	
    	
    	valueField3.focusedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			if (oldValue == true) {
    				filterSettings.setFilterValue3(valueField3.getText());
    			}
    		}
		});
    	
    	
    	valueField4.focusedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			if (oldValue == true) {
    				filterSettings.setFilterValue4(valueField4.getText());
    			}
    		}
		});
    	
    	
    	
    	
    	
    	
    }    
    
}