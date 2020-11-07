package de.hoppmann.gui.controller.mainView;

import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

import javax.jws.soap.SOAPBinding;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import de.hoppmann.gui.modelsAndData.InputRepository;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

@SuppressWarnings("rawtypes")
public class AddToDbController implements Initializable {
	
	@FXML Button cancelButton;
	@FXML TableView<Object> tableView;
	@FXML TableColumn patIdInputCol, patIdDbCol,  runNumberCol, addToDbCol;
	
	private ObservableList<AddToDbTableData> tableDataList = FXCollections.observableArrayList();
	
	
	
	@FXML
	private void cancelButtonAction (ActionEvent event) {
		Stage stage = (Stage) cancelButton.getScene().getWindow();
    	stage.close();
	}
	
	
	
	
	
	@FXML
	private void addToDbButtonAction () {
		
		
		
	}
	
	
	
	
	
	private void prepareTable () {
		
		Map<String, List<String>> patIdRunNumberMap = new HashMap<String, List<String>>();
		List<PatientInfo> patInfoList = DbConnectionHolder.getInstance().getSeqManagerDB().getPatientInfoList();
		for (PatientInfo curPat : patInfoList) {
			List<RunInfo> runInfoList = DbConnectionHolder.getInstance().getSeqManagerDB().getRunInfoList(curPat);
			String patId = curPat.getFid() + "_" + curPat.getIid();
			patIdRunNumberMap.put(patId, new LinkedList<String>());
			for (RunInfo curRun : runInfoList) {
				patIdRunNumberMap.get(patId).add(curRun.getRunNumber());
			}
		}
		
		List<String> patIdList = new LinkedList<String>(patIdRunNumberMap.keySet());
		Collections.sort(patIdList);
		
		for (String patId : InputRepository.getInstance().getPatIds()) {

			AddToDbTableData tableData = new AddToDbTableData(patIdRunNumberMap, patId);
			tableData.newPatIdInInput();
			tableData.preparePatIdInDb(patIdList);
			tableData.prepareRunNumberCBox(patId);
			tableData.checkConfirmAddBox();
			
			tableDataList.add(tableData);
		}
		
		tableView.getItems().clear();
		tableView.getItems().addAll(tableDataList);
		
		
	}
	
	
	
	
	
	public void init () {
		prepareTable();
	}
	
	
	
	
	
	
	
	
	
	protected class AddToDbTableData {
		
		private TextField patIdInInputField;
		private ComboBox<String> patIdinDbCBox = new ComboBox<String>();
		private ComboBox<String> runNumberCBox = new ComboBox<String>();
		private CheckBox confirmAddBox = new CheckBox();
	
		private Map<String, List<String>> patIdToRunNumberMap;
		private String patId;
		
		
		
		public AddToDbTableData(Map<String, List<String>> patIdToRunNumberMap, String patId) {
			this.patIdToRunNumberMap = patIdToRunNumberMap;
			this.patId = patId;
		}
		
		
		
		protected void newPatIdInInput () {
			patIdInInputField = new TextField(patId);
			patIdInInputField.setEditable(false);
			patIdInInputField.prefWidthProperty().bind(tableView.widthProperty().divide(4));
		}

		
		
		
		protected void preparePatIdInDb (List<String> allPatIds) {
			patIdinDbCBox.getItems().addAll(allPatIds);
			if (allPatIds.contains(patId)) {
				patIdinDbCBox.getSelectionModel().select(patId);
			}
			patIdinDbCBox.setEditable(false);
			patIdinDbCBox.prefWidthProperty().bind(tableView.widthProperty().divide(4));

			patIdinDbCBox.valueProperty().addListener(new ChangeListener<String>() {
				@Override
				public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
					if (newValue != null && newValue  != "") {
						patId = newValue;
						prepareRunNumberCBox(newValue);
						checkConfirmAddBox();
					}
				}
			});
		}
		
		
		
		protected void checkConfirmAddBox () {
			
			if (patIdinDbCBox.getValue() != null && runNumberCBox.getValue() != null) {
				confirmAddBox.setSelected(true);
			} else {
				confirmAddBox.setSelected(false);
			}
			
		}
		
		
		
		
		
		protected void prepareRunNumberCBox (String patId) {
			
			runNumberCBox.getItems().clear();
			List<String> runList = patIdToRunNumberMap.get(patId);
			if (runList != null && runList.size() > 0) {
				Collections.sort(runList);
				runNumberCBox.getItems().addAll(runList);
				runNumberCBox.getSelectionModel().selectLast();
			}
			runNumberCBox.setEditable(false);
			runNumberCBox.prefWidthProperty().bind(tableView.widthProperty().divide(4));
		}
		
		
		
		public TextField getPatIdInInputField() {
			return patIdInInputField;
		}

		public void setPatIdInInputField(TextField patIdInInputField) {
			this.patIdInInputField = patIdInInputField;
		}

		public ComboBox<String> getPatIdinDbCBox() {
			return patIdinDbCBox;
		}

		public void setPatIdinDbCBox(ComboBox<String> patIdinDbCBox) {
			this.patIdinDbCBox = patIdinDbCBox;
		}

		public ComboBox<String> getRunNumberCBox() {
			return runNumberCBox;
		}

		public void setRunNumberCBox(ComboBox<String> runNumberCBox) {
			this.runNumberCBox = runNumberCBox;
		}

		public CheckBox getConfirmAddBox() {
			return confirmAddBox;
		}

		public void setConfirmAddBox(CheckBox confirmAddBox) {
			this.confirmAddBox = confirmAddBox;
		}
		
		
	}







	@SuppressWarnings("unchecked")
	@Override
	public void initialize(URL location, ResourceBundle resources) {

		patIdInputCol.setCellValueFactory(new PropertyValueFactory<AddToDbTableData, String>("patIdInInputField"));
		patIdDbCol.setCellValueFactory(new PropertyValueFactory<AddToDbTableData, String>("patIdinDbCBox"));
		runNumberCol.setCellValueFactory(new PropertyValueFactory<AddToDbTableData, String>("runNumberCBox"));
		addToDbCol.setCellValueFactory(new PropertyValueFactory<AddToDbTableData, Boolean>("confirmAddBox"));
		
		tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
		
	}

		
	
	
	
	
}
