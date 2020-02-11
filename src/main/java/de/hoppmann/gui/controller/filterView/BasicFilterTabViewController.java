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

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.databases.configDB.config.ConfigDB;
import de.hoppmann.databases.configDB.panels.Disease;
import de.hoppmann.databases.configDB.panels.PanelDB;
import de.hoppmann.gui.modelsAndData.FilterSettings;
import de.hoppmann.gui.modelsAndData.InputRepository;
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
	@FXML private CheckBox lowCheckBox;
	
	@FXML private CheckBox trioCheckBox;
	@FXML private CheckBox deNovoCheckBox;
	@FXML private CheckBox paternalInheritancePatternCheckBox;
	@FXML private CheckBox maternalInheritancePatternCheckBox;
	
	@FXML private ComboBox<String> indexCBox = new ComboBox<String>();
	@FXML private ComboBox<String> paternalCBox = new ComboBox<String>();
	@FXML private ComboBox<String> maternalCBox;
	
	@FXML private ComboBox<String> diseaseCBox;
	@FXML private ComboBox<String> panelCBox;
	@FXML private CheckBox filterPanelCheckBox;
	@FXML private CheckBox applyMoiCheckBox;
	
	@FXML private TextField mafField;
	@FXML private TextField geneTextField;
	 
	
	private FilterSettings settings = FilterSettings.getInstance();
	
	
	
	
	
	
	




	protected void clearAllFields() {
		
		settings.setDominant(false);
		settings.setRecessive(false);
		settings.setCompHet(false);
		
		settings.setHighImpact(true);
		settings.setMedImpact(true);
		settings.setLowImpact(true);
		
		settings.setDeNovo(false);
		settings.setTrio(false);
		
		settings.setPaternalInheritance(false);
		settings.setMaternalInheritance(false);

		settings.setIndexIdCol(null);
		settings.setPaternalIdCol(null);
		settings.setMaternalIdCol(null);
		
		settings.setDiseaseName(null);
		settings.setPanelName(null);
		settings.setFilterPanel(false);
		settings.setApplyMoi(false);
		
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
		lowCheckBox.setSelected(settings.isLowImpact());
		
		trioCheckBox.setSelected(settings.isTrio());
		deNovoCheckBox.setSelected(settings.isDeNovo());
		
		paternalInheritancePatternCheckBox.setSelected(settings.isPaternalInheritance());
		maternalInheritancePatternCheckBox.setSelected(settings.isMaternalInheritance());
		
		indexCBox.getSelectionModel().select(settings.getIndexIdCol());
		paternalCBox.getSelectionModel().select(settings.getPaternalIdCol());
		maternalCBox.getSelectionModel().select(settings.getMaternalIdCol());
		
		diseaseCBox.getSelectionModel().select(settings.getDiseaseName());
		panelCBox.getSelectionModel().select(settings.getPanelName());
		filterPanelCheckBox.setSelected(settings.isFilterPanel());
		applyMoiCheckBox.setSelected(settings.isApplyMoi());
		
		mafField.setText(settings.getMafThresholdAsString());
		
		geneTextField.setText(settings.getLookUpGenesAsString());
		
	}
	
	
	
	
	
	
	protected void loadPanelCBox (Disease disease) {
		
		PanelDB panelDB = new PanelDB();
		
		List<String> panelNameList = panelDB.getPanelNameList(disease);
		panelNameList.add("ALL");

		panelCBox.getItems().clear();
		panelCBox.getItems().addAll(panelNameList);
		if (settings.getPanelName() != null && panelNameList.contains(settings.getPanelName())) {
			panelCBox.getSelectionModel().select(settings.getPanelName());
		} else {
			panelCBox.getSelectionModel().select("ALL");
		}
		TextFields.bindAutoCompletion(panelCBox.getEditor(), panelNameList);
		
	}
	
	
	
	
	
	
	
	
	protected void loadDiseaseCBox () {
		
		PanelDB panelDB = new PanelDB();
		
		List<String> diseaseNameList = panelDB.getDiseaseNameList();
		
		diseaseCBox.getItems().addAll(diseaseNameList);
		if (settings.getDiseaseName() != null && diseaseNameList.contains(settings.getDiseaseName())) {
			diseaseCBox.getSelectionModel().select(settings.getDiseaseName());
		} else {
			diseaseCBox.getSelectionModel().selectFirst();
		}
		TextFields.bindAutoCompletion(diseaseCBox.getEditor(), diseaseNameList);
	}
	
	
	
	
	
	
	
	protected void loadZygocityBoxes () {

		InputRepository inputRepo = InputRepository.getInstance();
		String zygocityPrefix = ConfigDB.getInstance().getUser().getZygocityPrefix();

		
		// check for potential index patient
		List<String> colNames = new ArrayList<String>();

		if (zygocityPrefix != null && inputRepo.getHeader() != null) {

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
		
		
		
		
		
		// fill paternal combobox
		
		paternalCBox.getItems().clear();
		paternalCBox.getItems().addAll(colNames);
		paternalCBox.setEditable(true);
		
		
		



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
    	
    	
    	
    	// High impact
    	highCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			settings.setHighImpact(newValue);
    		}
		});
    	
    	
    	
    	// Med impact
    	medCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				settings.setMedImpact(newValue);
			}
		});
    	
    	
    	
    	// Low impact
    	lowCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			settings.setLowImpact(newValue);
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
    			settings.setDiseaseName(newValue);
    			if (newValue != null) {
	    			PanelDB panelDB = new PanelDB();
	    			loadPanelCBox(panelDB.getDiseaseByName(newValue));
    			}
    		}
		});
    	
    	
    	
    	// panel name
    	panelCBox.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			settings.setPanelName(newValue);
    		}
		});
    	
    	
    	
    	// filter panel
    	filterPanelCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			settings.setFilterPanel(newValue);
    		}
		});
    	
    	
    	// apply MOi on panel
    	applyMoiCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			settings.setApplyMoi(newValue);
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
