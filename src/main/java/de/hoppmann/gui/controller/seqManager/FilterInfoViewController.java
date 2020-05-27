package de.hoppmann.gui.controller.seqManager;

import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.configDB.seqManager.FilterInfo;
import de.hoppmann.databases.configDB.seqManager.RunInfo;
import javafx.beans.property.ReadOnlyBooleanWrapper;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

public class FilterInfoViewController implements Initializable, IChosenView {

	
    @FXML private TableView<FilterInfo> filterTable = new TableView<FilterInfo>();
    @FXML private TableColumn<FilterInfo, String> editorNameCol;
    @FXML private TableColumn<FilterInfo, String>  panelNameCol;
    @FXML private TableColumn<FilterInfo, Boolean>  wasValidatedCol;
    @FXML private TableColumn<FilterInfo, String>  validationDateCol;
    @FXML private TableColumn<FilterInfo, Boolean>  wasReportedCol;
    @FXML private TableColumn<FilterInfo, String>  reportDateCol;
    @FXML private TableColumn<FilterInfo, String>  referralCol;
    @FXML private TableColumn<FilterInfo, String>  referralDateCol;
    @FXML private TableColumn<FilterInfo, Boolean>  wasBilledCol;
    @FXML private TableColumn<FilterInfo, String>  filterNotesCol;
    
    private RunInfo runInfo;
    private FilterInfo filterInfo;
    private SeqManagerMainViewController seqManagerMainViewController;
    private FilterInfoEntryMaskViewController filterInfoEntryMaskViewController;

	
	public void removeEntry () {
		if (filterInfo == null) {
			return;
		}
		
		Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
		alert.setTitle("Remove entry?");
		alert.setHeaderText(null);
		alert.setContentText("Remove entry from filter table?");
		Optional<ButtonType> result = alert.showAndWait();
		
		if (result.get() == ButtonType.OK) {
			DbConnectionHolder.getSeqManagerDB().remove(filterInfo);
			refreshTable();
		}
	}
	
	
	public void editEntry() {
		
		if (filterInfo != null) {
			openEntryMask (false);
		}
	}
	
	public void newEntry() {
		openEntryMask(true);
	}
	
	
	
	private void openEntryMask (Boolean newFilter) {
		if (runInfo == null) {
			return;
		}

		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/seqManager/FilterInfoEntryMaskView.fxml"));
			Parent root = loader.load();
			Stage stage = new Stage();
			stage.setScene(new Scene(root));
			
			filterInfoEntryMaskViewController = loader.getController();
			
			if (newFilter) {
				stage.setTitle("Create new filter entry.");
				filterInfoEntryMaskViewController.init(runInfo, new FilterInfo());
			} else { 
				stage.setTitle("Edit filter entry.");
				filterInfoEntryMaskViewController.init(runInfo, filterInfo);
			}
			
			stage.showAndWait();
			if (filterInfoEntryMaskViewController.getFilterInfo() != null) {
				filterInfo = filterInfoEntryMaskViewController.getFilterInfo();
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	private void refreshTable () {
	
		filterTable.getItems().clear();
		filterTable.getItems().addAll(DbConnectionHolder.getSeqManagerDB().getFilterInfoList(runInfo));
		
		if (filterTable.getItems().size() == 0) {
			filterInfo = null;
		}
		
		if (filterInfo != null) {
			filterTable.getSelectionModel().select(filterInfo);
		} else {
			filterTable.getSelectionModel().selectFirst();
		}
		
	}
	
	
	
	
	public void clearTable() {
		filterTable.getItems().clear();
		filterInfo = null;
		runInfo = null;
	}
	

	
	
	
	
	
	public void init(RunInfo runInfo) {
		this.runInfo = runInfo;
		refreshTable();
	}
	
	
	
	
	
	public void inject(SeqManagerMainViewController seqManagerMainViewController) {
		this.seqManagerMainViewController = seqManagerMainViewController;
	}
	
	
	
	
	
	@SuppressWarnings("incomplete-switch")
	@Override
	public void initialize(URL location, ResourceBundle resources) {

		filterTable.focusedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				if (newValue) {
					seqManagerMainViewController.chosenView = FilterInfoViewController.this;
				}
			}
		});
		
		
		filterTable.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<FilterInfo>() {
			@Override
			public void changed(ObservableValue<? extends FilterInfo> observable, FilterInfo oldValue,
					FilterInfo newValue) {
				if (newValue != null) {
					filterInfo = newValue;
				}
			}
		});
		
		
		filterTable.setOnMouseClicked(new EventHandler<MouseEvent>() {
			@Override
			public void handle(MouseEvent event) {
				if (event.getButton() == MouseButton.PRIMARY) {
					if (event.getClickCount() == 2) {
						editEntry();
					}
				}
			}
		});
		
		
		
		filterTable.setOnKeyPressed(event -> {
			switch (event.getCode()) {
			case DELETE:
				this.removeEntry();
				break;
			case ENTER:
				this.editEntry();
				break;
			}
		});
		
		
		editorNameCol.setCellValueFactory(new PropertyValueFactory<FilterInfo, String>("editorName"));
		filterNotesCol.setCellValueFactory(new PropertyValueFactory<FilterInfo, String>("filterNotes"));
		panelNameCol.setCellValueFactory(new PropertyValueFactory<FilterInfo, String>("panelName"));
		validationDateCol.setCellValueFactory(new PropertyValueFactory<FilterInfo, String>("validationDate"));
		reportDateCol.setCellValueFactory(new PropertyValueFactory<FilterInfo, String>("reportDate"));
		referralCol.setCellValueFactory(new PropertyValueFactory<FilterInfo, String>("referral"));
		referralDateCol.setCellValueFactory(new PropertyValueFactory<FilterInfo, String>("referralDate"));
		filterNotesCol.setCellValueFactory(new PropertyValueFactory<FilterInfo, String>("filterNotes"));

		wasValidatedCol.setCellFactory(col -> new CheckBoxTableCell<FilterInfo, Boolean>());
		wasValidatedCol.setCellValueFactory(cellData -> new ReadOnlyBooleanWrapper(cellData.getValue().wasValidated()));
		
		wasBilledCol.setCellFactory(col -> new CheckBoxTableCell<FilterInfo, Boolean>());
		wasBilledCol.setCellValueFactory(cellData -> new ReadOnlyBooleanWrapper(cellData.getValue().getBilled()));
		
		wasReportedCol.setCellFactory(col -> new CheckBoxTableCell<FilterInfo, Boolean>());
		wasReportedCol.setCellValueFactory(cellData -> new ReadOnlyBooleanWrapper(cellData.getValue().wasReported()));


	}
	
}
