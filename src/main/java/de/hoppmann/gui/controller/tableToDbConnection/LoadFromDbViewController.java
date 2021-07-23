package de.hoppmann.gui.controller.tableToDbConnection;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.databases.addRetrieveVariantDB.AddOrRetrivePatientVariants;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class LoadFromDbViewController implements Initializable {


	@FXML private TableView<LoadFromDbPrepareColumns> tableView;
	@FXML private TableColumn<LoadFromDbPrepareColumns, String> patIdCol, runNumberCol, mafCol, impactCol;

	private ObservableList<LoadFromDbPrepareColumns> tableColumnList = FXCollections.observableArrayList();
	private boolean okButton = false;

	@FXML
	private void addNextPatientButtonAction () {

		LoadFromDbPrepareColumns prepareCol = new LoadFromDbPrepareColumns(tableView);

		tableColumnList.add(prepareCol);
		refreshTable();

	}

	
	
	private boolean checkIfPatientsAreCorrect () {
		boolean bool = true; 
		for (LoadFromDbPrepareColumns curCol : tableColumnList) {
			if (curCol.getPatInfo() == null || curCol.getRunInfo() == null)
				bool = false; 
		}
		return bool;
	}

	
	

	@FXML
	private void okButtonAction () {
		if (checkIfPatientsAreCorrect()) {
			new AddOrRetrivePatientVariants().retriveVariants(tableColumnList);
			okButton = true;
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


	public void init () {
		addNextPatientButtonAction();
	}





	@Override
	public void initialize(URL location, ResourceBundle resources) {
		patIdCol.setCellValueFactory(new PropertyValueFactory<LoadFromDbPrepareColumns, String>("patIdBox"));
		runNumberCol.setCellValueFactory(new PropertyValueFactory<LoadFromDbPrepareColumns, String>("runNumberBox"));
		mafCol.setCellValueFactory(new PropertyValueFactory<LoadFromDbPrepareColumns, String>("mafField"));
		impactCol.setCellValueFactory(new PropertyValueFactory<LoadFromDbPrepareColumns, String>("impactBox"));
		tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
	}



	public boolean isOkButton() {
		return okButton;
	}

	
}
