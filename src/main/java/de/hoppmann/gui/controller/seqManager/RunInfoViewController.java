package de.hoppmann.gui.controller.seqManager;

import java.net.URL;
import java.time.LocalDate;
import java.util.Optional;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import de.hoppmann.databases.dataDB.variants.VariantDB;
import de.hoppmann.generalOprations.CheckValues;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

public class RunInfoViewController implements Initializable{

    @FXML private TableView<RunInfo> runInfoTable = new TableView<>();
    @FXML private TableColumn<RunInfo, String> sequencerCol;
    @FXML private TableColumn<RunInfo, String> runNumberCol;
    @FXML private TableColumn<RunInfo, String> barcode1Col;
    @FXML private TableColumn<RunInfo, String> barcode1FieldCol;
    @FXML private TableColumn<RunInfo, String> barcode2Col;
    @FXML private TableColumn<RunInfo, String> barcode2FieldCol;
    @FXML private TableColumn<RunInfo, String> chemistryCol;
    @FXML private TableColumn<RunInfo, LocalDate> runDateCol;
    @FXML private TableColumn<RunInfo, String> runNotesCol;
    @FXML private Button removeVariantsButton;

	private RunInfoEntryMaskController runInfoEntryMaskController;
	private FilterInfoViewController filterInfoViewController;
	private GeneInfoViewController geneInfoViewController;
	private PatientInfo patInfo;
	private RunInfo runInfo;
	

	
	
	
	
	
	@FXML
	private void incidentalFindingsButtonAction() {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/seqManager/IncidentalFindingsTableView.fxml"));
			Parent root = loader.load();
			Stage stage = new Stage();
			stage.setScene(new Scene(root));
			
			IncidentalFindingsTableViewController incidentalFindingsTableViewController = loader.getController();
			incidentalFindingsTableViewController.init(runInfo);
			stage.showAndWait();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	
	@FXML
	private void removeVariantsButtonAction () {
		if (runInfo == null) {return;}
		
		
		Alert alert = new Alert(AlertType.CONFIRMATION);
		alert.setTitle("Remove Variants?");
		alert.setHeaderText(null);
		alert.setContentText("Remove all variants from " + runInfo.getPatientInfo().getFid() + "_" + runInfo.getPatientInfo().getIid() + " for Run " + runInfo.getRunNumber() + "?");
		Optional<ButtonType> result = alert.showAndWait();
		
		if (result.get() == ButtonType.OK) {
			VariantDB varDb = DbConnectionHolder.getInstance().getVariantsDB();
			int delCount = varDb.removeVarByPatientAndRun(runInfo.getPatientInfo(), runInfo);
			
			Alert info = new Alert(AlertType.INFORMATION);
			info.setTitle("Variants removed");
			info.setHeaderText(null);
			info.setContentText(delCount + " variants removed");
			info.showAndWait();

			refreshTable();
		}
		
	}
	
	
	
	
	
	@FXML
	private void removeButtonAction(ActionEvent event) {
		if (runInfo == null) {
			return;
		}
		
		if (!DbConnectionHolder.getInstance().getConfigDB().getUser().getAdmin()) {
			Alert alert = new Alert(AlertType.WARNING);
			alert.setTitle("WARNING");
			alert.setHeaderText(null);
			alert.setContentText("This action can be done by admin only.");
			alert.showAndWait();
			return;
		}
		
		Alert alert = new Alert(AlertType.CONFIRMATION);
		alert.setTitle("Remove Entry?");
		alert.setHeaderText(null);
		alert.setContentText("Remove Run" + runInfo.getRunNumber() + " from run table?\nThis will also delete all related variants from the table.");
		Optional<ButtonType> result = alert.showAndWait();
		
		if (result.get() == ButtonType.OK) {
			DbConnectionHolder.getInstance().getSeqManagerDB().remove(patInfo, runInfo);
			refreshTable();
		}		
	}
	
	
	
	@FXML
	private void editButtonAction(ActionEvent event) {
		if (runInfo != null) {
			openEntryMask(false);
		}
		refreshTable();
	}
	
	
	@FXML
	private void newButtonAction(ActionEvent event) {
		openEntryMask(true);
		refreshTable();
	}
	
	
	
	private void openEntryMask (Boolean newRun) {
		if (patInfo == null) {
			return;
		}
		
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/seqManager/RunInfoEntryMaskView.fxml"));
			Parent root = loader.load();
			
			Stage stage = new Stage();
			stage.setScene(new Scene(root));
			
			runInfoEntryMaskController = loader.getController();
			if (newRun) {
				stage.setTitle("Create new run");
				runInfoEntryMaskController.init(patInfo, new RunInfo(), false);
			} else {
				stage.setTitle("Edit run");
				runInfoEntryMaskController.init(patInfo, runInfo, false);
			}
			stage.showAndWait();
			
			if (runInfoEntryMaskController.getRunInfo() != null) {
				runInfo = runInfoEntryMaskController.getRunInfo();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	
	
	
	public void clearTable() {
		runInfoTable.getItems().clear();
		runInfo = null;
	}
	
	
	
	private void refreshTable() {
		
		runInfoTable.getItems().clear();
		runInfoTable.getItems().addAll(DbConnectionHolder.getInstance().getSeqManagerDB().getRunInfoList(patInfo));
		if (runInfoTable.getItems().size() == 0) {
			runInfo = null;
		}
		
		
		RunInfo runInfoOld = runInfo;
		if (runInfoTable.getItems() != null && runInfoOld != null) {
			for (RunInfo curRunInfo : runInfoTable.getItems()){
				if (curRunInfo.getRunInfoId().equals(runInfoOld.getRunInfoId())) {
					runInfo = curRunInfo;
				}
			}
		} else {
			runInfo = null;
		}
		
		
		
		if (runInfo != null && runInfoTable.getItems().contains(runInfo)) {
			runInfoTable.getSelectionModel().select(runInfo);
		} else {
			runInfoTable.getSelectionModel().selectFirst();
		}
	}
	
	
	
	public void init(PatientInfo patInfo) {
		this.patInfo = patInfo;
		if (DbConnectionHolder.getInstance().getConfigDB().getUser().getAdmin() != null && !DbConnectionHolder.getInstance().getConfigDB().getUser().getAdmin() ) {
			removeVariantsButton.setVisible(false);
		} else {
			removeVariantsButton.setVisible(true);
		}
		refreshTable();
	}
	
	
	public void inject (SeqManagerMainViewController seqManagerMainViewController) {
		filterInfoViewController = seqManagerMainViewController.getFilterInfoViewController();
		geneInfoViewController = seqManagerMainViewController.getGeneInfoViewController();
	}
	
	
	
	@SuppressWarnings("incomplete-switch")
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		runInfoTable.setEditable(false);

		runInfoTable.setOnMouseClicked(new EventHandler<MouseEvent>() {
			@Override
			public void handle(MouseEvent event) {
				if (event.getButton().equals(MouseButton.PRIMARY)) {
					if (event.getClickCount() == 2) {
						editButtonAction(new ActionEvent());
					}
				}
			}
		});
		
		
		
		runInfoTable.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<RunInfo>() {
			@Override
			public void changed(ObservableValue<? extends RunInfo> observable, RunInfo oldValue, RunInfo newValue) {
					filterInfoViewController.clearTable();
					if (newValue != null) {
						runInfo = newValue;
						filterInfoViewController.init(newValue);
						geneInfoViewController.init(patInfo, newValue);
					}
			}
		});
		
		
		
		runInfoTable.setOnKeyPressed(event -> {
			switch (event.getCode()) {
			case DELETE:
				this.removeButtonAction(new ActionEvent());
				break;
			case ENTER: 
				this.editButtonAction(new ActionEvent());
				break;
			}
		});
		
		
		
		
		
		sequencerCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getSequencer()));
		runNumberCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getRunNumber()));
		barcode1Col.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getBarcode1()));
		barcode1FieldCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getBarcode1Index()));
		barcode2Col.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getBarcode2()));
		barcode2FieldCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getBarcode2Index()));
		chemistryCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getRunChemistry()));
		runDateCol.setCellValueFactory(cellData -> new ReadOnlyObjectWrapper<LocalDate>(cellData.getValue().getRunDate()));
		runNotesCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(CheckValues.addNewLine(cellData.getValue().getRunNotes())));
		
		
		
		
		
	}
}
