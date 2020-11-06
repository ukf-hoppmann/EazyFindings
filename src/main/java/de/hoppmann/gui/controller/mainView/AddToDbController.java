package de.hoppmann.gui.controller.mainView;

import java.net.URL;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

import org.controlsfx.control.textfield.TextFields;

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
	@FXML TableColumn patIdInputCol, patIdDbCol,  runNumberCol;
	
	private ObservableList<AddToDbTableData> tableDataList = FXCollections.observableArrayList();
	private List<String> allPatIds;
	
	
	
	@FXML
	private void cancelButtonAction (ActionEvent event) {
		Stage stage = (Stage) cancelButton.getScene().getWindow();
    	stage.close();
	}
	
	
	
	
	
	
	
	private void prepareTable () {
		
		
		Map<String, PatientInfo> patInfoMap = DbConnectionHolder.getSeqManagerDB().getAllPatIds();
		allPatIds = new LinkedList<String>(patInfoMap.keySet());
		Collections.sort(allPatIds);
		
		for (String patId : InputRepository.getInstance().getPatIds()) {

			AddToDbTableData tableData = new AddToDbTableData(patInfoMap, patId);
			tableData.newRunNumberCBox();
			tableData.newPatIdInDb(allPatIds);
			tableData.newPatIdInInput();
			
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
		private ComboBox<String> patIdinDbCBox;
		private ComboBox<String> runNumberCBox;
	
		private Map<String, PatientInfo> patInfoMap;
		private String patId;
		
		
		
		public AddToDbTableData(Map<String, PatientInfo> patInfoMap, String patId) {
			this.patInfoMap = patInfoMap;
			this.patId = patId;
		}
		
		
		
		protected void newPatIdInInput () {
			patIdInInputField = new TextField(patId);
			patIdInInputField.setEditable(false);
		}

		
		
		
		protected void newPatIdInDb (List<String> allPatIds) {
			patIdinDbCBox = new ComboBox<String>();
			patIdinDbCBox.getItems().addAll(allPatIds);
			if (allPatIds.contains(patId)) {
				patIdinDbCBox.getSelectionModel().select(patId);
			}
			patIdinDbCBox.setEditable(true);
			TextFields.bindAutoCompletion(patIdinDbCBox.getEditor(), allPatIds);

			patIdinDbCBox.valueProperty().addListener(new ChangeListener<String>() {
				@Override
				public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
					if (newValue != null && newValue  != "") {
						patId = newValue;
						newRunNumberCBox();
					}
				}
			});
		}
		
		
		
		
		protected void newRunNumberCBox () {
			
			List<String> possibleRunNumbers = new LinkedList<String>();
			for (RunInfo curRun : DbConnectionHolder.getSeqManagerDB().getRunInfoList(patInfoMap.get(patId))) {
				possibleRunNumbers.add(curRun.getRunNumber());
			}

			
			runNumberCBox = new ComboBox<String>();
			runNumberCBox.getItems().clear();
			runNumberCBox.getItems().addAll(possibleRunNumbers);
			runNumberCBox.getSelectionModel().selectLast();
			runNumberCBox.setEditable(true);
			TextFields.bindAutoCompletion(runNumberCBox.getEditor(), possibleRunNumbers);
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
	}







	@SuppressWarnings("unchecked")
	@Override
	public void initialize(URL location, ResourceBundle resources) {

		patIdInputCol.setCellValueFactory(new PropertyValueFactory<AddToDbTableData, String>("patIdInInputField"));
		patIdDbCol.setCellValueFactory(new PropertyValueFactory<AddToDbTableData, String>("patIdinDbCBox"));
		runNumberCol.setCellValueFactory(new PropertyValueFactory<AddToDbTableData, String>("runNumberCBox"));
		
		tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
		
	}

		
	
	
	
	
}
