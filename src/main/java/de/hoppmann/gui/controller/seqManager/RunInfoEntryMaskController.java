package de.hoppmann.gui.controller.seqManager;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.configDB.seqManager.PatientInfo;
import de.hoppmann.databases.configDB.seqManager.RunInfo;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class RunInfoEntryMaskController implements Initializable{

    @FXML private ComboBox<String> sequencerBox;
    @FXML private TextField runNumberField;
    @FXML private TextField barcode1Field;
    @FXML private TextField barcode1IndexField;
    @FXML private TextField barcode2Field;
    @FXML private TextField barcode2IndexField;
    @FXML private TextField chemistryField;
    @FXML private TextArea runNotesArea;
    @FXML private DatePicker runDatePicker;

    private RunInfo runInfo;
    private PatientInfo patInfo;
    private final ObservableList<String> seqBoxOptions = 
            FXCollections.observableArrayList("NextSeq", "Proton", "SOLiD"); 

	
    
    
    @FXML
    private void saveButtonAction (ActionEvent event) {
    	
    	retrieveEntries();
    	DbConnectionHolder.getSeqManagerDB().persist(patInfo, runInfo);
    	Stage stage = (Stage) runNotesArea.getScene().getWindow();
    	stage.close();
    }
	
    
    @FXML
    private void cancelButtonAction (ActionEvent event) {
    	runInfo = null;
    	Stage stage = (Stage) runNotesArea.getScene().getWindow();
    	stage.close();
    }
	
    
    private void fillFields () {
    	sequencerBox.setValue(runInfo.getSequencer());
    	runNumberField.setText(runInfo.getRunNumber());
    	barcode1IndexField.setText(runInfo.getBarcode1Index());
    	barcode1Field.setText(runInfo.getBarcode1());
    	barcode2IndexField.setText(runInfo.getBarcode2Index());
    	barcode2Field.setText(runInfo.getBarcode2());
    	chemistryField.setText(runInfo.getRunChemistry());
    	runNotesArea.setText(runInfo.getRunNotes());
    	if (runInfo.getRunDate() != null) {
    		try {
				runDatePicker.setValue(LocalDate.parse(runInfo.getRunDate()));
			} catch (Exception e) {
				runDatePicker.setValue(null);
			}
    	}
    	
    	
    }
    
    
    private void retrieveEntries () {
    	
    	runInfo.setSequencer(sequencerBox.getValue());
    	runInfo.setRunNumber(runNumberField.getText());
    	runInfo.setBarcode1Index(barcode1IndexField.getText());
    	runInfo.setBarcode1(barcode1Field.getText());
    	runInfo.setBarcode2Index(barcode2IndexField.getText());
    	runInfo.setBarcode2(barcode2Field.getText());
    	runInfo.setRunChemistry(chemistryField.getText());
    	runInfo.setRunNotes(runNotesArea.getText());
    	
    	if (runDatePicker.getValue() != null) {
    		runInfo.setRunDate(runDatePicker.getValue().toString());
    	} else {
    		runInfo.setRunDate("");
    	}
    }
    
    
    public void init(PatientInfo patInfo, RunInfo runInfo) {
    	this.runInfo = runInfo;
    	this.patInfo = patInfo;
    	fillFields();
    }
    
    
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		
		sequencerBox.setEditable(true);
		sequencerBox.getItems().setAll(seqBoxOptions);
		
	}


	public RunInfo getRunInfo() {
		return runInfo;
	}
	
	
}
