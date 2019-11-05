/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.filterView;

import java.net.URL;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;

import de.hoppmann.gui.modelsAndData.FilterSettings;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class BasicFilterTabViewController implements Initializable {

	@FXML private CheckBox domCheckBox;
	@FXML private CheckBox recCheckBox;
	@FXML private CheckBox compHetCheckBox;
	
	@FXML private CheckBox highCheckBox;
	@FXML private CheckBox medCheckBox;
	
	@FXML private CheckBox trioCheckBox;
	@FXML private CheckBox deNovoCheckBox;
	@FXML private CheckBox paternalInheritancePatternCheckBox;
	@FXML private CheckBox maternalInheritancePatternCheckBox;
	
	@FXML private ComboBox<String> indexCBox;
	@FXML private ComboBox<String> paternalCBox;
	@FXML private ComboBox<String> maternalCBox;
	
	@FXML private ComboBox<String> diseaseCBox;
	@FXML private ComboBox<String> panelCBox;
	
	@FXML private TextField mafField;
	@FXML private TextField geneTextField;
	 
	
	private FilterSettings settings = FilterSettings.getInstance();
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	protected void init() {
		
		
		
		
		
	}
	
	
	
	
	
	
	
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {

    	///////////////////////////////////////////////////////////////
    	//////// prepare event listener for all control panels ////////
    	
    	// Dominant filter
    	domCheckBox.setSelected(settings.isDominant());
    	domCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			settings.setDominant(newValue);
    		}
		});
    	
    	
    	
    	
    	// Recessive filter
    	recCheckBox.setSelected(settings.isRecessive());
    	recCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			settings.setRecessive(newValue);
    		}
		});
    	
    	
    	
    	
    	// CompHet filter
    	compHetCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			settings.setCompHet(newValue);
    		}
		});
    	
    	
    	
    	
    	// Trio 
    	trioCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			settings.setTrio(newValue);
    		}
		});
    
    	
    	
    	
    	// deNovo
    	deNovoCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			settings.setDeNovo(newValue);
    		}
		});
    	
    	
    	
    	
    	// paternal inheritance
    	paternalInheritancePatternCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			settings.setPaternalInheritance(newValue);
    		}
		});
    	
    	
    	
    
    	// maternal inheritance pattern
    	maternalInheritancePatternCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			settings.setMaternalInheritance(newValue);
    		}
		});
    	
    	
    	
    	
    	// index patient ID column
    	indexCBox.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			settings.setIndexIdCol(newValue);
    		}
		});

    	
    	
    	
    	// paternal ID column
    	paternalCBox.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			settings.setPaternalIdCol(newValue);
    		}
		});
    	
    	
    	
    	
    	// maternal ID column
    	maternalCBox.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			settings.setMaternalIdCol(newValue);
    		}
		});
    	
    	
    	
    	
    	// disease name 
    	diseaseCBox.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			settings.setDisease(newValue);
    		}
		});
    	
    	
    	
    	// panel name
    	panelCBox.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			settings.setPanel(newValue);
    		}
		});
    	
    	
    
    
    	// MAF
    	mafField.textProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			settings.setMafThreshold(newValue);
    		}
		});
    	
    	
    	
    	// lookup genes
    	geneTextField.textProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			List<String> allGenes = new LinkedList<String>();
    			allGenes.addAll(Arrays.asList(newValue.split(";|\\s+|,")));
    		}
		});
    
    
    }    
    
}
