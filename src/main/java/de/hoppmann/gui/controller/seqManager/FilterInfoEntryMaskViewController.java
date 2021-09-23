package de.hoppmann.gui.controller.seqManager;

import java.net.URL;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.FilterInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import de.hoppmann.generalOprations.CheckValues;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class FilterInfoEntryMaskViewController implements Initializable{

	@FXML private AnchorPane rootPane;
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
	
	
	
	
	private void fillFields () {
		referralCBox.setValue(filterInfo.getReferral());
		referralDatePicker.setValue(filterInfo.getReferralDate());
		reportDatePicker.setValue(filterInfo.getReportDate());
		validateDatePicker.setValue(filterInfo.getValidationDate());
		panelCBox.setValue(filterInfo.getPanelName());
		editorField.setText(filterInfo.getEditorName());
		billedBox.setSelected(filterInfo.getBilled());
		filterNotesArea.setText(CheckValues.addNewLine(filterInfo.getFilterNotes()));
		
	}
	
	
	
	
	private void retrieveFileds () {
		filterInfo.setEditorName(CheckValues.removeWhiteSpace(editorField.getText()));
		filterInfo.setReferral(CheckValues.removeWhiteSpace(referralCBox.getValue()));
		filterInfo.setReferralDate(referralDatePicker.getValue());
		filterInfo.setReportDate(reportDatePicker.getValue());
		filterInfo.setValidationDate(validateDatePicker.getValue());
		filterInfo.setPanelName(CheckValues.removeWhiteSpace(panelCBox.getValue()));
		filterInfo.setBilled(billedBox.isSelected());
		filterInfo.setFilterNotes(CheckValues.replaceNewLine(filterNotesArea.getText()));
		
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
		
		rootPane.setOnKeyPressed(event -> {if (event.getCode() == KeyCode.ENTER) saveButtonAction();});
		
	}


	public FilterInfo getFilterInfo() {
		return filterInfo;
	}
	
	
}
