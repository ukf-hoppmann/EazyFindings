package de.hoppmann.gui.controller.tableToDbConnection;

import java.net.URL;
import java.util.Arrays;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.TreeSet;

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
		
		Set<String> geneSet = new TreeSet<String>(Arrays.asList(geneArea.getText().split("\t|\n|,|;|:")));
		geneSet.stream().forEach(c -> System.out.println(c));
	}
	
	
	
	public void init(OpenFromDbMainViewController openFromDbMainViewController) {
		this.openFromDbMainViewController = openFromDbMainViewController;
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {
	}

}
