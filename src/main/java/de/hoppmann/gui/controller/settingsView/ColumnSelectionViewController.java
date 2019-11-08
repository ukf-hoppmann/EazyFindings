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
	@FXML private ComboBox<String> zygocityColCBox;
	@FXML private ComboBox<String> clinVarColCBox;
	@FXML private ComboBox<String> totSplicePredColCBox;
	@FXML private ComboBox<String> splice15ColCBox;
	@FXML private ComboBox<String> splice45ColCBox;
	@FXML private ComboBox<String> impactColCBox;
	@FXML private ComboBox<String> totPredColCBox;
	@FXML private ComboBox<String> predScoreColCBox;

	
	
	
	
	
	
	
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
		user.setZygocityCol(zygocityColCBox.getValue());
		user.setClinVarCol(clinVarColCBox.getValue());
		user.setTotSpliceCol(totSplicePredColCBox.getValue());
		user.setSplice15Col(splice15ColCBox.getValue());
		user.setSplice45Col(splice45ColCBox.getValue());
		user.setImpactCol(impactColCBox.getValue());
		user.setTotPredCol(totPredColCBox.getValue());
		user.setPredScoreCol(predScoreColCBox.getValue());
		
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
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public void init (InputRepository inputRepo) {
		
		ObservableList<String> header = FXCollections.observableArrayList();
		if (inputRepo != null) {header = FXCollections.observableArrayList(inputRepo.getHeader());}
		User user = ConfigDB.getInstance().getUser();
		
		
		
		
		
		
		// Prepare comboboxes
		
		// gene
		geneColCBox.setEditable(true);
		geneColCBox.getItems().addAll(header);
		if (checkStringList(header, user.getGeneCol())) {
			geneColCBox.getSelectionModel().select(user.getGeneCol());
		}
		TextFields.bindAutoCompletion(geneColCBox.getEditor(), header);
		
		
		
		// MAF All
		mafAllColCBox.setEditable(true);
		mafAllColCBox.getItems().addAll(header);
		if (checkStringList(header, user.getMafAllCol())) {
			mafAllColCBox.getSelectionModel().select(user.getMafAllCol());
		}
		TextFields.bindAutoCompletion(mafAllColCBox.getEditor(), header);
		
		
		
		// MAF NFE
		mafNfeColCBox.setEditable(true);
		mafNfeColCBox.getItems().addAll(header);
		if (checkStringList(header, user.getMafNfeCol())) {
			mafNfeColCBox.getSelectionModel().select(user.getMafNfeCol());
		}
		TextFields.bindAutoCompletion(mafNfeColCBox.getEditor(), header);
		
		
		
		// MAF AFR
		mafAfrColCBox.setEditable(true);
		mafAfrColCBox.getItems().addAll(header);
		if (checkStringList(header, user.getMafAfrCol())) {
			mafAfrColCBox.getSelectionModel().select(user.getMafAfrCol());
		}
		TextFields.bindAutoCompletion(mafAfrColCBox.getEditor(), header);
		
		
		
		// MAF SAS
		mafSasColCBox.setEditable(true);
		mafSasColCBox.getItems().addAll(header);
		if (checkStringList(header, user.getMafSasCol())) {
			mafSasColCBox.getSelectionModel().select(user.getMafSasCol());
		}
		TextFields.bindAutoCompletion(mafSasColCBox.getEditor(), header);
		
		
		
		// MAF EAS
		mafEasColCBox.setEditable(true);
		mafEasColCBox.getItems().addAll(header);
		if (checkStringList(header, user.getMafEasCol())) {
			mafEasColCBox.getSelectionModel().select(user.getMafEasCol());
		}
		TextFields.bindAutoCompletion(mafEasColCBox.getEditor(), header);
		
		
		
		// zygocity
		zygocityColCBox.setEditable(true);
		zygocityColCBox.getItems().addAll(header);
		if (checkStringList(header, user.getZygocityCol())) {
			zygocityColCBox.getSelectionModel().select(user.getZygocityCol());
		}
		TextFields.bindAutoCompletion(zygocityColCBox.getEditor(), header);
		
		
		
		// ClinVar
		clinVarColCBox.setEditable(true);
		clinVarColCBox.getItems().addAll(header);
		if (checkStringList(header, user.getClinVarCol())) {
			clinVarColCBox.getSelectionModel().select(user.getClinVarCol());
		}
		TextFields.bindAutoCompletion(clinVarColCBox.getEditor(), header);
		
		
		
		// Total number of splice predictors
		totSplicePredColCBox.setEditable(true);
		totSplicePredColCBox.getItems().addAll(header);
		if (checkStringList(header, user.getTotSpliceCol())) {
			totSplicePredColCBox.getSelectionModel().select(user.getTotSpliceCol());
		}
		TextFields.bindAutoCompletion(totSplicePredColCBox.getEditor(), header);
		
		
		
		// splice 15 predictions
		splice15ColCBox.setEditable(true);
		splice15ColCBox.getItems().addAll(header);
		if (checkStringList(header, user.getSplice15Col())) {
			splice15ColCBox.getSelectionModel().select(user.getSplice15Col());
		}
		TextFields.bindAutoCompletion(splice15ColCBox.getEditor(), header);
		
		
		
		// Slice 45 predictions
		splice45ColCBox.setEditable(true);
		splice45ColCBox.getItems().addAll(header);
		if (checkStringList(header, user.getSplice45Col())) {
			splice45ColCBox.getSelectionModel().select(user.getSplice45Col());
		}
		TextFields.bindAutoCompletion(splice45ColCBox.getEditor(), header);
		
		
		
		// impact 
		impactColCBox.setEditable(true);
		impactColCBox.getItems().addAll(header);
		if (checkStringList(header, user.getImpactCol())) {
			impactColCBox.getSelectionModel().select(user.getImpactCol());
		}
		TextFields.bindAutoCompletion(impactColCBox.getEditor(), header);
		
		
		
		// Total number of protein impact prediction tools
		totPredColCBox.setEditable(true);
		totPredColCBox.getItems().addAll(header);
		if (checkStringList(header, user.getTotPredCol())) {
			totPredColCBox.getSelectionModel().select(user.getTotPredCol());
		}
		TextFields.bindAutoCompletion(totPredColCBox.getEditor(), header);
		
		
		
		// Prediction Score
		predScoreColCBox.setEditable(true);
		predScoreColCBox.getItems().addAll(header);
		if (checkStringList(header, user.getPredScoreCol())) {
			predScoreColCBox.getSelectionModel().select(user.getPredScoreCol());
		}
		TextFields.bindAutoCompletion(predScoreColCBox.getEditor(), header);
		
		
		
		
	}
	
	
	
	
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    }    
    
}
