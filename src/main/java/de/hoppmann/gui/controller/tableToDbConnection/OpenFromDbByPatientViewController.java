package de.hoppmann.gui.controller.tableToDbConnection;

import java.net.URL;
import java.util.LinkedList;
import java.util.ResourceBundle;

import de.hoppmann.databases.addRetrieveVariantDB.AddOrRetrivePatientVariants;
import de.hoppmann.databases.addRetrieveVariantDB.ILoadInformation;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class OpenFromDbByPatientViewController implements Initializable {


	@FXML private TableView<OpenFromDbPrepareColumns> tableView;
	@FXML private TableColumn<OpenFromDbPrepareColumns, String> patIdCol, runNumberCol, mafCol, impactCol;
	@FXML private Button addNextPatientButton;
	
	private OpenFromDbMainViewController openFromDbMainViewController;
	private ObservableList<OpenFromDbPrepareColumns> tableColumnList = FXCollections.observableArrayList();

	@FXML
	private void addNextPatientButtonAction () {

		OpenFromDbPrepareColumns prepareCol = new OpenFromDbPrepareColumns(tableView);

		tableColumnList.add(prepareCol);
		refreshTable();

	}

	
	
	private boolean checkIfPatientsAreCorrect () {
		boolean bool = true; 
		for (OpenFromDbPrepareColumns curCol : tableColumnList) {
			if (curCol.getPatInfo() == null || curCol.getRunInfo() == null)
				bool = false; 
		}
		return bool;
	}

	
	

	@FXML
	private void okButtonAction () {
		if (checkIfPatientsAreCorrect()) {
			new AddOrRetrivePatientVariants().retriveVariants(new LinkedList<ILoadInformation>(tableColumnList));
			openFromDbMainViewController.setOkButtonPressed(true);
			cancelButtonAction();	
		} else {
			Alert alert = new Alert(AlertType.WARNING);
			alert.setTitle("WARNING");
			alert.setHeaderText(null);
			alert.setContentText("An error occured check your decisions.");
			alert.showAndWait();
		}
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


	public void init (OpenFromDbMainViewController openFromDbMainViewController) {
		this.openFromDbMainViewController = openFromDbMainViewController;
		addNextPatientButtonAction();
	}





	@Override
	public void initialize(URL location, ResourceBundle resources) {
		addNextPatientButton.setStyle("-fx-background-color: #00ff00");
		patIdCol.setCellValueFactory(new PropertyValueFactory<OpenFromDbPrepareColumns, String>("patIdBox"));
		runNumberCol.setCellValueFactory(new PropertyValueFactory<OpenFromDbPrepareColumns, String>("runNumberBox"));
		mafCol.setCellValueFactory(new PropertyValueFactory<OpenFromDbPrepareColumns, String>("mafField"));
		impactCol.setCellValueFactory(new PropertyValueFactory<OpenFromDbPrepareColumns, String>("impactBox"));
		tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
	}


	
}
