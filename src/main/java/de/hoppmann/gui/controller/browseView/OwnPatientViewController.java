package de.hoppmann.gui.controller.browseView;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.clinicalInformation.ClinicalInfo;
import de.hoppmann.databases.dataDB.variants.Variant;
import de.hoppmann.databases.dataDB.variants.VariantDB;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class OwnPatientViewController implements Initializable {


	@FXML private TableView<TableData> tableView;
	@FXML private TableColumn<TableData, String> patIdCol;
	@FXML private TableColumn<TableData, String> phenotypeCol;
	@FXML private TableColumn<TableData, String> gtTypeCol;
	@FXML private TableColumn<TableData, String> gtDepthCol;
	@FXML private Label ownMafLable;





	private void fillTable (InputRepositoryData curRow) {
		VariantDB vardb = DbConnectionHolder.getInstance().getVariantsDB();

		List<Variant> varList = vardb.getVariantByAnnotation(curRow.getAnnotation());
		ObservableList<TableData> tableDataList = FXCollections.observableArrayList();

		for (Variant var : varList) {
			TableData tableData = new TableData();
			tableData.setPatId(var.getPatId());
			if (var.getVariantId().getPatientInfo().getClinicalInfo() == null) {
				var.getVariantId().getPatientInfo().setClinicInfo(new ClinicalInfo());
			}
			tableData.setPhenotype(var.getVariantId().getPatientInfo().getClinicalInfo().getDisease());
			tableData.setGtDepth(var.getGtDepth().toString());
			tableData.setGtType(var.getGtType().toString());
			tableDataList.add(tableData);
		}
		tableView.setItems(tableDataList);
//		varList.stream().forEach(var -> System.out.println(var.getVariantId().getPatientInfo().getPhenotype()));
	}

	
	private void setOwnMaf (InputRepositoryData curRow) {
		
		VariantDB varDb = DbConnectionHolder.getInstance().getVariantsDB();
		int numberOfPatients = varDb.getNumberOfPatientsWithEntries();
		List<Variant> varList = varDb.getVariantByAnnotation(curRow.getAnnotation());
		int alleleCount = 0;
		for (Variant curVar : varList) {
			if (curVar.getGtType() == 1) {
				alleleCount++;
			} else if (curVar.getGtType() == 3) {
				alleleCount += 2;
			}
		}
		Double ownMaf = (alleleCount) / (numberOfPatients * 2.0);
		ownMafLable.setText(String.format("%6.1e",ownMaf));
		ownMafLable.setStyle("-fx-font-weight: bold;");
		
	}
	

	public void init (InputRepositoryData curRow) {
		
//		patIdCol.setCellValueFactory(new PropertyValueFactory<TableData, String>("patId"));
		patIdCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getPatId()));
		phenotypeCol.setCellValueFactory(new PropertyValueFactory<TableData, String>("phenotype"));
		gtDepthCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getGtDepth()));
		gtTypeCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getGtType()));
		
		fillTable(curRow);
		setOwnMaf(curRow);
		
	}








	protected static class TableData {

		private String patId;
		private String phenotype = "";
		private String gtDepth;
		private String gtType;
		
		public String getPatId() {
			return patId;
		}
		public void setPatId(String patId) {
			this.patId = patId;
		}
		public String getPhenotype() {
			return phenotype;
		}
		public void setPhenotype(String phenotype) {
			this.phenotype = phenotype;
		}
		public String getGtDepth() {
			return gtDepth;
		}
		public void setGtDepth(String gtDepth) {
			this.gtDepth = gtDepth;
		}
		public String getGtType() {
			if (gtType.equals("3")) {
				return "HOM";
			} else if (gtType.equals("1")) {
				return "HET";
			} else {
				return "";
			}
		}
		public void setGtType(String gtType) {
			this.gtType = gtType;
		}
		

	}





	@Override
	public void initialize(URL location, ResourceBundle resources) {

	}


}
