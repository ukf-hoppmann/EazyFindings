package de.hoppmann.gui.controller.mainView;

import java.io.IOException;
import java.net.URL;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.Set;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.reportSniplets.GeneSniplet;
import de.hoppmann.databases.dataDB.reportSniplets.PhenotypeSniplet;
import de.hoppmann.databases.dataDB.reportSniplets.SnipletsDB;
import de.hoppmann.gui.controller.seqManager.SnipletOutputController;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;

public class ReportSnipletsMainViewController implements Initializable{


	@FXML private ComboBox<String> geneComboBox;
	@FXML private ComboBox<String> phenotypeComboBox;
	@FXML private TextArea geneSnipletArea;
	@FXML private TextArea phenotypeSnipletArea;


	private SnipletsDB snipletsDB = DbConnectionHolder.getInstance().getSnipletsDB();
	private GeneSniplet geneSniplet;
	private PhenotypeSniplet phenoSniplet;





	private Optional<ButtonType> removeConfirmation() {
		Alert alert = new Alert(AlertType.CONFIRMATION);
		alert.setTitle("Remove Entry");
		alert.setHeaderText(null);
		alert.setContentText("Remove entry? This can't be undone");
		Optional<ButtonType> result = alert.showAndWait();
		return result;
	}




	@FXML
	private void prepareSnipletsButtonAction() {
		FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/seqManager/SnipletOutput.fxml"));

		try {

			Stage stage = new Stage();
			stage.setTitle("Report Sniplets");
			stage.setScene(new Scene(loader.load()));

			SnipletOutputController snipletOutputController = loader.getController();
			snipletOutputController.init();

			stage.showAndWait();


		} catch (IOException e) {
			// TODO: handle exception
		}
	}





	@FXML 
	private void removeGeneSnipletButtonAction () {
		if (removeConfirmation().get() ==  ButtonType.OK) {
			snipletsDB.removeSniplet(geneSniplet);
			geneSniplet = null;
			fillGeneBox();
		}
	}







	@FXML
	private void removePhenoSnipletButtonAction () {
		if (removeConfirmation().get() == ButtonType.OK) {
			snipletsDB.removeSniplet(phenoSniplet);
			phenoSniplet = null;
			fillPhenotypeBox();
		}
	}





	@FXML
	private void saveGeneButtonAciton() {
		System.out.println(geneSniplet);
		if (geneSniplet == null) {
			geneSniplet = new GeneSniplet();
		} else {
//			if (geneSniplet.getGeneName())
		}
		
		if (geneComboBox.getValue() != null && !geneComboBox.getValue().trim().isEmpty()) {
			geneSniplet.setGeneName(geneComboBox.getValue());
			geneSniplet.setSniplet(geneSnipletArea.getText());
		}

		snipletsDB.persist(geneSniplet);
		fillGeneBox();
	}






	@FXML
	private void savePhenotypeButtonAction (ActionEvent event) {
		if (phenoSniplet == null) {
			phenoSniplet = new PhenotypeSniplet();
		}
		if (phenotypeComboBox.getValue() != null && !phenotypeComboBox.getValue().trim().isEmpty()) {
			phenoSniplet.setPhenotypeName(phenotypeComboBox.getValue());
			phenoSniplet.setSniplet(phenotypeSnipletArea.getText());
		}

		snipletsDB.persist(phenoSniplet);
		fillPhenotypeBox();
	}




	private void fillGeneBox() {
		List<String> geneList = snipletsDB.getGeneNameList();
		Collections.sort(geneList);

		geneComboBox.getItems().clear();
		geneComboBox.getItems().addAll(geneList);
		TextFields.bindAutoCompletion(geneComboBox.getEditor(), geneList);

		if (geneSniplet != null) {
			geneComboBox.getSelectionModel().select(geneSniplet.getGeneName());
		}
	}



	private void fillPhenotypeBox() {
		List<String> phenoList = snipletsDB.getPhenotypeNameList();
		Collections.sort(phenoList);

		phenotypeComboBox.getItems().clear();
		phenotypeComboBox.getItems().addAll(phenoList);
		TextFields.bindAutoCompletion(phenotypeComboBox.getEditor(), phenoList);

		if (phenoSniplet != null) {
			phenotypeComboBox.getSelectionModel().select(phenoSniplet.getPhenotypeName());
		}
	}


	private boolean isGeneInDb (String geneName) {

		Set<String> geneNameSet = new HashSet<String>(snipletsDB.getGeneNameList());

		if (geneNameSet.contains(geneName)) {
			return true;
		} else {
			return false;
		}
	}


	private boolean isPhenoInDb (String phenotypeName) {
		Set<String> phenoNameSet = new HashSet<String>(snipletsDB.getPhenotypeNameList());
		if (phenoNameSet.contains(phenotypeName)) {
			return true;
		} else {
			return false;
		}
	}




	public void init() {
		fillGeneBox();
		fillPhenotypeBox();
	}



	@Override
	public void initialize(URL location, ResourceBundle resources) {
		geneComboBox.setEditable(true);
		geneComboBox.valueProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				if (newValue != null && isGeneInDb(newValue)) {
					geneSniplet = snipletsDB.getGeneSniplet(newValue);
					geneSnipletArea.setText(geneSniplet.getSniplet());
				} else {
					geneSniplet = new GeneSniplet();
					geneSniplet.setGeneName(newValue);
					geneSnipletArea.clear();
				}
			}
		});


		phenotypeComboBox.setEditable(true);
		phenotypeComboBox.valueProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				if (newValue != null && isPhenoInDb(newValue)) {
					phenoSniplet = snipletsDB.getPhenotypeSniplet(newValue);
					phenotypeSnipletArea.setText(phenoSniplet.getSniplet());
				} else {
					phenoSniplet = new PhenotypeSniplet();
					phenoSniplet.setPhenotypeName(newValue);
					phenotypeSnipletArea.clear();
				}
			}
		});

	}











}
