/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.filterView;

import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;

import de.hoppmann.databases.configDB.config.ConfigDB;
import de.hoppmann.gui.modelsAndData.FilterSettings;
import de.hoppmann.gui.modelsAndData.InputRepository;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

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
	
	@FXML private ComboBox<String> indexCBox = new ComboBox<String>();
	@FXML private ComboBox<String> paternalCBox = new ComboBox<String>();
	@FXML private ComboBox<String> maternalCBox;
	
	@FXML private ComboBox<String> diseaseCBox;
	@FXML private ComboBox<String> panelCBox;
	
	@FXML private TextField mafField;
	@FXML private TextField geneTextField;
	 
	
	private FilterSettings settings = FilterSettings.getInstance();
	
	
	
	
	
	
	




	protected void clearAllFields() {
		
		settings.setDominant(false);
		settings.setRecessive(false);
		settings.setCompHet(false);
		
		settings.setHighImpact(false);
		settings.setMedImpact(false);
		
		settings.setDeNovo(false);
		settings.setTrio(false);
		
		settings.setPaternalInheritance(false);
		settings.setMaternalInheritance(false);

		settings.setIndexIdCol(null);
		settings.setPaternalIdCol(null);
		settings.setMaternalIdCol(null);
		
		settings.setDisease(null);
		settings.setPanel(null);
		
		settings.setMafThreshold(null);
		
		settings.setLookUpGenes(null);
		
		
		loadStoredSettings();
		
		
	}
	
	
	
	
	
	
	protected void loadStoredSettings() {
		
		domCheckBox.setSelected(settings.isDominant());
		recCheckBox.setSelected(settings.isRecessive());
		compHetCheckBox.setSelected(settings.isCompHet());
		
		highCheckBox.setSelected(settings.isHighImpact());
		medCheckBox.setSelected(settings.isMedImpact());
		
		trioCheckBox.setSelected(settings.isTrio());
		deNovoCheckBox.setSelected(settings.isDeNovo());
		
		paternalInheritancePatternCheckBox.setSelected(settings.isPaternalInheritance());
		maternalInheritancePatternCheckBox.setSelected(settings.isMaternalInheritance());
		
		indexCBox.getSelectionModel().select(settings.getIndexIdCol());
		paternalCBox.getSelectionModel().select(settings.getPaternalIdCol());
		maternalCBox.getSelectionModel().select(settings.getMaternalIdCol());
		
		diseaseCBox.getSelectionModel().select(settings.getDisease());
		panelCBox.getSelectionModel().select(settings.getPanel());
		
		mafField.setText(settings.getMafThresholdAsString());
		
		geneTextField.setText(settings.getLookUpGenesAsString());
		
	}
	
	
	
	
	
	
	
	
	
	
	protected void loadZygocityBoxes (InputRepository inputRepo) {


		String zygocityPrefix = ConfigDB.getInstance().getUser().getZygocityPrefix();

		// check for potential index patient
		List<String> colNames = new ArrayList<String>();
		if (zygocityPrefix != null && inputRepo != null) {

			// get List of zygocity matches
			for (String key : inputRepo.getHeaderMap().keySet()) {
				if (key.contains(zygocityPrefix)) {
					colNames.add(key);
				}
			}
		}
		
		
		
		// fill index combobox
		indexCBox.getItems().clear();
		indexCBox.getItems().addAll(colNames);
		indexCBox.setEditable(true);

		if (settings.getIndexIdCol() != null && inputRepo.getHeaderMap().containsKey(settings.getIndexIdCol())) {
			indexCBox.getSelectionModel().select(settings.getIndexIdCol());
		} else {
			indexCBox.getSelectionModel().selectFirst();
		}
		
		
		
		
		
		// fill maternal combobox
		maternalCBox.getItems().clear();
		maternalCBox.getItems().addAll(colNames);
		maternalCBox.setEditable(true);
		
		if (settings.getMaternalIdCol() != null && inputRepo.getHeaderMap().containsKey(settings.getMaternalIdCol())) {
			maternalCBox.getSelectionModel().select(settings.getMaternalIdCol());
		} else {
			maternalCBox.getSelectionModel().selectFirst();
		}
		
		
		
		
		// fill paternal combobox
		
		paternalCBox.getItems().clear();
		paternalCBox.getItems().addAll(colNames);
		paternalCBox.setEditable(true);
		
		if (settings.getPaternalIdCol() != null &&  inputRepo.getHeaderMap().containsKey(settings.getPaternalIdCol())) {
			paternalCBox.getSelectionModel().select(settings.getPaternalIdCol());
		} else {
			paternalCBox.getSelectionModel().selectFirst();
		}
		
		



	}

	
	
	
	public void what() {
		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Wofür war das noch mal?");
		alert.setHeaderText(null);
		alert.setContentText("Wat soll das?");
		alert.showAndWait();
	}
	
	
	
	
	
	
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {

    	///////////////////////////////////////////////////////////////
    	//////// prepare event listener for all control panels ////////
    	
    	// Dominant filter
    	domCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			if (newValue == true) {
    				recCheckBox.setSelected(false);
    				compHetCheckBox.setSelected(false);
    			}
    			settings.setDominant(newValue);
    		}
		});
    	
    	
    	
    	
    	// Recessive filter
    	recCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			if (newValue == true) {
    				domCheckBox.setSelected(false);
    				compHetCheckBox.setSelected(false);
    			}
    			settings.setRecessive(newValue);
    		}
		});
    	
    	
    	
    	
    	// CompHet filter
    	compHetCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			if (newValue == true) {
    				domCheckBox.setSelected(false);
    				recCheckBox.setSelected(false);
    			}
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
    			what();
    			settings.setPaternalInheritance(newValue);
    		}
		});
    	
    	
    	
    
    	// maternal inheritance pattern
    	maternalInheritancePatternCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			what();
    			settings.setMaternalInheritance(newValue);
    		}
		});
    	
    	
    	
    	// High impact
    	highCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			if (newValue == true) {
    				medCheckBox.setSelected(false);
    			}
    			settings.setHighImpact(newValue);
    		}
		});
    	
    	
    	
    	// Med impact
    	medCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				if (newValue == true) {
					highCheckBox.setSelected(false);
				}
				settings.setMedImpact(newValue);
			}
		});
    	
    	
    	
    	
    	// index patient ID column
    	indexCBox.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			if (newValue != null) {
    				settings.setIndexIdCol(newValue);
    			}
    		}
		});

    	
    	
    	
    	// paternal ID column
    	paternalCBox.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			if (newValue != null) {
    				settings.setPaternalIdCol(newValue);
    			}
    		}
		});
    	
    	
    	
    	
    	// maternal ID column
    	maternalCBox.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			if (newValue != null) {
    				settings.setMaternalIdCol(newValue);
    			}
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
    	mafField.focusedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			if (oldValue) {
    				settings.setMafThresholdAsString(mafField.getText());
    			}
    		}
    	});
    	
    	
    	
    	
    	// lookup genes
    	geneTextField.focusedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			if (oldValue) {
    				settings.setLookUpGenes(Arrays.asList(geneTextField.getText().split(";|\\s+|,|:|\n|\t")));
    			}
    		}
		});
    	
    	
    
    }    
    
}
