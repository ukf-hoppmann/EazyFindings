package de.hoppmann.gui.controller.tableToDbConnection;

import java.net.URL;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.TreeSet;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.addRetrieveVariantDB.AddOrRetrivePatientVariants;
import de.hoppmann.databases.addRetrieveVariantDB.ILoadInformation;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import de.hoppmann.databases.dataDB.variants.VariantDB;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.util.Callback;

public class OpenFromDbByGeneViewController implements Initializable{
	
	@FXML private TextArea geneArea;
	@FXML private TableView<TableData> patTable;
	@FXML private TableColumn<TableData, String> patIdCol, runNumberCol;
	@FXML private TableColumn<TableData, Boolean> selectedCol;
	
	
	private OpenFromDbMainViewController openFromDbMainViewController;
	private ObservableList<TableData> tableDataList = FXCollections.observableArrayList();
	
	
	
	@FXML
	private void okButtonAction() {
		List<ILoadInformation> patToLoadList = new LinkedList<>();
		for (TableData curRow : patTable.getItems()) {
			if (curRow != null && curRow.getSelected())
				patToLoadList.add(curRow);
		}
		if (patToLoadList.size() > 0)
			new AddOrRetrivePatientVariants().retriveVariants(patToLoadList);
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
		tableDataList.clear();
		for (PatientInfo patInfo : varDb.getPatientByGeneList(new LinkedList<>(geneSet))) {
			tableDataList.add(new TableData(patInfo, geneSet));
		}
		
		patTable.getItems().clear();
		patTable.getItems().addAll(tableDataList);
	}
	
	
	
	
	
	
	
	public void init(OpenFromDbMainViewController openFromDbMainViewController) {
		this.openFromDbMainViewController = openFromDbMainViewController;
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		patTable.setEditable(true);
		patIdCol.setCellValueFactory(new PropertyValueFactory<TableData, String>("patId"));
		runNumberCol.setCellValueFactory(new PropertyValueFactory<TableData, String>("runNumber"));
		selectedCol.setCellFactory(cell -> new CheckBoxTableCell<>());
		selectedCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<TableData,Boolean>, ObservableValue<Boolean>>() {
			
			@Override
			public ObservableValue<Boolean> call(CellDataFeatures<TableData, Boolean> param) {
				TableData data = param.getValue();
				SimpleBooleanProperty boolProp = new SimpleBooleanProperty(data.selected);
				boolProp.addListener(new ChangeListener<Boolean>() {
				@Override
					public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue,
							Boolean newValue) {
						data.setSelected(newValue);
					}	
				});
				
				return boolProp;
			}
		});
		
		
	}

	
	
	protected class TableData implements ILoadInformation{
		private Boolean selected = true;
		private PatientInfo patInfo;
		private RunInfo runinfo;
		private Set<String> geneSet;
		
		public TableData(PatientInfo patInfo, Set<String> geneSet) {
			this.patInfo = patInfo;
			this.runinfo = patInfo.getRunInfos().get(patInfo.getRunInfos().size() - 1);
			this.geneSet = geneSet;
		}
		
		
		public String getRunNumber() {
			return runinfo.getRunNumber();
		}
		public Boolean getSelected() {
			return selected;
		}
		public void setSelected(Boolean selected) {
			this.selected = selected;
		}
		public PatientInfo getPatInfo() {
			return patInfo;
		}
		public RunInfo getRunInfo() {
			return runinfo;
		}
		public Double getMafFilter() {
			return 1.0;
		}
		public String getImpact() {
			return "LOW";
		}
		public String getPatId() {
			return patInfo.getFid() + "_" + patInfo.getIid();
		}
		public Set<String> getGeneSet() {
			return geneSet;
		}
		public void setGeneSet(Set<String> geneSet) {
			this.geneSet = geneSet;
		}
		
		
		
	}
	
	
}
