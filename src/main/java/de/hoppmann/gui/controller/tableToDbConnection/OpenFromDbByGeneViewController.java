package de.hoppmann.gui.controller.tableToDbConnection;

import java.net.URL;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.TreeSet;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.variants.VariantDB;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

public class OpenFromDbByGeneViewController implements Initializable{
	
	@FXML private TextArea geneArea;
	
	private OpenFromDbMainViewController openFromDbMainViewController;
	
	
	
	@FXML
	private void okButtonAction() {
		openFromDbMainViewController.setOkButtonPressed(true);
		cancelButtonAction();
	}
	
	
	
	@FXML
	private void cancelButtonAction() {
		Stage stage = (Stage) geneArea.getScene().getWindow();
		stage.close();
	}
	
	
	
	@FXML
	private void searchPatientsButtonAction() {
		Set<String> geneSet = new TreeSet<String>(Arrays.asList(geneArea.getText().toUpperCase().split("\t|\n|,|;|:")));
		VariantDB varDb = DbConnectionHolder.getInstance().getVariantsDB();
		List<PatientInfo> patInfoList = varDb.getPatientByGeneList(new LinkedList<>(geneSet));
				
		patInfoList.stream().forEach(pat -> System.out.println(pat.getFid()));
	}
	
	
	
	public void init(OpenFromDbMainViewController openFromDbMainViewController) {
		this.openFromDbMainViewController = openFromDbMainViewController;
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {
	}

}
