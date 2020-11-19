package de.hoppmann.gui.controller.filterView;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.gui.modelsAndData.FilterSettings;
import de.hoppmann.gui.modelsAndData.InputRepository;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class CustomFilterPrepareColumns {

	
	private ComboBox<String> columnBox = new ComboBox<String>();
	private ChoiceBox<String> filterTypeBox = new ChoiceBox<String>();
	private TextField valueField = new TextField();
	
	private String filterType;
	private String column;
	

	
	public CustomFilterPrepareColumns () {
		prepareElements();
		prepareListener();
	}
	
	
	private void prepareListener() {
		
		filterTypeBox.valueProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				filterType = newValue;
			}
		});
		
		
		
		
		columnBox.focusedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				if (oldValue) {
					if (InputRepository.getInstance().getAllVarList().contains(columnBox.getValue())) {
						column = columnBox.getValue();
					}
				}
			}
		});
		
	}
	
	
	private void prepareElements() {
		filterTypeBox.getItems().addAll(FilterSettings.getInstance().getFilterTypeChoiceList());
		
		columnBox.getItems().addAll(InputRepository.getInstance().getAllVarList());
		TextFields.bindAutoCompletion(columnBox.getEditor(), InputRepository.getInstance().getAllVarList());
	}


	public String getFilterType() {
		return filterType;
	}


	public String getColumn() {
		return column;
	}


	public String getFilterValue() {
		return valueField.getText();
	}


	public ComboBox<String> getColumnBox() {
		return columnBox;
	}


	public ChoiceBox<String> getFilterTypeBox() {
		return filterTypeBox;
	}


	public TextField getValueField() {
		return valueField;
	}
	
	
	
	
	
	
	
}
