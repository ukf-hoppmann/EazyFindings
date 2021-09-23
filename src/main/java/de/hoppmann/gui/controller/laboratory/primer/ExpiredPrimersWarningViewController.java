package de.hoppmann.gui.controller.laboratory.primer;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.laboratory.primer.PrimerAnnotation;
import de.hoppmann.databases.dataDB.laboratory.primer.PrimerDB;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.stage.Stage;
import javafx.util.Callback;

public class ExpiredPrimersWarningViewController implements Initializable {
	
	@FXML private TableView<PrimerAnnotation> tableView;
	@FXML private TableColumn<PrimerAnnotation, String> primerCol;
	@FXML private TableColumn<PrimerAnnotation, String> sequenceCol;
	@FXML private TableColumn<PrimerAnnotation, String> entryDateCol;
	@FXML private TableColumn<PrimerAnnotation, String> lotNumberCol;
	@FXML private TableColumn<PrimerAnnotation, String> notesCol;
	@FXML private TableColumn<PrimerAnnotation, Boolean> dismissCol;
	@FXML private Button okButton;
	
	private List<PrimerAnnotation> primerList;
	
	
	
	
	
	
	 @FXML
	 private void okButtonAction(ActionEvent event) {
		 PrimerDB primDB = DbConnectionHolder.getInstance().getPrimerDB();
		 primerList.stream().forEach(primAnno -> primDB.persist(primAnno));
		 Stage stage = (Stage) okButton.getScene().getWindow();
		 stage.close();
	 }
	
	
	public void init(List<PrimerAnnotation> primerList) {
		tableView.getItems().addAll(primerList);
		this.primerList = primerList;
	}
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		primerCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getPrimerName()));
		sequenceCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getSequence()));
		entryDateCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getEntryDate().toString()));
		lotNumberCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getLotNumber()));
		notesCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getNotes()));
		
		dismissCol.setCellFactory(cellData -> new CheckBoxTableCell<PrimerAnnotation, Boolean>());
		dismissCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<PrimerAnnotation,Boolean>, ObservableValue<Boolean>>() {
			
			@Override
			public ObservableValue<Boolean> call(CellDataFeatures<PrimerAnnotation, Boolean> param) {
				PrimerAnnotation primAnno = param.getValue();
				SimpleBooleanProperty boolProp = new SimpleBooleanProperty();
				boolProp.addListener(new ChangeListener<Boolean>() {
					@Override
					public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue,
							Boolean newValue) {
						primAnno.setDismissed(newValue);
					}
				});
				return boolProp;
			}
		});
		dismissCol.setEditable(true);
		
	}

}
