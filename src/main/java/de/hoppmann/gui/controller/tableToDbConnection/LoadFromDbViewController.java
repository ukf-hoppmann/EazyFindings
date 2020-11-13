package de.hoppmann.gui.controller.tableToDbConnection;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.databases.addRetrieveVariantDB.AddOrRetrivePatientVariants;
import de.hoppmann.gui.controller.mainView.MainViewController;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class LoadFromDbViewController implements Initializable {

	
	@FXML private TableView<LoadFromDbPrepareColumns> tableView;
	@FXML private TableColumn<LoadFromDbPrepareColumns, String> patIdCol;
	@FXML private TableColumn<LoadFromDbPrepareColumns, String> runNumberCol;
	private MainViewController mainViewController;
	
	private ObservableList<LoadFromDbPrepareColumns> tableColumnList = FXCollections.observableArrayList();
	
	@FXML
	private void addNextPatientButtonAction () {
		
		LoadFromDbPrepareColumns prepareCol = new LoadFromDbPrepareColumns(tableView);
		
		tableColumnList.add(prepareCol);
		refreshTable();
		
	}
	
	
	
	@FXML
	private void okButtonAction () {
		new AddOrRetrivePatientVariants().retriveVariants(tableColumnList);
		mainViewController.getDataTableTabViewController().refreshTable();
		cancelButtonAction();
	}
	
	
	
	
	@FXML
	private void cancelButtonAction () {
		Stage stage = (Stage) tableView.getScene().getWindow();
		stage.close();
	}
	
	
	
	
	private void refreshTable () {
		
		tableView.getItems().clear();
		tableView.getItems().addAll(tableColumnList);
	}
	
	
	public void init (MainViewController mainViewController) {
		this.mainViewController = mainViewController;
		addNextPatientButtonAction();
	}
	
	
	
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		patIdCol.setCellValueFactory(new PropertyValueFactory<LoadFromDbPrepareColumns, String>("patIdBox"));
		runNumberCol.setCellValueFactory(new PropertyValueFactory<LoadFromDbPrepareColumns, String>("runNumberBox"));
		tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
	}
	
}
