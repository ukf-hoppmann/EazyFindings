package de.hoppmann.gui.controller.seqManager;

import java.net.URL;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.configDB.seqManager.PatientInfo;
import de.hoppmann.databases.configDB.seqManager.RunInfo;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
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
    @FXML private ComboBox<String> barcode1IndexCBox;
    @FXML private TextField barcode2Field;
    @FXML private ComboBox<String> barcode2IndexCBox;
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
    	barcode1IndexCBox.setValue(runInfo.getBarcode1Index());
    	barcode1Field.setText(runInfo.getBarcode1());
    	barcode2IndexCBox.setValue(runInfo.getBarcode2Index());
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
    	runInfo.setBarcode1Index(barcode1IndexCBox.getValue());
    	runInfo.setBarcode1(barcode1Field.getText());
    	runInfo.setBarcode2Index(barcode2IndexCBox.getValue());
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
		
		
		barcode1IndexCBox.setEditable(false);
		barcode1IndexCBox.getItems().addAll(IndexMaps.barcode1IndexMap.keySet());
		TextFields.bindAutoCompletion(barcode1IndexCBox.getEditor(), IndexMaps.barcode1IndexMap.keySet());
		barcode1IndexCBox.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				if (IndexMaps.barcode1IndexMap.containsKey(newValue)) {
					barcode1Field.setText(IndexMaps.barcode1IndexMap.get(newValue));
				}
			}
		});
		
		
		barcode2IndexCBox.setEditable(false);
		barcode2IndexCBox.getItems().addAll(IndexMaps.barcode2IndexMap.keySet());
		TextFields.bindAutoCompletion(barcode2IndexCBox.getEditor(), IndexMaps.barcode2IndexMap.keySet());
		barcode2IndexCBox.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				if (IndexMaps.barcode2IndexMap.containsKey(newValue)) {
					barcode2Field.setText(IndexMaps.barcode2IndexMap.get(newValue));
				}
			}
		});
		
		
		
	}


	public RunInfo getRunInfo() {
		return runInfo;
	}
	
	
	
	
	private static class IndexMaps {
		
		protected static Map<String, String> barcode1IndexMap = new HashMap<String, String>();
		
		protected static Map<String, String> barcode2IndexMap = new HashMap<String, String>();
		
		static {
			barcode1IndexMap.put("A1", "AAGGTTCC");
			
			
			barcode2IndexMap.put("A2", "CCTTGGAA");
		}		
		
	}
	
	
	
	
	
}
