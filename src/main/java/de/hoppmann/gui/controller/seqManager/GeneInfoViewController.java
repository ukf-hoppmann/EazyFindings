package de.hoppmann.gui.controller.seqManager;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import de.hoppmann.databases.dataDB.variants.Variants;
import de.hoppmann.databases.dataDB.variants.VariantsDB;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class GeneInfoViewController implements Initializable{


	@FXML private TableView<Variants> geneTable;
	@FXML private TableColumn<Variants, String> geneNameCol;
	@FXML private TableColumn<Variants, String> gNomenCol;
	@FXML private TableColumn<Variants, String> cNomenCol;
	@FXML private TableColumn<Variants, String> pNomenCol;
	@FXML private TableColumn<Variants, String> zygocityCol;
	@FXML private TableColumn<Variants, String> pubmedCol;
	@FXML private TableColumn<Variants, String> notesCol;



	private PatientInfo patInfo;
	private RunInfo runInfo;
	private List<Variants> varList;



	private void retrieveDate () {

		VariantsDB varDB = DbConnectionHolder.getInstance().getVariantsDB();
		varList = varDB.retrieveVariantsByPatient(patInfo, runInfo);
	}



	private void fillTable() {
		geneTable.getItems().clear();
		for (Variants curVar : varList) {
			if (curVar.getSelected()) {
				geneTable.getItems().add(curVar);
			}
		}
	}





	protected void init (PatientInfo patInfo, RunInfo runInfo) {

		this.patInfo = patInfo;
		this.runInfo = runInfo;

		retrieveDate();
		fillTable();
	}




	@Override
	public void initialize(URL location, ResourceBundle resources) {

		geneNameCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getVariantId().getAnnotations().getGeneName()));
		gNomenCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getVariantId().getAnnotations().getgNomen()));




	}






}
