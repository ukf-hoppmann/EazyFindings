/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.mainView;

import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.databases.configDB.panels.Disease;
import de.hoppmann.databases.configDB.panels.Panel;
import de.hoppmann.databases.configDB.panels.PanelDB;
import de.hoppmann.gui.controller.editorView.EditorViewController;
import de.hoppmann.gui.modelsAndData.FilterSettings;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class PanelTabViewController implements Initializable {

	@FXML private ComboBox<String> diseaseCBox;
	@FXML private ComboBox<String> panelCBox;
	@FXML private TextArea geneTextArea;

	private PanelDB panelDB = new PanelDB();
	private Panel panel = new Panel();
	private Disease disease = new Disease();









	@FXML
	private void removePanelButtonAction (ActionEvent event) {

		if (panelCBox.getValue() != null && checkIfPanelInPanelList(diseaseCBox.getValue(), panelCBox.getValue())) {
			panel = panelDB.getPanelByName(panelCBox.getValue());
			panelDB.deletePanel(panel);
			panel = new Panel();
			panelCBox.getItems().clear();
			geneTextArea.clear();
			fillPanelBox();
		}

	}








	@FXML
	private void removeDiseaseButtonAction (ActionEvent event) {
		if (diseaseCBox.getValue() != null && checkDiseseInDiseaseList(diseaseCBox.getValue())) {
			disease = panelDB.getDiseaseByName(diseaseCBox.getValue());
			panelDB.deleteDisease(disease);
			disease = new Disease();
			panel = new Panel();
			diseaseCBox.getItems().clear();
			panelCBox.getItems().clear();
			geneTextArea.clear();
			fillDiseaseBox();
			
		}
	}










	@FXML
	private void saveButtonAction (ActionEvent event) {

		if (diseaseCBox.getValue() != null) {
			disease.setDiseaseName(diseaseCBox.getValue());
		}

		if (panelCBox.getValue() != null) {
			if (panel == null) {
				panel = new Panel();
			}
			
			panel.setPanelName(panelCBox.getValue());
			
			// check if panelname allready exists
			Map<String, Long> panelMap = panelDB.getPanelMap(disease);
			
			if (panelMap.containsKey(panel.getPanelName()) && !panelMap.get(panel.getPanelName()).equals(panel.getPanelId())) {
				Alert alert = new Alert(AlertType.WARNING);
				alert.setHeaderText(null);
				alert.setContentText("Panel name allready exists.");
				alert.showAndWait();
				fillDiseaseBox();
				return;
			}

			
			Set<String> geneSet = new HashSet<String>(Arrays.asList(geneTextArea.getText().toUpperCase().split("\n")));

			// remove empty lines
			for (Iterator<String> iterator = geneSet.iterator(); iterator.hasNext();) {
				if (iterator.next().trim().isEmpty()) {
					iterator.remove();
				}
			}

			panel.setGeneNamesAsSet(geneSet);
			panel.setDisease(disease);
		}

		panelDB.persist(disease, panel);

		fillDiseaseBox();
	}





	@FXML
	private void newPanelButtonAction (ActionEvent event) {
		panelCBox.getSelectionModel().clearSelection();
		geneTextArea.clear();

		panel = new Panel();

	}







	@FXML
	private void newDiseaseButtonAction (ActionEvent event) {
		diseaseCBox.getSelectionModel().clearSelection();
		panelCBox.getSelectionModel().clearSelection();
		panelCBox.getItems().clear();
		geneTextArea.clear();

		disease = new Disease();
		panel = new Panel();
	}







	@FXML
	private void findingsTableButtonAction (ActionEvent event) {

		try {
			FXMLLoader fXMLLoader = new FXMLLoader(getClass().getResource("/fxml/editorView/EditorView.fxml"));

			Parent root = fXMLLoader.load();
			Stage stage = new Stage();
			stage.setTitle("Findings Table");
			stage.setScene(new Scene(root));

			EditorViewController editorViewController = fXMLLoader.getController();

			stage.showAndWait();
		} catch (IOException ex) {
			Logger.getLogger(PanelTabViewController.class.getName()).log(Level.SEVERE, null, ex);
		}

	}














	@FXML 
	private void billingTableButtonAction (ActionEvent event) {


		System.out.println(disease + "\t" + disease.getDiseaseId() + "\t" + disease.getDiseaseName());
		System.out.println(panel + "\t" + panel.getPanelId()+ "\t" + panel.getPanelName());
		//        
		//        try {
		//            FXMLLoader fXMLLoader = new FXMLLoader(getClass().getResource("/fxml/editorView/EditorView.fxml"));
		//            
		//            Parent root = fXMLLoader.load();
		//            Stage stage = new Stage();
		//            stage.setTitle("Billing Table");
		//            stage.setScene(new Scene(root));
		//            
		//            EditorViewController editorViewController = fXMLLoader.getController();
		//            
		//            stage.showAndWait();
		//        } catch (IOException ex) {
		//            Logger.getLogger(PanelTabViewController.class.getName()).log(Level.SEVERE, null, ex);
		//        }

	}








	private void fillPanelBox () {

		List<String> panelNameList = panelDB.getPanelNameList(disease);
		panelCBox.setEditable(true);
		panelCBox.getItems().clear();
		panelCBox.getItems().addAll(panelNameList);
		panelCBox.getSelectionModel().clearSelection();

		FilterSettings settings = FilterSettings.getInstance();
		if (settings.getPanelName() != null) {
			panelCBox.getSelectionModel().select(settings.getPanelName());
		} else {
			panelCBox.getSelectionModel().selectFirst();
		}

		TextFields.bindAutoCompletion(panelCBox.getEditor(), panelNameList);
	}








	private void fillDiseaseBox () {
		List<String> diseaseNames = panelDB.getDiseaseNameList();

		diseaseCBox.setEditable(true);
		diseaseCBox.getItems().clear();
		diseaseCBox.getItems().addAll(diseaseNames);
		diseaseCBox.getSelectionModel().clearSelection();

		FilterSettings settings = FilterSettings.getInstance();

		if (settings.getDiseaseName() != null) {
			diseaseCBox.getSelectionModel().select(settings.getDiseaseName());
		} else if (disease.getDiseaseName() != null && !disease.getDiseaseName().isEmpty()) {
			diseaseCBox.getSelectionModel().select(disease.getDiseaseName());
		} else {
			diseaseCBox.getSelectionModel().selectFirst();
		}
		TextFields.bindAutoCompletion(diseaseCBox.getEditor(), diseaseNames);
	}






	private void fillGeneTextArea () {
		geneTextArea.clear();
		geneTextArea.setText(String.join(System.lineSeparator(), panel.getGeneNamesAsSet()));
	}











	protected void init() {

		fillDiseaseBox();

	}




	private boolean checkDiseseInDiseaseList (String diseaseName) {

		List<String> diseaseNameList = panelDB.getDiseaseNameList();
		if (diseaseNameList.contains(diseaseName)) {
			return true;
		} else {
			return false;
		}
	}




	private boolean checkIfPanelInPanelList (String diseaseName, String panelName) {

		if (checkDiseseInDiseaseList(diseaseName)) {
			List<String> panelNameList = panelDB.getPanelNameList(disease);
			if (panelNameList.contains(panelName)) {
				return true;
			} else {
				return false;
			}
		} else {
			return false;
		}

	}



	/**
	 * Initializes the controller class.
	 */
	@Override
	public void initialize(URL url, ResourceBundle rb) {






		diseaseCBox.valueProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				if (newValue != null) {

					if (checkDiseseInDiseaseList(newValue)) {
						disease = panelDB.getDiseaseByName(newValue);
						fillPanelBox();
					}
				}
			}
		});



		panelCBox.valueProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				if (newValue != null) {
					if (checkIfPanelInPanelList(diseaseCBox.getValue(), newValue)) {
						panel = panelDB.getPanelByName(newValue);
						fillGeneTextArea();
					} else {
						panel = null;
						panelCBox.getItems().clear();
						geneTextArea.clear();
					}
				} else {
					panel = null;
					panelCBox.getItems().clear();
					geneTextArea.clear();
				}
			}
		});




	}    

}
