package de.hoppmann.gui.controller.mainView.reportSnipletsView;

import java.net.URL;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.Set;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.databases.configDB.DbConnectionHolder;
import de.hoppmann.databases.configDB.reportSnipletsDB.GeneSniplet;
import de.hoppmann.databases.configDB.reportSnipletsDB.SnipletId;
import de.hoppmann.databases.configDB.reportSnipletsDB.SnipletsDB;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;

public class ReportSnipletsMainViewController implements Initializable{

	
	@FXML private ComboBox<String> geneComboBox;
	@FXML private ComboBox<String> phenotypeComboBox;
	@FXML private TextArea snipletTextArea;
	
	SnipletsDB snipletsDB = DbConnectionHolder.getSnipletsDB();
	GeneSniplet sniplet;

	
	
	@FXML
	private void saveButtonAction (ActionEvent event) {
		
		if (geneComboBox.getValue() != null && phenotypeComboBox.getValue() != null) {
			sniplet = new GeneSniplet();
			sniplet.getId().setGeneName(geneComboBox.getValue().toUpperCase());
			sniplet.getId().setPhenotypeName(phenotypeComboBox.getValue().toUpperCase());
			sniplet.setSniplet(snipletTextArea.getText());
			snipletsDB.persist(sniplet);
		}
		
		fillCombobox(geneComboBox, sniplet.getId().getGeneName() ,new LinkedList<String>(snipletsDB.getGeneNameSet()));
		fillCombobox(phenotypeComboBox, sniplet.getId().getPhenotypeName(), new LinkedList<String>(snipletsDB.getPhenotypeSetByGene(sniplet.getId().getGeneName())));
		
	}
	
	
	
	
	
	
	@FXML
	private void removeSnipletButtonAction(ActionEvent event) {
		sniplet = new GeneSniplet();
		if (geneComboBox.getValue() == null || phenotypeComboBox.getValue() == null) {
			return;
		}
		sniplet.getId().setGeneName(geneComboBox.getValue());
		sniplet.getId().setPhenotypeName(phenotypeComboBox.getValue());
		
		Alert alert = new Alert(AlertType.CONFIRMATION);
		alert.setHeaderText("Are you sure to delete entry? This can't be undone!");
		alert.setTitle("Delete entry?");
		Optional<ButtonType> option = alert.showAndWait();
		
		if ( option.get() == ButtonType.OK) {
			snipletsDB.removeSniplet(sniplet);
			init();
		}
		
		
		
	}
	
	
	
	
	
	
	private void fillCombobox (ComboBox<String> cb, String entry, List<String> entryList) {
		
		Collections.sort(entryList);
		
		cb.setEditable(true);
		cb.getSelectionModel().clearSelection();
		cb.getItems().clear();
		cb.getItems().addAll(entryList);
		
		if (entry != null && entryList.contains(entry)) {
			cb.getSelectionModel().select(entry);
		} else {
			cb.getSelectionModel().selectFirst();
		}
		TextFields.bindAutoCompletion(cb.getEditor(), entryList);
	}

	
	
	
	
	private boolean isGeneInDb (String geneName) {

		Set<String> geneNameSet = snipletsDB.getGeneNameSet();
		
		if (geneNameSet.contains(geneName)) {
			return true;
		} else {
			return false;
		}
	}
	
	
	private boolean isPhenoInDb (String phenotypeName, String geneName) {
		Set<String> phenoNameSet = snipletsDB.getPhenotypeSetByGene(geneName);
		
		if (phenoNameSet.contains(phenotypeName)) {
			return true;
		} else {
			return false;
		}
	}

	
	private void clearAll () {
		geneComboBox.getItems().clear();
		geneComboBox.getSelectionModel().clearSelection();
		phenotypeComboBox.getItems().clear();
		phenotypeComboBox.getSelectionModel().clearSelection();
		snipletTextArea.clear();
	}
	
	
	public void init() {
		List<String> geneNameList = new LinkedList<String>();
		geneNameList.addAll(snipletsDB.getGeneNameSet());
		if (geneNameList.size() > 0) {
			fillCombobox(geneComboBox, "", geneNameList);
		} else {
			clearAll();
		}
		
		
		
	}
	
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		geneComboBox.setEditable(true);
		
		geneComboBox.valueProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
			
				if (newValue != null && isGeneInDb(newValue)) {
					List<String> phenoNameList = new LinkedList<String>();
					phenoNameList.addAll(snipletsDB.getPhenotypeSetByGene(newValue));
					fillCombobox(phenotypeComboBox, newValue, phenoNameList);
				}
			}
		});
		

		phenotypeComboBox.setEditable(true);
		phenotypeComboBox.valueProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				if (newValue != null && geneComboBox.getValue() != null) {
					if (isGeneInDb(geneComboBox.getValue()) && isPhenoInDb(newValue, geneComboBox.getValue())) {
						snipletTextArea.setText(snipletsDB.getSnipletText(new SnipletId(geneComboBox.getValue(), newValue)));
						
					} 
				}
			}
		});
		
	}
	
	
	
	
	
	
	
	
	
	
	
}
