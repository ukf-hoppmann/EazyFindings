package de.hoppmann.gui.controller.tableToDbConnection;

import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.addRetrieveVariantDB.AddOrRetrivePatientVariants;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import de.hoppmann.databases.dataDB.seqManager.SeqManagerDB;
import de.hoppmann.gui.modelsAndData.InputRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class AddToDbController implements Initializable {

	@FXML Button cancelButton;
	@FXML TableView<AddToDbPrepareColumns> tableView;
	@FXML TableColumn<AddToDbPrepareColumns, String> patIdInputCol;
	@FXML TableColumn<AddToDbPrepareColumns, String> patIdDbCol;
	@FXML TableColumn<AddToDbPrepareColumns, String> runNumberCol;
	@FXML TableColumn<AddToDbPrepareColumns, Boolean> addToDbCol;
	@FXML TableColumn<AddToDbPrepareColumns, Void> newPatCol;
	@FXML Button addNewPatientsButton;
	
	

	private ObservableList<AddToDbPrepareColumns> tableColumnList = FXCollections.observableArrayList();
	private boolean okButtonPressed = false;
	private List<AddToDbPrepareColumns> patientsToAdd = new LinkedList<>();


	
	@FXML
	private void addNewPatientsButtonAction () {
		
		FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/tableToDbConnection/AddMissingPatientsView.fxml"));
		
		try {
			Parent root = loader.load();
			Stage stage = new Stage();
			stage.setTitle("Add missing patients");
			stage.setScene(new Scene(root));
			
			AddMissingPatientsViewController addMissingPatientsViewController = loader.getController();
			addMissingPatientsViewController.init(patientsToAdd);
			stage.showAndWait();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		prepareTable();
		
	}
	
	
	
	

	@FXML
	private void cancelButtonAction () {
		Stage stage = (Stage) cancelButton.getScene().getWindow();
		stage.close();
	}





	@FXML
	private void addToDbButtonAction () {
		okButtonPressed = true;
		List<AddToDbTableData> tableDataList = new LinkedList<AddToDbTableData>();
		for (AddToDbPrepareColumns curCol : tableColumnList) {
			if (curCol.getTableData().getAddToDb()) {
				curCol.getTableData().setPatIdInDb(curCol.getPatIdInDbField().getText());
				tableDataList.add(curCol.getTableData());
			}
		}
		try {
			new AddOrRetrivePatientVariants().addNewVariants(tableDataList);
		} catch (Exception e) {
			
			e.printStackTrace();
			Alert alert = new Alert(AlertType.ERROR);
			alert.setHeaderText(null);
			alert.setContentText("An error accured. Could not add to DB. Check if nesseccary columns are available.");
			alert.showAndWait();
		}
		
		cancelButtonAction();

	}




	private void prepareTable () {
		
		tableColumnList.clear();
		Map<PatientInfo, List<RunInfo>> patInfoRunInfoMap = new HashMap<PatientInfo, List<RunInfo>>();
		Map<String, PatientInfo> patIdsPatInfoMap = new HashMap<String, PatientInfo>();


		List<PatientInfo> patInfoList = DbConnectionHolder.getInstance().getSeqManagerDB().getPatientInfoList();
		for (PatientInfo curPat : patInfoList) {
			patIdsPatInfoMap.put(curPat.getFid() + "_" + curPat.getIid(), curPat);
			List<RunInfo> runInfoList = DbConnectionHolder.getInstance().getSeqManagerDB().getRunInfoList(curPat);
			patInfoRunInfoMap.put(curPat, new LinkedList<RunInfo>());
			for (RunInfo curRun : runInfoList) {
				patInfoRunInfoMap.get(curPat).add(curRun);
			}
		}


		for (String curPatId : InputRepository.getInstance().getPatIds()) {

			AddToDbTableData tableData = new AddToDbTableData();
			tableData.setPatIdInTable(curPatId);
			tableData.setPatIdPatInfoMap(patIdsPatInfoMap);
			tableData.setPatInfoRunInfoMap(patInfoRunInfoMap);

			AddToDbPrepareColumns prepareColumns = new AddToDbPrepareColumns(tableData, tableView);

			tableColumnList.add(prepareColumns);
		}

		tableView.getItems().clear();
		tableView.getItems().addAll(tableColumnList);
		patientsToAdd.clear();
		boolean allAvailable = true;
		for (AddToDbPrepareColumns curCol : tableColumnList) {
			if (curCol.getPatIdInDbField().getText() == null || curCol.getRunNumberBox().getValue() == null) {
				allAvailable = false;
				patientsToAdd.add(curCol);
			}
		}
		
		if (!allAvailable)
			addNewPatientsButton.setVisible(true);
		else
			addNewPatientsButton.setVisible(false);

	}


	




	public void init () {
		prepareTable();
	}

	public boolean isOkButtonPressed() {
		return okButtonPressed;
	}



	@Override
	public void initialize(URL location, ResourceBundle resources) {
		patIdInputCol.setCellValueFactory(new PropertyValueFactory<AddToDbPrepareColumns, String>("patIdInInputField"));
		patIdInputCol.setEditable(false);
		patIdDbCol.setCellValueFactory(new PropertyValueFactory<AddToDbPrepareColumns, String>("patIdInDbField"));
		patIdDbCol.setEditable(false);
		runNumberCol.setCellValueFactory(new PropertyValueFactory<AddToDbPrepareColumns, String>("runNumberBox"));
		addToDbCol.setCellValueFactory(new PropertyValueFactory<AddToDbPrepareColumns, Boolean>("addToDbBox"));
		tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
