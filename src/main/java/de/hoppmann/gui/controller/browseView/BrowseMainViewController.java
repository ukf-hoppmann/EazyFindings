/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.browseView;

import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.Set;

import de.hoppmann.gui.modelsAndData.FilterSettings;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Accordion;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.TitledPane;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class BrowseMainViewController implements Initializable {

	
	@FXML private Button closeButton;
	@FXML private NotesViewController notesViewController;
	@FXML private OwnPatientViewController ownPatientViewController;
	@FXML private InternetViewController internetViewController;
	@FXML private OmimViewController omimViewController;
	@FXML private HgmdViewController hgmdViewController;
	@FXML private DbnsfpViewController dbnsfpViewController;
	@FXML private ClinvarViewController clinvarViewController;
	@FXML private Accordion accordion;
	@FXML private TitledPane notesPane, ownPatientsPane, internetPane, omimPane, hgmdPane, dbnsfpPane;
	
	private InputRepositoryData selectedRow; 
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	@FXML
	private void closeButtonAction (ActionEvent event) {

		Stage stage = (Stage) closeButton.getScene().getWindow();
		stage.close();
	}
	
	
	
	
	
	private void chooseIndex () {
		ChoiceDialog<String> dialog = new ChoiceDialog<>();
		dialog.setHeaderText(null);
		dialog.setContentText("Choose index:");
		dialog.getItems().addAll(selectedRow.getPatIdVariantsMap().keySet());
		Optional<String> result = dialog.showAndWait();
		result.ifPresent(index -> {
			FilterSettings.getInstance().setIndexIdCol(index);
		});
	}
	
	@FXML
	private void openVarInIgvButtonAction () {
		String chr = selectedRow.getAnnotation().getAnnotationId().getChr();
		String pos = selectedRow.getAnnotation().getAnnotationId().getStart().toString();
		String patId = FilterSettings.getInstance().getIndexIdCol();
		if (patId == null) {
			chooseIndex();
			patId = FilterSettings.getInstance().getIndexIdCol();
		}
		new OpenInIGV(chr, pos, patId);
	}
	
	
	
	
	private Map<String, String> prepareGenePnomenMap(InputRepositoryData selectedRow) {
    	Map<String, String> genePnomenMap = new HashMap<String, String>();
		String[] geneNameList = selectedRow.getAnnotation().getGeneName().split(",");
    	String[] pNomenList = selectedRow.getAnnotation().getpNomen().split(",");
    	
    	for (int i = 0; i < geneNameList.length; i++) {
			genePnomenMap.put(geneNameList[i], pNomenList[i]);
		}
    	
    	return genePnomenMap;
    }
	
	
	public void init(InputRepository input, InputRepositoryData selectedRow) {
		this.selectedRow = selectedRow;
		String chr = selectedRow.getAnnotation().getAnnotationId().getChr();
		String start = selectedRow.getAnnotation().getAnnotationId().getStart().toString();
		String stop = selectedRow.getAnnotation().getAnnotationId().getEnd().toString();
		
		
		Set<String> geneNameSet = new HashSet<String>(Arrays.asList(selectedRow.getAnnotation().getGeneName().split(",")));
		Map<String, String> genePnomenMap = prepareGenePnomenMap(selectedRow);
		notesViewController.init(selectedRow);
		internetViewController.init(genePnomenMap, input, selectedRow);
		dbnsfpViewController.fillTable(geneNameSet);
		hgmdViewController.fillTable(geneNameSet);
		omimViewController.fillTable(geneNameSet);
		ownPatientViewController.init(selectedRow);
		clinvarViewController.init(chr, start, stop);
		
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
