/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.filterView;

import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ResourceBundle;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.panels.Disease;
import de.hoppmann.databases.dataDB.panels.PanelDB;
import de.hoppmann.generalOprations.CheckValues;
import de.hoppmann.generalOprations.PrepareFieldChecks;
import de.hoppmann.gui.modelsAndData.FilterSettings;
import de.hoppmann.gui.modelsAndData.InputRepository;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Tooltip;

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
	@FXML private CheckBox homRecDeNovoBox;
	@FXML private CheckBox paternalInheritancePatternCheckBox;
	@FXML private CheckBox maternalInheritancePatternCheckBox;



	@FXML private ComboBox<String> indexCBox = new ComboBox<String>();
	@FXML private ComboBox<String> paternalCBox = new ComboBox<String>();
	@FXML private ComboBox<String> maternalCBox = new ComboBox<String>();

	@FXML private ComboBox<String> diseaseCBox;
	@FXML private ComboBox<String> panelCBox;
	@FXML private CheckBox filterPanelCheckBox;
	@FXML private CheckBox applyMoiCheckBox;
	@FXML private CheckBox stringentMoiCheckBox;

	@FXML private TextField publicMafField;
	@FXML private TextField geneTextField;
	@FXML private TextField ownMafField;
	@FXML private TextField readDetphField;
	@FXML private CheckBox excludeMissingDepthBox;

	@FXML private CheckBox removeArtifactsCheckBox;

	@FXML private CheckBox hemiDenovoBox;

	private FilterSettings settings = FilterSettings.getInstance();
	private PanelDB panelDB = DbConnectionHolder.getInstance().getPanelDB();










	protected void clearAllFields() {

		settings.setDominant(false);
		settings.setRecessive(false);
		settings.setCompHet(false);

		settings.setHighImpact(true);
		settings.setMedImpact(true);
		settings.setLowImpact(true);

		settings.setDeNovo(false);
		settings.setHomRecDeNovo(false);
		settings.setTrio(false);

		settings.setPaternalInheritance(false);
		settings.setMaternalInheritance(false);

		settings.setIndexIdCol(null);
		settings.setPaternalIdCol(null);
		settings.setMaternalIdCol(null);

		settings.setRemoveArtifacts(false);

		settings.setDiseaseName(null);
		settings.setPanelName(null);
		settings.setFilterPanel(false);
		settings.setApplyMoi(false);
		settings.setStringentMoi(false);

		settings.setPublicMafThreshold(null);
		settings.setOwnMafThreshold(null);
		settings.setReadDepth(null);
		settings.setExcludeMissingDepth(false);

		settings.setLookUpGenes(null);
		settings.setHemiDenovo(false);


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
		homRecDeNovoBox.setSelected(settings.isHomRecDeNovo());

		paternalInheritancePatternCheckBox.setSelected(settings.isPaternalInheritance());
		maternalInheritancePatternCheckBox.setSelected(settings.isMaternalInheritance());

		indexCBox.getSelectionModel().select(settings.getIndexIdCol());
		paternalCBox.getSelectionModel().select(settings.getPaternalIdCol());
		maternalCBox.getSelectionModel().select(settings.getMaternalIdCol());

		removeArtifactsCheckBox.setSelected(settings.isRemoveArtifacts());

		diseaseCBox.getSelectionModel().select(settings.getDiseaseName());
		panelCBox.getSelectionModel().select(settings.getPanelName());
		filterPanelCheckBox.setSelected(settings.isFilterPanel());
		applyMoiCheckBox.setSelected(settings.isApplyMoi());
		stringentMoiCheckBox.setSelected(settings.isStringentMoi());

		publicMafField.setText(settings.getPublicMafThresholdAsString());
		ownMafField.setText(settings.getOwnMafThresholdAsString());
		readDetphField.setText(CheckValues.doubleToString(settings.getReadDepth()));
		excludeMissingDepthBox.setSelected(CheckValues.checkNull(settings.isExcludeMissingDepth()));

		geneTextField.setText(settings.getLookUpGenesAsString());
		
		hemiDenovoBox.setSelected(settings.isHemiDenovo());

	}






	protected void loadPanelCBox (Disease disease) {

		List<String> panelNameList = panelDB.getPanelNameList(disease);
		panelNameList.add("ALL");

		Collections.sort(panelNameList);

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

		List<String> diseaseNameList = panelDB.getDiseaseNameList();

		Collections.sort(diseaseNameList);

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


		// check for potential index patient
		List<String> colNames = new ArrayList<String>(inputRepo.getPatIds());
		Collections.sort(colNames);

		// fill index combobox
		indexCBox.getItems().clear();
		indexCBox.getItems().addAll(colNames);
		indexCBox.setEditable(true);


		if (settings.getIndexIdCol() != null && inputRepo.getPatIds().contains(settings.getIndexIdCol())) {
			indexCBox.getSelectionModel().select(settings.getIndexIdCol());
		} else {
			indexCBox.getSelectionModel().selectFirst();
		}
		TextFields.bindAutoCompletion(indexCBox.getEditor(), colNames);




		// fill maternal combobox
		maternalCBox.getItems().clear();
		maternalCBox.getItems().addAll(colNames);
		maternalCBox.setEditable(true);
		TextFields.bindAutoCompletion(maternalCBox.getEditor(), colNames);




		// fill paternal combobox

		paternalCBox.getItems().clear();
		paternalCBox.getItems().addAll(colNames);
		paternalCBox.setEditable(true);
		TextFields.bindAutoCompletion(paternalCBox.getEditor(), colNames);

	}




	/**
	 * Initializes the controller class.
	 */
	@Override
	public void initialize(URL url, ResourceBundle rb) {
		
		
		hemiDenovoBox.setVisible(false);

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
		domCheckBox.setTooltip(new Tooltip(BasicFilterToolTipText.DOM_CHECKBOX_TIP));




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
		recCheckBox.setTooltip(new Tooltip(BasicFilterToolTipText.HOM_REC_CHECKBOX_TIP));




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
		compHetCheckBox.setTooltip(new Tooltip(BasicFilterToolTipText.COMP_REC_CHECKBOX_TIP));



		// Trio 
		trioCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				settings.setTrio(newValue);
			}
		});
		trioCheckBox.setTooltip(new Tooltip(BasicFilterToolTipText.TRIO_CHECKBOX_TIP));




		// deNovo
		deNovoCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				settings.setDeNovo(newValue);
				if (newValue == false)
					homRecDeNovoBox.setSelected(false);
			}
		});
		deNovoCheckBox.setTooltip(new Tooltip(BasicFilterToolTipText.DE_NOVO_CHECKBOX_TIP));

		homRecDeNovoBox.selectedProperty().addListener((observable, oldValue, newValue) -> {
			if (!deNovoCheckBox.isSelected())
				deNovoCheckBox.setSelected(true);
			settings.setHomRecDeNovo(newValue);
		});


		// paternal inheritance
		paternalInheritancePatternCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				settings.setPaternalInheritance(newValue);
			}
		});
		paternalInheritancePatternCheckBox.setTooltip(new Tooltip(BasicFilterToolTipText.PAT_INHERITANCE_CHECKBOX_TIP));



		// maternal inheritance pattern
		maternalInheritancePatternCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				settings.setMaternalInheritance(newValue);
			}
		});
		maternalInheritancePatternCheckBox.setTooltip(new Tooltip(BasicFilterToolTipText.MAT_INHERITANCE_CHECKBOX_TIP));



		// High impact
		highCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				settings.setHighImpact(newValue);
			}
		});
		highCheckBox.setTooltip(new Tooltip(BasicFilterToolTipText.IMPACT_HIGH_CHECKBOX_TIP));


		// Med impact
		medCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				settings.setMedImpact(newValue);
			}
		});
		medCheckBox.setTooltip(new Tooltip(BasicFilterToolTipText.IMPACT_MED_CHECKBOX_TIP));



		// Low impact
		lowCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				settings.setLowImpact(newValue);
			}
		});
		lowCheckBox.setTooltip(new Tooltip(BasicFilterToolTipText.IMPACT_LOW_CHECKBOX_TIP));



		// index patient ID column
		indexCBox.valueProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				if (newValue != null) {
					settings.setIndexIdCol(newValue);
				}
			}
		});
		indexCBox.setTooltip(new Tooltip(BasicFilterToolTipText.INDEX_CHOICEBOX_TIP));




		// paternal ID column
		paternalCBox.valueProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				if (newValue != null && newValue.replaceAll("\\s+","") != "") {
					settings.setPaternalIdCol(newValue);
				} 
			}
		});
		paternalCBox.setTooltip(new Tooltip(BasicFilterToolTipText.FATHER_CHOICEBOX_TIP));




		// maternal ID column
		maternalCBox.valueProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				if (newValue != null && newValue.replaceAll("\\s+","") != "") {
					settings.setMaternalIdCol(newValue);
				} 
			}
		});
		maternalCBox.setTooltip(new Tooltip(BasicFilterToolTipText.MOTHER_CHOICEBOX_TIP));



		// remove artifacts CheckBox
		removeArtifactsCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				settings.setRemoveArtifacts(newValue);
			}
		});
		removeArtifactsCheckBox.setTooltip(new Tooltip(BasicFilterToolTipText.REMOVE_ARTIFACTS_CHECKBOX_TIP));



		// disease name 
		diseaseCBox.valueProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				settings.setDiseaseName(newValue);
				if (newValue != null) {
					loadPanelCBox(panelDB.getDiseaseByName(newValue));
				}
			}
		});
		diseaseCBox.setTooltip(new Tooltip(BasicFilterToolTipText.DISEASE_CHOICEBOX_TIP));



		// panel name
		panelCBox.valueProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				settings.setPanelName(newValue);
			}
		});
		panelCBox.setTooltip(new Tooltip(BasicFilterToolTipText.PANEL_CHOICEBOX_TIP));



		// filter panel
		filterPanelCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				settings.setFilterPanel(newValue);
			}
		});
		filterPanelCheckBox.setTooltip(new Tooltip(BasicFilterToolTipText.PANEL_CHOICEBOX_TIP));


		// apply MOi on panel
		applyMoiCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				settings.setApplyMoi(newValue);
				if (!newValue )
					stringentMoiCheckBox.setSelected(false);
			}
		});
		applyMoiCheckBox.setTooltip(new Tooltip(BasicFilterToolTipText.APPLY_MOI_CHECKBOX_TIP));



		// apply stringent MOI checkBox
		stringentMoiCheckBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				settings.setStringentMoi(newValue);
				if (newValue)
					applyMoiCheckBox.setSelected(true);
			}
		});
		stringentMoiCheckBox.setTooltip(new Tooltip(BasicFilterToolTipText.APPLY_MOI_STRINGENT_CHECKBOX_TIP));


		// Public MAF
		publicMafField.focusedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				if (oldValue) {
					settings.setPublicMafThresholdAsString(publicMafField.getText());
				}
			}
		});
		publicMafField.setTextFormatter(PrepareFieldChecks.createDoubleFormatter());
		publicMafField.setTooltip(new Tooltip(BasicFilterToolTipText.PUBLIC_MAF_FIELD_TIP));



		// Own MAF
		ownMafField.focusedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				if (oldValue) {
					settings.setOwnMafThresholdAsString(ownMafField.getText());
				}
			}
		});
		ownMafField.setTextFormatter(PrepareFieldChecks.createDoubleFormatter());
		ownMafField.setTooltip(new Tooltip(BasicFilterToolTipText.OWN_MAF_FIELD_TIP));
		



		// lookup genes
		geneTextField.focusedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				if (oldValue) {
					settings.setLookUpGenes(Arrays.asList(geneTextField.getText().split(";|\\s+|,|:|\n|\t")));
				}
			}
		});
		geneTextField.setTooltip(new Tooltip(BasicFilterToolTipText.LUP_GENE_FIELD_TIP));


		// read detph
		readDetphField.focusedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				if (oldValue)
					settings.setReadDepth(CheckValues.stringToDouble(readDetphField.getText()));
			}
		});
		readDetphField.setTextFormatter(PrepareFieldChecks.createDoubleFormatter());
		readDetphField.setTooltip(new Tooltip(BasicFilterToolTipText.READ_DEPTH_FIELD_TIP));
		
		excludeMissingDepthBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				settings.setExcludeMissingDepth(newValue);
			}
		});


	}    

}
