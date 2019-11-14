/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.browseView;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.Set;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class BrowseMainViewController implements Initializable {

	
	@FXML private Button closeButton;
	@FXML private AnchorPane internetView;
	@FXML private InternetViewController internetViewController;
	@FXML private AnchorPane omimView;
	@FXML private OmimViewController omimViewController;
	@FXML private AnchorPane hgmdView;
	@FXML private HgmdViewController hgmdViewController;
	@FXML private AnchorPane dbnsfpView;
	@FXML private DbnsfpViewController dbnsfpViewController;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	@FXML
	private void closeButtonAction (ActionEvent event) {
		Stage stage = (Stage) closeButton.getScene().getWindow();
		stage.close();
	}
	
	
	
	
	
	
	
	
	
	public void init(Set<String> geneNameSet) {
		
		internetViewController.init(geneNameSet);
//		dbnsfpViewController.fillTable(geneNameSet);
		hgmdViewController.fillTable(geneNameSet);
		omimViewController.fillTable(geneNameSet);
		
	}
	
	
	
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
