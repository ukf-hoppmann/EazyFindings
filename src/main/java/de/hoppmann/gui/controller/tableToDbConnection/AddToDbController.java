package de.hoppmann.gui.controller.tableToDbConnection;

import java.net.URL;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.addRetrieveVariantDB.AddRetrivePatientVariants;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import de.hoppmann.gui.modelsAndData.InputRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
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
	
	
	private ObservableList<AddToDbPrepareColumns> tableColumnList = FXCollections.observableArrayList();
	
	
	
	@FXML
	private void cancelButtonAction (ActionEvent event) {
		Stage stage = (Stage) cancelButton.getScene().getWindow();
    	stage.close();
	}
	
	
	
	
	
	@FXML
	private void addToDbButtonAction () {
		List<AddToDbTableData> tableDataList = new LinkedList<AddToDbTableData>();
		for (AddToDbPrepareColumns curCol : tableColumnList) {
			if (curCol.getTableData().getAddToDb()) {
				curCol.getTableData().setPatIdInDb(curCol.getPatIdInDbBox().getValue());
				tableDataList.add(curCol.getTableData());
			}
		}
		
		
		
		new AddRetrivePatientVariants().addVariants(tableDataList);;
		
	}
	
	
	
	
	private void prepareTable () {
		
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
		
	}
	
	
	
	
	
	
	



	public void init () {
		prepareTable();
	}
	
	
	
	

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		patIdInputCol.setCellValueFactory(new PropertyValueFactory<AddToDbPrepareColumns, String>("patIdInInputField"));
		patIdDbCol.setCellValueFactory(new PropertyValueFactory<AddToDbPrepareColumns, String>("patIdInDbBox"));
		runNumberCol.setCellValueFactory(new PropertyValueFactory<AddToDbPrepareColumns, String>("runNumberBox"));
		addToDbCol.setCellValueFactory(new PropertyValueFactory<AddToDbPrepareColumns, Boolean>("addToDbBox"));
		tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
	}

		
	
	
	
	
}
