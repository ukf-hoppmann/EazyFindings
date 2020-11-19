/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.browseView;

import java.net.URL;
import java.util.Arrays;
import java.util.HashSet;
import java.util.ResourceBundle;
import java.util.Set;

import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Accordion;
import javafx.scene.control.Button;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class BrowseMainViewController implements Initializable {

	
	@FXML private Button closeButton;
	@FXML private AnchorPane notesView;
	@FXML private NotesViewController notesViewController;
	@FXML private AnchorPane ownPatientsView;
	@FXML private OwnPatientViewController ownPatientViewController;
	@FXML private AnchorPane internetView;
	@FXML private InternetViewController internetViewController;
	@FXML private AnchorPane omimView;
	@FXML private OmimViewController omimViewController;
	@FXML private AnchorPane hgmdView;
	@FXML private HgmdViewController hgmdViewController;
	@FXML private AnchorPane dbnsfpView;
	@FXML private DbnsfpViewController dbnsfpViewController;
	@FXML private Accordion accordion;
	@FXML private TitledPane notesPane, ownPatientsPane, internetPane, omimPane, hgmdPane, dbnsfpPane;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	@FXML
	private void closeButtonAction (ActionEvent event) {

		Stage stage = (Stage) closeButton.getScene().getWindow();
		stage.close();
	}
	
	
	
	
	
	
	
	
	
	public void init(InputRepository input, InputRepositoryData selectedRow) {
		
		Set<String> geneNameSet = new HashSet<String>(Arrays.asList(selectedRow.getAnnotation().getGeneName().split(",")));
		notesViewController.init(selectedRow);
		internetViewController.init(geneNameSet, input, selectedRow);
		dbnsfpViewController.fillTable(geneNameSet);
		hgmdViewController.fillTable(geneNameSet);
		omimViewController.fillTable(geneNameSet);
		ownPatientViewController.init(selectedRow);
		
		accordion.setExpandedPane(notesPane);
		
	}
	
	
	
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
