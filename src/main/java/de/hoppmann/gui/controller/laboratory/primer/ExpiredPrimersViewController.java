package de.hoppmann.gui.controller.laboratory.primer;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import de.hoppmann.databases.dataDB.laboratory.primer.PrimerAnnotation;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.stage.Stage;

public class ExpiredPrimersViewController implements Initializable {
	
	@FXML TableColumn<PrimerAnnotation, String> primerCol;
	@FXML TableColumn<PrimerAnnotation, String> sequenceCol;
	@FXML TableColumn<PrimerAnnotation, String> entryDateCol;
	@FXML TableColumn<PrimerAnnotation, String> lotNumberCol;
	@FXML TableColumn<PrimerAnnotation, String> notesCol;
	@FXML TableColumn<PrimerAnnotation, String> dismissCol;
	@FXML Button okButton;
	
	
	
	
	
	
	 @FXML
	 private void okButtonAction(ActionEvent event) {
		 Stage stage = (Stage) okButton.getScene().getWindow();
		 stage.close();
	 }
	
	
	public void init(List<PrimerAnnotation> primerList) {
		
	}
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		primerCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getPrimerName()));
		sequenceCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getSequence()));
		entryDateCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getEntryDate().toString()));
		lotNumberCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getLotNumber()));
		notesCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getNotes()));
		dismissCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getSequence()));
	}

}
