package de.hoppmann.gui.controller.laboratory.primer;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class PreparePrimerTable {
	
	@FXML TextField primerName = new TextField();
	@FXML TextField primerSequence = new TextField();
	@FXML TextField lotNumber = new TextField();
	@FXML DatePicker entryDate = new DatePicker();
	
	
	
	public PreparePrimerTable (TableView<String> tableView) {
		
		addListener();
		
		
	}

	
	
	
	private void prepareColumns() {
		
	}
	
	
	
	
	
	
	
	private void addListener() {
		
	}

	public TextField getPrimerName() {
		return primerName;
	}

	public TextField getPrimerSequence() {
		return primerSequence;
	}

	public TextField getLotNumber() {
		return lotNumber;
	}

	public DatePicker getEntryDate() {
		return entryDate;
	}





}
