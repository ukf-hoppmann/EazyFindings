package de.hoppmann.gui.controller.tableToDbConnection;

import java.net.URL;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.TreeSet;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.variants.VariantDB;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class OpenFromDbByGeneViewController implements Initializable{
	
	@FXML private TextArea geneArea;
	@FXML private TableView<TableData> patTable;
	@FXML private TableColumn<TableData, String> patIdCol, runNumberCol;
	@FXML private TableColumn<TableData, Boolean> selectedCol;
	
	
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
		patTable.getItems().clear();
		Set<String> geneSet = new TreeSet<String>(Arrays.asList(geneArea.getText().toUpperCase().split("\t|\n|,|;|:")));
		VariantDB varDb = DbConnectionHolder.getInstance().getVariantsDB();
		for (PatientInfo patInfo : varDb.getPatientByGeneList(new LinkedList<>(geneSet))) {
			patTable.getItems().add(new TableData(patInfo));
		}
	}
	
	
	
	
	public void init(OpenFromDbMainViewController openFromDbMainViewController) {
		this.openFromDbMainViewController = openFromDbMainViewController;
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		patTable.setEditable(true);
		patIdCol.setCellValueFactory(new PropertyValueFactory<TableData, String>("patientId"));
		runNumberCol.setCellValueFactory(new PropertyValueFactory<TableData, String>("runNumber"));
		selectedCol.setCellFactory(tc -> new CheckBoxTableCell<TableData, Boolean>());
		selectedCol.setCellValueFactory(new PropertyValueFactory<>("selected"));
		selectedCol.setEditable(true);
	}

	
	
	protected class TableData {
		private String patientId;
		private String runNumber;
		private Boolean selected;
		
		public TableData(PatientInfo patInfo) {
			patientId = patInfo.getFid() + "_" + patInfo.getIid();
			runNumber = patInfo.getRunInfos().get(patInfo.getRunInfos().size() - 1).getRunNumber();
			
		}
		
		
		public String getPatientId() {
			return patientId;
		}
		public void setPatientId(String patientId) {
			this.patientId = patientId;
		}
		public String getRunNumber() {
			return runNumber;
		}
		public void setRunNumber(String runNumber) {
			this.runNumber = runNumber;
		}
		public Boolean getSelected() {
			return selected;
		}
		public void setSelected(Boolean selected) {
			this.selected = selected;
		}
		
	}
	
	
}
