package de.hoppmann.gui.controller.seqManager;

import java.io.IOException;
import java.net.URL;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

// import de.hoppmann.dataReadIn.CalculateOwnMaf;
import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import de.hoppmann.databases.dataDB.seqManager.SeqManagerDB;
import de.hoppmann.generalOprations.CheckValues;
import de.hoppmann.gui.controller.clinicalInformation.ClinicalInformationMainViewController;
import de.hoppmann.prepareReport.PrepareReport;
import javafx.beans.binding.Bindings;
import javafx.beans.property.ReadOnlyBooleanWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

public class PatInfoViewController implements Initializable{


	@FXML private TableView<PatientInfo> patTable = new TableView<>();
	@FXML private TableColumn<PatientInfo, String> familyIdCol;
	@FXML private TableColumn<PatientInfo, String> patIdCol;
	@FXML private TableColumn<PatientInfo, String> lastNameCol;
	@FXML private TableColumn<PatientInfo, String> firstNameCol;
	@FXML private TableColumn<PatientInfo, String> notesCol;
	@FXML private TableColumn<PatientInfo, Boolean> sequencingCol;
	@FXML private TableColumn<PatientInfo, Boolean> filterCol;
	@FXML private TableColumn<PatientInfo, Boolean> checksCol;
	@FXML private TableColumn<PatientInfo, Boolean> reportedCol;
	@FXML private TableColumn<PatientInfo, Boolean> validationCol;
	@FXML private TableColumn<PatientInfo, Boolean> solvedCol;
	@FXML private TableColumn<PatientInfo, Boolean> trioCol;
	@FXML private TableColumn<PatientInfo, String> pizCol;
	@FXML private TableColumn<PatientInfo, String> diseaseCol;
	
	@FXML private ContextMenu rowMenu;
	@FXML private MenuItem clinicalInfoMenuItem;

	private SeqManagerMainViewController seqManagerMainViewController;
	private PatInfoEntryMaskViewController patInfoEntryMaskViewController;
	private PatInfoEntryMaskMainViewController patInfoEntryMaskMainViewController;
	private RunInfoViewController runInfoViewController;
	private FilterInfoViewController filterInfoViewController;

	private SeqManagerDB seqManagerDB = DbConnectionHolder.getInstance().getSeqManagerDB();
	private ObservableList<PatientInfo> patInfoList = FXCollections.observableArrayList();
	private PatientInfo patInfo;



