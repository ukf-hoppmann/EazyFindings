package de.hoppmann.gui.controller.panel;

import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Set;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.databases.dataDB.panels.Disease;
import de.hoppmann.databases.dataDB.panels.Panel;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;







public class NewPanelViewController extends PanelViewController implements Initializable  {
	
	@FXML protected ComboBox<String> diseaseCBox;
	@FXML protected ComboBox<String> panelCBox;
	@FXML protected TextArea geneTextArea;
	
	private List<String> diseaseNameList = panelDB.getDiseaseNameList();
	private List<String> panelNameList;
	private PanelViewController panelTabViewController;
	private HpoPanelViewController hpoPanelViewController;
	
	
	
	
	
	private void createAlert (String text) {
		Alert alert = new Alert(AlertType.WARNING);
		alert.setTitle("WARNING");
		alert.setHeaderText(null);
		alert.setContentText(text);
		alert.showAndWait();
	}
	
	
	
	@FXML
	private void okButtonAction (ActionEvent event) {
		
		String newDiseaseName = diseaseCBox.getValue();
		String newPanelName = panelCBox.getValue();
		
		
		if (diseaseCBox.getValue() == null || panelCBox.getValue() == null) {
			createAlert("No disease or panel specified.");
			return;
		}
		
		
		if (newDiseaseName.replaceAll("\\s", "").isEmpty() || newPanelName.replaceAll("\\s", "").isEmpty()) {
			createAlert("Diseaname and panelname musn't be empty or only whitespaces.");
			return;
		}
		
		if (panelDB.panelExists(newDiseaseName, newPanelName)) {
			createAlert("Panel already exists. Can't be overwritten.");
			return;
		}
		
		
		
		
		
		if (disease.getDiseaseId() == 0) {
			disease.setDiseaseName(newDiseaseName);
		} 
		
		if (panel.getPanelId() == 0) {
			panel.setPanelName(newPanelName);
		} 
		
		
		
		panel.setGeneNamesAsSet(getGeneSetFromField());
		panel.setDisease(disease);
		panel.setHpoTerms(hpoPanelViewController.panelTermsListView.getItems());
		
		panelDB.persist(disease, panel);
		
		panelTabViewController.setDisease(disease);
		panelTabViewController.setPanel(panel);
		
		cancelButtonAction(new ActionEvent());
		
	}
	
	
	
	
	
	@FXML
	private void cancelButtonAction (ActionEvent event) {
		
		Stage stage = (Stage) geneTextArea.getScene().getWindow();
		stage.close();
		
	}

	
	
	
	
	
	private void prepareDiseaseCBox () {
		diseaseNameList = panelDB.getDiseaseNameList();
		diseaseCBox.setEditable(true);
		diseaseCBox.getItems().clear();
		Collections.sort(diseaseNameList);
		diseaseCBox.getItems().addAll(diseaseNameList);
		TextFields.bindAutoCompletion(diseaseCBox.getEditor(), diseaseNameList);
	}
	
	
	
	
	
	private void preparePanelCBox () {
		
		panelCBox.setEditable(true);
		panelCBox.getItems().clear();
		
		if (disease != null && diseaseNameList.contains(disease.getDiseaseName())) {
			panelNameList = panelDB.getPanelNameList(disease);
			Collections.sort(panelNameList);
			panelCBox.getItems().addAll(panelNameList);
			TextFields.bindAutoCompletion(panelCBox.getEditor(), panelNameList);
		}
	}
	
	
	
	
	private Set<String> getGeneSetFromField () {

		Set<String> geneSet = new HashSet<String>(Arrays.asList(geneTextArea.getText().toUpperCase().split("\n")));

		// remove empty lines
		for (Iterator<String> iterator = geneSet.iterator(); iterator.hasNext();) {
			if (iterator.next().trim().isEmpty()) {
				iterator.remove();
			}
		}

		return geneSet;
	}
	
	
	
	public void init (PanelViewController panelTabViewController, HpoPanelViewController hpoPanelViewController) {
		this.panelTabViewController = panelTabViewController;
		this.hpoPanelViewController = hpoPanelViewController;
		diseaseNameList = panelDB.getDiseaseNameList();
		prepareDiseaseCBox();
		preparePanelCBox();
	}
	


	@Override
	public void initialize(URL location, ResourceBundle resources) {

		diseaseCBox.valueProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				
				if (newValue != null && newValue.contains("-")) {
					newValue = newValue.replaceAll("-", "_");
					diseaseCBox.setValue(newValue);
				}
				
				
				if (diseaseNameList.contains(newValue)) {
					disease = panelDB.getDiseaseByName(newValue);
				} else {
					disease = new Disease();
				}
				preparePanelCBox();
				
			}
		});
		
		
		
		panelCBox.valueProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				
				if (newValue != null) {
					newValue = newValue.replaceAll("-", "_");
					panelCBox.setValue(newValue);
				}
				
				if (panelNameList != null && panelNameList.contains(newValue)) {
					panel = panelDB.getPanelByName(newValue, disease);
					List<String> panelHpoTermList = panel.getHpoTermsAsList();
					Collections.sort(panelHpoTermList);
					hpoPanelViewController.panelTermsListView.getItems().clear();
					hpoPanelViewController.panelTermsListView.getItems().addAll(panelHpoTermList);
					List<String> panelGeneList =  new ArrayList<String>(panel.getGeneNamesAsSet());
					Collections.sort(panelGeneList);
					geneTextArea.setText(String.join("\n", panelGeneList));
				} else {
					geneTextArea.clear();
					panel = new Panel();
				}
				
			}
		});
		
		
		
	}
	
	
	
	
	
	
	
	

}
