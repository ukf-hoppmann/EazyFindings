package de.hoppmann.gui.controller.laboratory.primer;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.laboratory.PrimerAnnotation;
import de.hoppmann.databases.dataDB.laboratory.PrimerDB;
import de.hoppmann.databases.dataDB.laboratory.PrimerGene;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class PrimerEntryMaskController implements Initializable {

	@FXML private ComboBox<String> geneNameBox;
	@FXML private TextField primerNameField;
	@FXML private TextField sequenceField;
	@FXML private TextField lotNumberField;
	@FXML private DatePicker entryDatePicker;
	
	private PrimerGene gene = new PrimerGene();
	private PrimerAnnotation annotation = new PrimerAnnotation();
	
	
	
	@FXML
	private void saveButtonAction(ActionEvent event) {
		getValuesFromFields();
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
		
		
	}
	
	
	private void getValuesFromFields() {
		
		annotation.setPrimerName(primerNameField.getText());
		annotation.setSequence(sequenceField.getText());
		annotation.setLotNumber(lotNumberField.getText());
		annotation.setEntryDate(entryDatePicker.getValue());
		
	}
	
	
	
	
	public void init(PrimerGene gene, PrimerAnnotation annotation) {
		this.gene = gene;
		this.annotation = annotation;
		fillFields();
		geneNameBox.setEditable(false);
	}
	
	
	public void init() {
		
	}
	
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {

		
		
	}
}
