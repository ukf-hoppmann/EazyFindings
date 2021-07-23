package de.hoppmann.gui.controller.seqManager;

import java.io.IOException;
import java.net.URL;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import de.hoppmann.databases.dataDB.variants.Variant;
import de.hoppmann.databases.dataDB.variants.VariantDB;
import de.hoppmann.prepareReport.PrepareReport;
import javafx.beans.property.ReadOnlyBooleanWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.stage.Stage;

public class GeneInfoViewController implements Initializable{


	@FXML private TableView<Variant> geneTable;
	@FXML private TableColumn<Variant, String> geneNameCol;
	@FXML private TableColumn<Variant, String> gNomenCol;
	@FXML private TableColumn<Variant, String> cNomenCol;
	@FXML private TableColumn<Variant, String> pNomenCol;
	@FXML private TableColumn<Variant, String> zygocityCol;
	@FXML private TableColumn<Variant, String> mafCol;
	@FXML private TableColumn<Variant, String> predictionCol;
	@FXML private TableColumn<Variant, String> pubMedIdCol;
	@FXML private TableColumn<Variant, String> pubMedCol;
	@FXML private TableColumn<Variant, String> notesCol;
	@FXML private TableColumn<Variant, Boolean> causalCol;




	private PatientInfo patInfo;
	private RunInfo runInfo;
	private List<Variant> varList;


	
	
	
	
	
	
	
	
	@FXML
	private void createReportButtonAction () {
		
		new PrepareReport(patInfo);
		
	}
	
	
	
	
	
	
	@FXML
	private void prepareSnipletsButtonAction() {
		
		FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/seqManager/SnipletOutput.fxml"));
		
		try {
			
			Stage stage = new Stage();
			stage.setTitle("Report Sniplets");
			stage.setScene(new Scene(loader.load()));
			
			SnipletOutputController snipletOutputController = loader.getController();
			List<Variant> reportVarList = new LinkedList<Variant>();
			for (Variant curVar : varList) {
				if (curVar.getSelected()) {
					reportVarList.add(curVar);
				}
			}
			snipletOutputController.init(reportVarList, patInfo);
			
			stage.showAndWait();
			
			
		} catch (IOException e) {
		}
	}
	
	

	private void retrieveDate () {

		VariantDB varDB = DbConnectionHolder.getInstance().getVariantsDB();
		varList = varDB.getStoredVariantByPatientAndRun(patInfo, runInfo);
		geneTable.getItems().clear();
		geneTable.getItems().addAll(varList);
	}



//	private void fillTable() {	
//		geneTable.getItems().clear();
//		for (Variant curVar : varList) {
//			if (curVar.getSelected()) {
//				geneTable.getItems().add(curVar);
//			}
//		}
//	}





	protected void init (PatientInfo patInfo, RunInfo runInfo) {

		this.patInfo = patInfo;
		this.runInfo = runInfo;

		retrieveDate();
//		fillTable();
	}



	private String checkNullAndNone (String entry) {
		if (entry == null || entry.equalsIgnoreCase("none") || entry.equalsIgnoreCase("null")) {
			return "";
		} else {
			return entry;
		}
	}


	private String preparePredictionString (Variant var) {
		String totalPredicitons = String.valueOf(var.getVariantId().getAnnotation().getTotalVariantPredictions());
		String damPrediction = String.valueOf(var.getVariantId().getAnnotation().getDamagingVariantsPredictions());
		return damPrediction + "/" + totalPredicitons;
	}



	@Override
	public void initialize(URL location, ResourceBundle resources) {

		geneNameCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getVariantId().getAnnotation().getGeneName()));
		gNomenCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getVariantId().getAnnotation().getgNomen()));
		cNomenCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getVariantId().getAnnotation().getcNomen()));
		pNomenCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getVariantId().getAnnotation().getpNomen()));
		zygocityCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getGtString()));
		mafCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(checkNullAndNone(String.valueOf(cellData.getValue().getVariantId().getAnnotation().getGnomadAltFreqAll()))));
		predictionCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(preparePredictionString(cellData.getValue())));
		pubMedIdCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(checkNullAndNone(cellData.getValue().getVariantId().getAnnotation().getPubmedId())));
		//		omimCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getVariantId().getAnnotations().));
		//		omimIdCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getVariantId().getAnnotations().));
		notesCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getNotes()));

		causalCol.setCellFactory(CheckBoxTableCell.forTableColumn(causalCol));
		causalCol.setCellValueFactory(cellData -> new ReadOnlyBooleanWrapper(cellData.getValue().getVariantId().getAnnotation().getAnnotationNotes().getCausal()));


	}






}