	private void openEntryMask (Boolean newPat) {
		try {
			
			Stage stage = new Stage();
			if (newPat) {
				FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/seqManager/PatInfoEntryMaskMainView.fxml"));
				Parent root = loader.load();

				
				stage.setScene(new Scene(root));

				patInfoEntryMaskMainViewController = loader.getController();
				stage.setTitle("Create new patient!");
				patInfoEntryMaskMainViewController.init(this, new PatientInfo());
			} else {
				FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/seqManager/PatInfoEntryMaskView.fxml"));
				Parent root = loader.load();

				stage.setScene(new Scene(root));
				stage.setTitle("Edit patient!");
				patInfoEntryMaskViewController = loader.getController();
				patInfoEntryMaskViewController.init(this, patInfo, false);
			}
			
			
			stage.showAndWait();

			refreshTable();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	@FXML
	private void showClinicalInformationActionItem() {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/clinicalInformation/ClinicalInformationMainView.fxml"));
			Parent root = loader.load();
			Stage stage = new Stage();
			stage.setScene(new Scene(root));
			stage.setTitle(patInfo.getFirstName() + " " + patInfo.getLastName() + "  -  " + patInfo.getFid() +"_" + patInfo.getPatientId());
			ClinicalInformationMainViewController clinicalInformationMainViewController = loader.getController();
			clinicalInformationMainViewController.init(patInfo);
			stage.show();
			
		} catch (IOException e) {
			e.printStackTrace();
		}

		
	}
	

	
	@FXML
	private void createReportButtonAction (ActionEvent event) {
		if (patInfo != null) {
			new PrepareReport(patInfo);
		}
	}
	
	
	

	@FXML
	private void editButtonAction(ActionEvent event) {
		if (patInfo != null) {
			openEntryMask(false);
		}
		refreshTable();
	}


	@FXML
	private void newButtonAction(ActionEvent event) {
		openEntryMask(true);
		refreshTable();
	}


	@FXML
	private void removeButtonAction(ActionEvent event) {
		if (patInfo == null) {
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
		
		Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
		alert.setTitle("Remove Entry?");
		alert.setHeaderText(null);
		alert.setContentText("Remove patient " + patInfo.getFid() + "_" + patInfo.getIid() + " from patient table?");
		Optional<ButtonType> result = alert.showAndWait();

		if (result.get() == ButtonType.OK) {
			seqManagerDB.remove(patInfo);
			// new CalculateOwnMaf();
			refreshTable();
		}
	}


	
	
	
	
	protected void fillTablesBySearchText (String searchString) {

		if (searchString == null || searchString.equals("")) {
			refreshTable();
			return;
		}

		refreshTable();
		List<PatientInfo> patInfoList = new LinkedList<PatientInfo>(patTable.getItems());
		patTable.getItems().clear();

		for (PatientInfo curPatInfo : patInfoList) {
			if (searchString != null) {
				if (curPatInfo.getFid().toLowerCase().contains(searchString.toLowerCase()) 
						|| (curPatInfo.getIid() != null && curPatInfo.getIid().toLowerCase().contains(searchString.toLowerCase())) 
						|| (curPatInfo.getLastName() != null && curPatInfo.getLastName().toLowerCase().contains(searchString.toLowerCase()))
						|| (curPatInfo.getFirstName() != null && curPatInfo.getFirstName().toLowerCase().contains(searchString.toLowerCase()))
						|| (curPatInfo.getNotes() != null && curPatInfo.getNotes().toLowerCase().contains(searchString.toLowerCase()))) {
					patTable.getItems().add(curPatInfo);
				}
			}
		}
		patTable.getSelectionModel().selectFirst();
	}

	
	protected void fillTableByRunNumber (String runNumber) {
		
		if (runNumber == null || runNumber.equals("")) {
			refreshTable();
			return;
		}
		
		patTable.getItems().clear();
		for (RunInfo curRun : DbConnectionHolder.getInstance().getSeqManagerDB().getRunsByRunNumber(runNumber)) {
			patTable.getItems().add(curRun.getPatientInfo());
		}
		
		if (patTable.getItems().size() > 0) {
			patTable.getSelectionModel().selectFirst();
		}
	}
	
	

	protected void refreshTable () {

		patInfoList.clear();
		patInfoList.addAll(seqManagerDB.getPatientInfoList());

		boolean sequencing = seqManagerMainViewController.seqBox.isSelected();
		boolean filter = seqManagerMainViewController.filterBox.isSelected();
		boolean check = seqManagerMainViewController.checksBox.isSelected();
		boolean reports = seqManagerMainViewController.reportsBox.isSelected();
		boolean validation = seqManagerMainViewController.validationBox.isSelected();
		boolean solved = seqManagerMainViewController.solvedBox.isSelected();
		boolean urgent = seqManagerMainViewController.urgentBox.isSelected();


		patTable.getItems().clear();

		for (PatientInfo curPat :patInfoList) {
			if (sequencing && curPat.getSequencing()) {
				patTable.getItems().add(curPat);
			} else if (filter && curPat.getFilter()) {
				patTable.getItems().add(curPat);
			} else if (check && curPat.getChecks()) {
				patTable.getItems().add(curPat);
			} else if (reports && curPat.getReported()) {
				patTable.getItems().add(curPat);
			} else if (validation && curPat.getValidated()) {
				patTable.getItems().add(curPat);
			} else if (solved && curPat.getSolved()) {
				patTable.getItems().add(curPat);
			} else if (urgent && curPat.getUrgent()) {
				patTable.getItems().add(curPat);
			} else if (!sequencing && !filter && !check && !reports && !validation && !solved && !urgent) {
				patTable.getItems().add(curPat);
			}


		}

		PatientInfo patInfoOld = patInfo;
		if (patTable.getItems() != null && patInfoOld != null) {
			for (PatientInfo curPat : patTable.getItems()) {
				if (curPat.getPatientId().equals(patInfoOld.getPatientId())) {
					patInfo = curPat; 
				}
			}
		} else {
			patInfo = null;
		}

		if (patInfo != null && patTable.getItems().contains(patInfo)) {
			patTable.getSelectionModel().select(patInfo);
		} else {
			patTable.getSelectionModel().selectFirst();
		}

	}


	public void inject (SeqManagerMainViewController seqManagerMainViewController) {
		this.seqManagerMainViewController = seqManagerMainViewController;
		runInfoViewController = seqManagerMainViewController.getRunInfoViewController();
		filterInfoViewController = seqManagerMainViewController.getFilterInfoViewController();
	}



	@SuppressWarnings("incomplete-switch")
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		
		
		/////////////////////
		////// Table settings
		patTable.setEditable(false);

		patTable.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<PatientInfo>() {
			@Override
			public void changed(ObservableValue<? extends PatientInfo> observable, PatientInfo oldValue,
					PatientInfo newValue) {
				runInfoViewController.clearTable();
				filterInfoViewController.clearTable();
				if (newValue != null) {
					patInfo = newValue;
					runInfoViewController.init(newValue);
				}
			}
		});


		patTable.setRowFactory(row -> new TableRow<PatientInfo>() {
			@Override
			public void updateItem(PatientInfo patData, boolean empty) {
				super.updateItem(patData, empty);
				if (patData != null && patData.getUrgent()) {
					setStyle("-fx-background-color: crimson;");
				} else if (patData != null && patData.getSolved()) {
					setStyle("-fx-background-color: lightgreen");
				} else {
					setStyle("");
				}
				final TableRow<PatientInfo> row = new TableRow<>();
				row.contextMenuProperty().bind(Bindings.when(row.emptyProperty()).then((ContextMenu) null).otherwise(rowMenu));
			}
		});

		
		patTable.setOnMouseClicked(new EventHandler<MouseEvent>() {
			@Override
			public void handle(MouseEvent event) {
				if (event.getButton().equals(MouseButton.PRIMARY)) {
					if (event.getClickCount() == 2) {
						editButtonAction(new ActionEvent());
					}
				}
			}
		});


		patTable.setOnKeyPressed(event -> {
			switch (event.getCode()) {
			case DELETE:
				this.removeButtonAction(new ActionEvent());
				break;
			case ENTER:
				this.editButtonAction(new ActionEvent());
				break;
			}
		});
		
		
		





		familyIdCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getFid()));
		patIdCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getIid()));
		firstNameCol.setCellValueFactory(new PropertyValueFactory<PatientInfo, String>("firstName"));
		lastNameCol.setCellValueFactory(new PropertyValueFactory<PatientInfo, String>("lastName"));
		notesCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(CheckValues.addNewLine(cellData.getValue().getNotes())));
		pizCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getPiz()));
		diseaseCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getPhenotype()));


		sequencingCol.setCellFactory(col -> new CheckBoxTableCell<PatientInfo, Boolean>());
		sequencingCol.setCellValueFactory(cellData -> new ReadOnlyBooleanWrapper(cellData.getValue().getSequencing()));

		filterCol.setCellFactory(col -> new CheckBoxTableCell<PatientInfo, Boolean>());
		filterCol.setCellValueFactory(cellData -> new ReadOnlyBooleanWrapper(cellData.getValue().getFilter()));

		checksCol.setCellFactory(col -> new CheckBoxTableCell<PatientInfo, Boolean>());
		checksCol.setCellValueFactory(cellData -> new ReadOnlyBooleanWrapper(cellData.getValue().getChecks()));

		reportedCol.setCellFactory(col -> new CheckBoxTableCell<PatientInfo, Boolean>());
		reportedCol.setCellValueFactory(cellData -> new ReadOnlyBooleanWrapper(cellData.getValue().getReported()));

		solvedCol.setCellFactory(col -> new CheckBoxTableCell<PatientInfo, Boolean>());
		solvedCol.setCellValueFactory(cellData -> new ReadOnlyBooleanWrapper(cellData.getValue().getSolved()));

		validationCol.setCellFactory(col -> new CheckBoxTableCell<PatientInfo, Boolean>());
		validationCol.setCellValueFactory(cellData -> new ReadOnlyBooleanWrapper(cellData.getValue().getValidated()));
		
		trioCol.setCellFactory(col -> new CheckBoxTableCell<PatientInfo, Boolean>());
		trioCol.setCellValueFactory(cellData -> new ReadOnlyBooleanWrapper(cellData.getValue().getTrio()));


	}


	public void setPatInfo(PatientInfo patInfo) {
		this.patInfo = patInfo;
	}






}
