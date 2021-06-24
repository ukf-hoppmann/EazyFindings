package de.hoppmann.gui.controller.tableToDbConnection;

import java.net.URL;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import de.hoppmann.databases.dataDB.seqManager.SeqManagerDB;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.util.Callback;

public class AddMissingPatientsViewController implements Initializable {

	@FXML TableView<AddMissingPatientsData> tableView;
	@FXML private TableColumn<AddMissingPatientsData, String> inputIdCol;
	@FXML private TableColumn<AddMissingPatientsData, String> fidCol;
	@FXML private TableColumn<AddMissingPatientsData, String> iidCol;
	@FXML private TableColumn<AddMissingPatientsData, Boolean> addToDbCol;
	@FXML private TextField addRunNumberField;
	private ObservableList<AddMissingPatientsData> tableData = FXCollections.observableArrayList();




	@FXML
	private void addButtonAction () {
		if (addRunNumberField.getText() == null || addRunNumberField.getText().equals(""))
			return;

		SeqManagerDB seqDb = DbConnectionHolder.getInstance().getSeqManagerDB();
		for (AddMissingPatientsData curData : tableData) {
			if (curData.getAddToDb()) {
				PatientInfo patInfo = seqDb.getPatInfoByPatId(curData.getFid(), curData.getIid());
				if ( patInfo == null) {
					patInfo = new PatientInfo();
					patInfo.setFid(curData.getFid());
					patInfo.setIid(curData.getIid());
				}
				
				RunInfo runInfo = new RunInfo();
				runInfo.setPatientInfo(patInfo);
				runInfo.setRunNumber(addRunNumberField.getText());
				
				seqDb.persist(patInfo);
				seqDb.persist(patInfo, runInfo);
			}
		}

		cancelButtonAction();

	}


	@FXML
	private void cancelButtonAction () {
		Stage stage = (Stage) tableView.getScene().getWindow();
		stage.close();
	}



	private void addRow (String inputId) {
		List<String> idSplit = Arrays.asList(inputId.split("_"));
		AddMissingPatientsData newPat = new AddMissingPatientsData();

		newPat.setInputId(inputId);
		newPat.setIid(idSplit.get(idSplit.size() - 1));
		List<String> fidList = new LinkedList<>(); 
		for (int i = 0 ; i < idSplit.size() -1 ; i++) {fidList.add(idSplit.get(i));}
		newPat.setFid(String.join("_", fidList));

		tableData.add(newPat);
	}



	public void init (List<AddToDbPrepareColumns> missingPatList) {
		for (AddToDbPrepareColumns curRow : missingPatList) {
			addRow(curRow.getPatIdInInputField().getText());
		}
		tableView.getItems().addAll(tableData);
	}


	@Override
	public void initialize(URL location, ResourceBundle resources) {

		inputIdCol.setCellValueFactory(cellValue -> new ReadOnlyStringWrapper(cellValue.getValue().getInputId()));

		fidCol.setCellValueFactory(new PropertyValueFactory<AddMissingPatientsData, String>("fid"));
		iidCol.setCellValueFactory(new PropertyValueFactory<>("iid"));

		addToDbCol.setCellFactory(cell -> new CheckBoxTableCell<>());
		addToDbCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<AddMissingPatientsData,Boolean>, ObservableValue<Boolean>>() {
			@Override
			public ObservableValue<Boolean> call(CellDataFeatures<AddMissingPatientsData, Boolean> param) {
				AddMissingPatientsData data  = param.getValue();
				SimpleBooleanProperty boolProp = new SimpleBooleanProperty(data.addToDb);

				boolProp.addListener(new ChangeListener<Boolean>() {
					@Override
					public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue,
							Boolean newValue) {
						data.setAddToDb(newValue);
					}
				});

				return boolProp;
			}
		});


	}






	protected static class AddMissingPatientsData {

		private String inputId;
		private String fid;
		private String iid;
		private Boolean addToDb = true;
		public String getInputId() {
			return inputId;
		}
		public void setInputId(String inputId) {
			this.inputId = inputId;
		}
		public String getFid() {
			return fid;
		}
		public void setFid(String fid) {
			this.fid = fid;
		}
		public String getIid() {
			return iid;
		}
		public void setIid(String iid) {
			this.iid = iid;
		}
		public Boolean getAddToDb() {
			return addToDb;
		}
		public void setAddToDb(Boolean addToDb) {
			this.addToDb = addToDb;
		}

	}
}
