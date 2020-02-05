/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.settingsView;

import java.net.URL;
import java.util.ResourceBundle;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.databases.configDB.config.ConfigDB;
import de.hoppmann.databases.configDB.config.User;
import de.hoppmann.gui.modelsAndData.InputRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class ColumnSelectionViewController implements Initializable {


	@FXML private ComboBox<String> geneColCBox;
	@FXML private ComboBox<String> mafAllColCBox;
	@FXML private ComboBox<String> mafNfeColCBox;
	@FXML private ComboBox<String> mafAfrColCBox;
	@FXML private ComboBox<String> mafSasColCBox;
	@FXML private ComboBox<String> mafEasColCBox;
	@FXML private ComboBox<String> rsIdColCBox;
	@FXML private ComboBox<String> clinVarColCBox;
	@FXML private ComboBox<String> totSplicePredColCBox;
	@FXML private ComboBox<String> splice15ColCBox;
	@FXML private ComboBox<String> splice45ColCBox;
	@FXML private ComboBox<String> impactColCBox;
	@FXML private ComboBox<String> totPredColCBox;
	@FXML private ComboBox<String> numberOfDamagingPredictionsColCBox;
	@FXML private ComboBox<String> predScoreColCBox;
	@FXML private ComboBox<String> cNomenColCBox;
	@FXML private ComboBox<String> pNomenColCBox;
	@FXML private ComboBox<String> acmgColCBox;
	@FXML private ComboBox<String> adMoiColCBox;
	@FXML private ComboBox<String> arMoiColCBox;
	@FXML private ComboBox<String> xldMoiColCBox;
	@FXML private ComboBox<String> xlrMoiColCBox;
	
	
	ObservableList<String> header = FXCollections.observableArrayList();






	/**
	 * store settings in entity class
	 */

	protected void storeSettings() {

		User user = ConfigDB.getInstance().getUser();

		user.setGeneCol(geneColCBox.getValue());
		user.setMafAllCol(mafAllColCBox.getValue());
		user.setMafNfeCol(mafNfeColCBox.getValue());
		user.setMafAfrCol(mafAfrColCBox.getValue());
		user.setMafSasCol(mafSasColCBox.getValue());
		user.setMafEasCol(mafEasColCBox.getValue());
		user.setRsIdCol(rsIdColCBox.getValue());
		user.setClinVarCol(clinVarColCBox.getValue());
		user.setTotSpliceCol(totSplicePredColCBox.getValue());
		user.setSplice15Col(splice15ColCBox.getValue());
		user.setSplice45Col(splice45ColCBox.getValue());
		user.setImpactCol(impactColCBox.getValue());
		user.setTotPredCol(totPredColCBox.getValue());
		user.setNumberOfDamagingPredCol(numberOfDamagingPredictionsColCBox.getValue());
		user.setPredScoreCol(predScoreColCBox.getValue());
		user.setcNomenCol(cNomenColCBox.getValue());
		user.setpNomenCol(pNomenColCBox.getValue());
		user.setAcmgCol(acmgColCBox.getValue());
		user.setAdMoiCol(adMoiColCBox.getValue());
		user.setArMoiCol(arMoiColCBox.getValue());
		user.setXldMoiCol(xldMoiColCBox.getValue());
		user.setXlrMoiCol(xlrMoiColCBox.getValue());

	}





	
	
	
	
	

	protected void fillBoxes() {

		User user = ConfigDB.getInstance().getUser();
		// Prepare comboboxes

		if (user != null) {
			addBox(geneColCBox, user.getGeneCol());
			addBox(mafAllColCBox, user.getMafAllCol());
			addBox(mafNfeColCBox, user.getMafNfeCol());
			addBox(mafAfrColCBox, user.getMafAfrCol());
			addBox(mafSasColCBox, user.getMafSasCol());
			addBox(mafEasColCBox, user.getMafEasCol());
			addBox(rsIdColCBox, user.getRsIdCol());
			addBox(clinVarColCBox, user.getClinVarCol());
			addBox(totSplicePredColCBox, user.getTotSpliceCol());
			addBox(splice15ColCBox, user.getSplice15Col());
			addBox(splice45ColCBox, user.getSplice45Col());
			addBox(impactColCBox, user.getImpactCol());
			addBox(totPredColCBox, user.getTotPredCol());
			addBox(predScoreColCBox, user.getPredScoreCol());
			addBox(numberOfDamagingPredictionsColCBox, user.getNumberOfDamagingPredCol());
			addBox(pNomenColCBox, user.getpNomenCol());
			addBox(cNomenColCBox, user.getcNomenCol());
			addBox(acmgColCBox, user.getAcmgCol());
			addBox(adMoiColCBox, user.getAdMoiCol());
			addBox(arMoiColCBox, user.getArMoiCol());
			addBox(xldMoiColCBox, user.getXldMoiCol());
			addBox(xlrMoiColCBox, user.getXlrMoiCol());
		}

	}







	/**
	 * check if header name in config file exists
	 * if so use as column
	 * 
	 */
	private boolean checkStringList (ObservableList<String> list, String searchStr) {

		boolean check = false;

		for (String curStr : list) {
			if (curStr.trim().equals(searchStr)) {
				check = true;
			}
		}

		return check;
	}




	private void addBox(ComboBox<String> curCBox, String colName) {

		curCBox.setEditable(true);
		curCBox.getItems().addAll(header);
		curCBox.getSelectionModel().clearSelection();
		if (checkStringList(header, colName)) {
			curCBox.getSelectionModel().select(colName);
		}
		TextFields.bindAutoCompletion(curCBox.getEditor(), header);


	}
	









	public void init () {

		if (InputRepository.getInstance().getHeader() != null) {
			header = FXCollections.observableArrayList(InputRepository.getInstance().getHeader());
		}
		fillBoxes();

	}




	/**
	 * Initializes the controller class.
	 */
	@Override
	public void initialize(URL url, ResourceBundle rb) {





	}    

}
