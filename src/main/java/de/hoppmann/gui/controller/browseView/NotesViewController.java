package de.hoppmann.gui.controller.browseView;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.net.URL;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;

import de.hoppmann.gui.modelsAndData.FilterSettings;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class NotesViewController implements Initializable {

	@FXML private TextArea notesTextArea;
	@FXML private ComboBox<String> patIdCBox;
	@FXML private CheckBox causalBox;
	@FXML private CheckBox artifactBox;
	private InputRepositoryData selectedRow;
	private String selectedPatId;
	
	
	
	
	
	private void updateTextArea () {
		if (selectedPatId != null) {
			if (selectedPatId.contains("General") && selectedRow.getAnnotations().getAnnotationNotes().getNotes() != null) {
				notesTextArea.setText(selectedRow.getAnnotations().getAnnotationNotes().getNotes().replace(";", "\n"));
			} else if (selectedRow.getPatIdVariantsMap().get(selectedPatId).hasNotes()) {
				notesTextArea.setText(selectedRow.getPatIdVariantsMap().get(selectedPatId).getNotes().replace(";", "\n"));	
			}
		}
	}

	
	
	private void updateCheckBoxes () {
    	artifactBox.setSelected(selectedRow.getAnnotations().getAnnotationNotes().getArtifact());
    	causalBox.setSelected(selectedRow.getAnnotations().getAnnotationNotes().getCausal());
	}
	
	
	protected void init (InputRepositoryData selectedRow) {
		this.selectedRow = selectedRow;
		updateTextArea();
		updateCheckBoxes();
		
	}
	
	
	
	
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    	
    	List<String> patIds = new LinkedList<String>(InputRepository.getInstance().getPatIds());
    	patIds.add("General");
    	Collections.sort(patIds);
    	
    	if (FilterSettings.getInstance().getIndexIdCol() != null) {
    		selectedPatId = FilterSettings.getInstance().getIndexIdCol();
    	} else if (patIds.size() > 0){
    		selectedPatId = patIds.iterator().next();
    	}
    	
    	patIdCBox.getItems().clear();
    	patIdCBox.getItems().setAll(patIds);
    	patIdCBox.setEditable(false);
    	
    	if (selectedPatId != null && patIds.contains(selectedPatId)) {
    		patIdCBox.getSelectionModel().select(selectedPatId);
    	} else {
    		patIdCBox.getSelectionModel().selectFirst();
    	}
    	
    	
    	artifactBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			selectedRow.getAnnotations().getAnnotationNotes().setArtifact(newValue);
    		}
		});

    	causalBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
    		@Override
    		public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
    			selectedRow.getAnnotations().getAnnotationNotes().setCausal(newValue);
    		}
		});
    	
    	
    	patIdCBox.valueProperty().addListener(new ChangeListener<String>() {
    		@Override
    		public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
    			selectedPatId = newValue;
    			updateTextArea();
    		}
		});
    	
    	
    	notesTextArea.focusedProperty().addListener((obs,lostFocus,gainedFocus) -> {
    		if (lostFocus) {
    			if (selectedPatId != null)
    				if (selectedPatId.contains("General")) {
    					selectedRow.getAnnotations().getAnnotationNotes().setNotes(notesTextArea.getText().replaceAll("\n", ";").replace("\t", " "));
    				} else {
    					selectedRow.getPatIdVariantsMap().get(selectedPatId).setNotes(notesTextArea.getText().replaceAll("\n", ";").replace("\t", " "));
    				}
    				
    		}
    		
    	});
    	
    }    
    
}
