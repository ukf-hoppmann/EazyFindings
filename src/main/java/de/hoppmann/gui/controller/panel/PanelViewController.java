/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.panel;

import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.panels.Disease;
import de.hoppmann.databases.dataDB.panels.Panel;
import de.hoppmann.databases.dataDB.panels.PanelDB;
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
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class PanelViewController implements Initializable {

	@FXML private ComboBox<String> diseaseCBox;
	@FXML private ComboBox<String> panelCBox;
	@FXML protected TextArea geneTextArea;
	@FXML private Label lastModLable;
	@FXML private CheckBox approvedCheckBox;

	protected PanelDB panelDB = DbConnectionHolder.getInstance().getPanelDB();
	protected Panel panel = new Panel();
	protected Disease disease = new Disease();









	@FXML
	private void removePanelButtonAction (ActionEvent event) {

		if (panelCBox.getValue() != null && checkIfPanelInPanelList(diseaseCBox.getValue(), panelCBox.getValue())) {
			panel = panelDB.getPanelByName(panelCBox.getValue(), panelDB.getDiseaseByName(diseaseCBox.getValue()));
			panelDB.deletePanel(panel);
			panel = new Panel();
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





	@FXML
	private void saveButtonAction (ActionEvent event) {

		if (diseaseCBox.getValue() != null) {
			disease.setDiseaseName(diseaseCBox.getValue());
		}

		if (panelCBox.getValue() != null) {
			if (panel == null) {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setTitle("ERROR");
				alert.setHeaderText(null);
				alert.setContentText("Something whent wrong. Data not saved.");
				alert.showAndWait();
				return;
			}

			panel.setPanelName(panelCBox.getValue());

			panel.setGeneNamesAsSet(getGeneSetFromField());
			panel.setDisease(disease);
		}
		panel.setApproved(approvedCheckBox.isSelected());
		panelDB.persist(disease, panel);

		fillDiseaseBox();
	}







	@FXML
	private void newDiseaseButtonAction (ActionEvent event) {



		try {

			FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/panel/NewPanelMainView.fxml"));
			Parent root = fxmlLoader.load();

			Stage stage = new Stage();
			stage.setTitle("Create new Panel");
			stage.setScene(new Scene(root));

			NewPanelMainViewController newPanelMainViewController = fxmlLoader.getController();
			newPanelMainViewController.init(this);

			stage.showAndWait();



			fillDiseaseBox();

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}












	@FXML 
	private void billingTableButtonAction (ActionEvent event) {

		try {

			FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/panel/PrepareBillingTableView.fxml"));

			Parent root;
			root = loader.load();

			Stage stage = new Stage();
			stage.setTitle("Prepare billing table.");
			stage.setScene(new Scene(root));

			PrepareBillingTableViewController prepareBillingTableViewController = loader.getController();
			prepareBillingTableViewController.init(panel);

			stage.showAndWait();

		} catch (Exception e) {
			Logger.getLogger(PanelViewController.class.getName()).log(Level.SEVERE, null, e);
		}

	}











	private void fillPanelBox () {

		List<String> panelNameList = panelDB.getPanelNameList(disease);
		Collections.sort(panelNameList, String.CASE_INSENSITIVE_ORDER);
		if (panel == null) {
			return;
		}

		panelCBox.setEditable(true);
		panelCBox.getSelectionModel().clearSelection();
		panelCBox.getItems().clear();
		panelCBox.getItems().addAll(panelNameList);

		if (panelNameList.size() > 0) {
			if (panel != null && panelNameList.contains(panel.getPanelName())) {
				panelCBox.getSelectionModel().select(panel.getPanelName());
			} else {
				panelCBox.getSelectionModel().selectFirst();
			}
		} 

		TextFields.bindAutoCompletion(panelCBox.getEditor(), panelNameList);
		approvedCheckBox.setSelected(panel.isApproved());


	}








	public void fillDiseaseBox () {
		List<String> diseaseNameList = panelDB.getDiseaseNameList();
		Collections.sort(diseaseNameList, String.CASE_INSENSITIVE_ORDER);
		diseaseCBox.setEditable(true);
		diseaseCBox.getItems().clear();
		diseaseCBox.getItems().addAll(diseaseNameList);
		diseaseCBox.getSelectionModel().clearSelection();

		if (disease != null && diseaseNameList.contains(disease.getDiseaseName())) {
			diseaseCBox.getSelectionModel().select(disease.getDiseaseName());
		} else {
			diseaseCBox.getSelectionModel().selectFirst();
		}
		TextFields.bindAutoCompletion(diseaseCBox.getEditor(), diseaseNameList);
	}






	private void fillGeneTextArea () {
		geneTextArea.clear();
		List<String> sortedPanel = panel.getGeneNamesAsSet().stream().collect(Collectors.toList());
		Collections.sort(sortedPanel, String.CASE_INSENSITIVE_ORDER);
		geneTextArea.setText(String.join(System.lineSeparator(), sortedPanel));
		lastModLable.setText("Last modified: " + panel.getLastUpdate());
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

	
//	private void loadData() {
//		approvedCheckBox.setSelected(panel.isApproved());
//	}
	
	

	public void init(HpoPanelViewController hpoPanelViewController) {
		hpoPanelViewController.init(geneTextArea);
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
				geneTextArea.clear();
				if (newValue != null) {
					if (checkIfPanelInPanelList(diseaseCBox.getValue(), newValue)) {
						panel = panelDB.getPanelByName(newValue, panelDB.getDiseaseByName(diseaseCBox.getValue()));
						fillGeneTextArea();
					} 
				} 
			}
		});
		
		geneTextArea.focusedProperty().addListener(changed -> {
				SortedSet<String> splitText = new TreeSet<>(Arrays.asList(geneTextArea.getText().toUpperCase().split(",|;| |\n|\t")));
				splitText.remove("");
				geneTextArea.setText(String.join(System.lineSeparator(), splitText));
		});
		




	}









	public void setPanel(Panel panel) {
		this.panel = panel;
	}


	public void setDisease(Disease disease) {
		this.disease = disease;
	}    

}
