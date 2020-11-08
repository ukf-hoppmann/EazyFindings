package de.hoppmann.gui.controller.browseView;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.gui.modelsAndData.InputRepositoryData;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextArea;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class NotesViewController implements Initializable {

	@FXML private TextArea notesTextArea;
	private InputRepositoryData selectedRow; 
	
	
	
	
	
	
	
	protected void init (InputRepositoryData selectedRow) {
		this.selectedRow = selectedRow;
		
		if (selectedRow.getVariantList().hasNotes()) {
			notesTextArea.setText(selectedRow.getVariantList().getNotes().replaceAll(";", "\n"));
		}
		
	}
	
	
	
	
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    	notesTextArea.focusedProperty().addListener((obs,lostFocus,gainedFocus) -> {

    		if (lostFocus) {
    			selectedRow.getVariantList().setNotes(notesTextArea.getText().replaceAll("\n", ";").replace("\t", " "));
    		}
    		
    	});
    	
    }    
    
}
