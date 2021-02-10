package de.hoppmann.gui.controller.seqManager;

import java.net.URL;
import java.time.LocalDate;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.FilterInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class FilterInfoEntryMaskViewController implements Initializable{

	@FXML private ComboBox<String> referralCBox;
    @FXML private DatePicker referralDatePicker;
    @FXML private DatePicker reportDatePicker;
    @FXML private DatePicker validateDatePicker;
    @FXML private ComboBox<String> panelCBox;
    @FXML private TextField editorField;
    @FXML private CheckBox billedBox;
    @FXML private TextArea filterNotesArea;
	
	private RunInfo runInfo;
	private FilterInfo filterInfo;
	private final ObservableList<String> referralCBoxOptions = FXCollections.observableArrayList("MVZ", "HSA", "private");
	
	@FXML
	private void saveButtonAction () {
		retrieveFileds();
		DbConnectionHolder.getInstance().getSeqManagerDB().persist(runInfo, filterInfo);
		Stage stage = (Stage) editorField.getScene().getWindow();
		stage.close();
	}
	
	
	@FXML void cancelButtonAction () {
		filterInfo = null;
		Stage stage = (Stage) editorField.getScene().getWindow();
		stage.close();
	}
	
	
	
	private String dateToString (LocalDate date) {
		if (date != null) {
    		return date.toString();
    	} else {
    		return "";
    	}
	
	}
	
	
	private LocalDate stringToDate (String dateString) {
		if (runInfo.getRunDate() != null) {
    		try {
    			return LocalDate.parse(dateString);
			} catch (Exception e) {
				return null;
			}
    	} else {
    		return null;
    	}
	}
	
	
	
	
	
	private void fillFields () {
		referralCBox.setValue(filterInfo.getReferral());
		referralDatePicker.setValue(stringToDate(filterInfo.getReferralDate()));
		reportDatePicker.setValue(stringToDate(filterInfo.getReportDate()));
		validateDatePicker.setValue(stringToDate(filterInfo.getValidationDate()));
		panelCBox.setValue(filterInfo.getPanelName());
		editorField.setText(filterInfo.getEditorName());
		billedBox.setSelected(filterInfo.getBilled());
		filterNotesArea.setText(CheckVlaues.addNewLine(filterInfo.getFilterNotes()));
		
	}
	
	
	
	
	private void retrieveFileds () {
		filterInfo.setEditorName(CheckVlaues.removeWhiteSpace(editorField.getText()));
		filterInfo.setReferral(CheckVlaues.removeWhiteSpace(referralCBox.getValue()));
		filterInfo.setReferralDate(dateToString(referralDatePicker.getValue()));
		filterInfo.setReportDate(dateToString(reportDatePicker.getValue()));
		filterInfo.setValidationDate(dateToString(validateDatePicker.getValue()));
		filterInfo.setPanelName(CheckVlaues.removeWhiteSpace(panelCBox.getValue()));
		filterInfo.setBilled(billedBox.isSelected());
		filterInfo.setFilterNotes(CheckVlaues.replaceNewLine(filterNotesArea.getText()));
		
	}
	
	
	
	
	public void init (RunInfo runInfo, FilterInfo filterInfo) {
		this.runInfo = runInfo;
		this.filterInfo = filterInfo;
		fillFields();
	}
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		
		List<String> panelNameList = new LinkedList<String>(DbConnectionHolder.getInstance().getPanelDB().getAllPanelsAsSet());
		Collections.sort(panelNameList);
		
		panelCBox.setEditable(true);
		panelCBox.getItems().addAll(panelNameList);
		TextFields.bindAutoCompletion(panelCBox.getEditor(), panelNameList);
		
		
		referralCBox.setEditable(true);
		referralCBox.getItems().addAll(referralCBoxOptions);
		
		
		
	}


	public FilterInfo getFilterInfo() {
		return filterInfo;
	}
	
	
}
