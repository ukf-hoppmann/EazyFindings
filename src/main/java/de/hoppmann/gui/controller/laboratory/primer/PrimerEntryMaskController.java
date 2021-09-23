package de.hoppmann.gui.controller.laboratory.primer;

import java.net.URL;
import java.util.Collections;
import java.util.List;
import java.util.ResourceBundle;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.laboratory.primer.PrimerAnnotation;
import de.hoppmann.databases.dataDB.laboratory.primer.PrimerDB;
import de.hoppmann.databases.dataDB.laboratory.primer.PrimerGene;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;

/**
 * @author Anselm
 * Class to add new primer informations or to edit existing informations
 * 
 * fillFields -> fill fields from database
 * getValuesFromField -> store values in fields in DB class for persisting in DB
 */


public class PrimerEntryMaskController implements Initializable {

	@FXML private ComboBox<String> geneNameBox;
	@FXML private TextField primerNameField;
	@FXML private TextField sequenceField;
	@FXML private TextField lotNumberField;
	@FXML private DatePicker entryDatePicker;
	@FXML private TextArea notesArea;
	@FXML private TextField aliquotesField;
	
	private PrimerGene gene = new PrimerGene();
	private PrimerAnnotation annotation = new PrimerAnnotation();
	
	
	
	@FXML
	private void saveButtonAction(ActionEvent event) {
		if (!getValuesFromFields())
			return;
		PrimerDB primerDB = DbConnectionHolder.getInstance().getPrimerDB();
		primerDB.persist(gene, annotation);
		cancelButtonAction(new ActionEvent());
	}
	
	
	
	@FXML
	private void cancelButtonAction (ActionEvent event) {
		Stage stage = (Stage) primerNameField.getScene().getWindow();
		stage.close();
	}
	
	
	
	
	private void fillFields () {
		primerNameField.setText(annotation.getPrimerName());
		sequenceField.setText(annotation.getSequence());
		lotNumberField.setText(annotation.getLotNumber());
		entryDatePicker.setValue(annotation.getEntryDate());
		notesArea.setText(annotation.getNotes());
		aliquotesField.setText(annotation.getNumberOfAliquotes().toString());
	}
	
	
	private boolean getValuesFromFields() {
		boolean allFine = true;
		if (geneNameBox.getValue() == null || geneNameBox.getValue().toUpperCase().equals("")) {
			Alert alert = new Alert(AlertType.WARNING);
			alert.setHeaderText(null);
			alert.setTitle("WARNING");
			alert.setContentText("The entered gene name is invalid. Check your selection");
			alert.showAndWait();
		} else {
			gene.setGeneName(geneNameBox.getValue().toUpperCase());
		}
		
		annotation.setPrimerName(primerNameField.getText());
		annotation.setSequence(sequenceField.getText().toUpperCase());
		annotation.setLotNumber(lotNumberField.getText());
		annotation.setEntryDate(entryDatePicker.getValue());
		annotation.setNotes(notesArea.getText());
		if (checkForInt(aliquotesField.getText()))
			annotation.setNumberOfAliquotes(Integer.valueOf(aliquotesField.getText()));
		else 
			allFine = false;
		return allFine;
	}
	
	
	
	private boolean checkForInt (String string) {
		try {
			Integer.valueOf(string);
			return true;
		} catch (Exception e) {
			Alert alert = new Alert(AlertType.ERROR);
			alert.setHeaderText(null);
			alert.setContentText("The value entered is not an integer. Please check.");
			alert.showAndWait();
			return false;
		}
	}
	
	
	public void init(String geneName, PrimerAnnotation annotation) {
		gene = DbConnectionHolder.getInstance().getPrimerDB().getPrimerGeneByGeneName(geneName); 
		this.annotation = annotation;
		fillFields();
		geneNameBox.getItems().add(geneName);
		geneNameBox.getSelectionModel().selectFirst();
		geneNameBox.setEditable(false);
	}
	
	
	public void init() {
		List<String> geneNames = DbConnectionHolder.getInstance().getPrimerDB().getGeneNameList();
		Collections.sort(geneNames);
		geneNameBox.getItems().addAll(geneNames);
		geneNameBox.setEditable(true);
		TextFields.bindAutoCompletion(geneNameBox.getEditor(), geneNames);
	}
	
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		geneNameBox.focusedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				if (oldValue) {
					PrimerGene curGene = DbConnectionHolder.getInstance().getPrimerDB().getPrimerGeneByGeneName(geneNameBox.getValue());
					if (curGene != null) {
						gene = curGene;
					} else {
						gene = new PrimerGene();
					}
				}
			}
		});
		
	}
}
