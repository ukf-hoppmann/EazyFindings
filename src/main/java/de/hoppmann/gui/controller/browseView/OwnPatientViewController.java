package de.hoppmann.gui.controller.browseView;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.variants.Variant;
import de.hoppmann.databases.dataDB.variants.VariantDB;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class OwnPatientViewController implements Initializable {


	@FXML private TableView<TableData> tableView;
	@FXML private TableColumn<TableData, String> patIdCol;
	@FXML private TableColumn<TableData, String> phenotypeCol;





	private void fillTable (InputRepositoryData curRow) {
		VariantDB vardb = DbConnectionHolder.getInstance().getVariantsDB();

		List<Variant> varList = vardb.getVariantByAnnotation(curRow.getAnnotation());
		ObservableList<TableData> tableDataList = FXCollections.observableArrayList();

		for (Variant var : varList) {
			TableData tableData = new TableData();
			tableData.setPatId(var.getPatId());
			tableData.setPhenotype(var.getVariantId().getPatientInfo().getPhenotype());
			tableDataList.add(tableData);
		}
		tableView.setItems(tableDataList);
//		varList.stream().forEach(var -> System.out.println(var.getVariantId().getPatientInfo().getPhenotype()));
	}



	public void init (InputRepositoryData curRow) {
		
//		patIdCol.setCellValueFactory(new PropertyValueFactory<TableData, String>("patId"));
		patIdCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getPatId()));
		phenotypeCol.setCellValueFactory(new PropertyValueFactory<TableData, String>("phenotype"));
		
		fillTable(curRow);
		
	}








	protected static class TableData {

		private String patId;
		private String phenotype;
		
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

	}





	@Override
	public void initialize(URL location, ResourceBundle resources) {

	}


}
