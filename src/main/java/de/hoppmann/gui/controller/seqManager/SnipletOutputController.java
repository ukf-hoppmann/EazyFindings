package de.hoppmann.gui.controller.seqManager;

import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Set;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.reportSniplets.SnipletsDB;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.variants.Variant;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.cell.PropertyValueFactory;


public class SnipletOutputController implements Initializable {

	@FXML private TableView<SnipletColumn> tableView;
	@FXML private TableColumn<SnipletColumn, String> geneNameCol, phenotypeCol;
	@FXML private TextArea reportTextArea;
	@FXML private Tab reportTab;
	@FXML private TabPane tabPane;
	@FXML private Button addColumnButton, removeColumnButton;

	private ObservableList<SnipletColumn> tableColList = FXCollections.observableArrayList();


	

	@FXML
	private void addColumnButtonAction() {
		SnipletColumn snipletCol = new SnipletColumn();
		snipletCol.prepareColumn();
		tableColList.add(snipletCol);
		refreshTable();
	}



	@FXML
	private void removeColumnButtonAction() {
		int index = tableView.getSelectionModel().getSelectedIndex();
		tableColList.remove(tableView.getSelectionModel().getSelectedItem());
		refreshTable();
		if (tableColList.size() > index)
			tableView.getSelectionModel().select(index);
		else 
			tableView.getSelectionModel().selectLast();
	}
	
	
	
	
	
	private void refreshTable() {
		tableView.getItems().clear();
		tableView.getItems().addAll(tableColList);
	}

	
	
	
	private void addText() {
		
		Map<String, Set<String>> phenoGeneListMap = new HashMap<String, Set<String>>();
		for (SnipletColumn curCol : tableColList) {
			if (curCol.getPhenotype() != null && !curCol.getPhenotype().trim().isEmpty() &&
				curCol.getGeneName() != null && !curCol.getGeneName().trim().isEmpty())
			if (!phenoGeneListMap.containsKey(curCol.getPhenotype())){
				Set<String> geneSet = new HashSet<String>();
				geneSet.add(curCol.geneName);
				phenoGeneListMap.put(curCol.getPhenotype(), geneSet);
			} else {
				phenoGeneListMap.get(curCol.getPhenotype()).add(curCol.geneName);
			}
		}
		
		SnipletsDB snipletDb = DbConnectionHolder.getInstance().getSnipletsDB();
		String reportString = "";
		for (String curPheno : phenoGeneListMap.keySet()) {
			reportString += snipletDb.getPhenotypeSniplet(curPheno).getSniplet();
			reportString += "\n";
			for (String curGene : phenoGeneListMap.get(curPheno)) {
				reportString += snipletDb.getGeneSniplet(curGene).getSniplet();
				reportString += "\n";
			}
		}
		reportTextArea.setText(reportString);
	}
	
	

	public void init() {
		addColumnButtonAction();
	}

	protected void init(List<Variant> varList, PatientInfo patInfo) {

		Set<String> geneNameSet = new HashSet<String>();
		varList.stream().forEach(data -> geneNameSet.addAll(Arrays.asList(data.getVariantId().getAnnotation().getGeneName().split(","))));
		for (String curGeneName : geneNameSet) {
			SnipletColumn snipletCol = new SnipletColumn();
			if (snipletCol.prepareColumn(curGeneName, patInfo.getPhenotype())) {
				tableColList.add(snipletCol);
			}
		}

		tableView.getItems().clear();
		tableView.getItems().addAll(tableColList);
	}


	
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		geneNameCol.setCellValueFactory(new PropertyValueFactory<SnipletColumn, String>("geneNameBox"));
		phenotypeCol.setCellValueFactory(new PropertyValueFactory<SnipletColumn, String>("phenotypeBox"));
		tabPane.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Tab>() {
			@Override
			public void changed(ObservableValue<? extends Tab> observable, Tab oldValue, Tab newValue) {
				if (newValue == reportTab) {
					addText();
				}
			}
		});
		
		addColumnButton.setStyle("-fx-background-color:#8B795E");
		removeColumnButton.setStyle("-fx-background-color:#8B795E");
	}





	protected class SnipletColumn {

		private ComboBox<String> geneNameBox = new ComboBox<String>();
		private ComboBox<String> phenotypeBox = new ComboBox<String>();


		private List<String> geneNameList;
		private List<String> phenotypeList;
		private String geneName;
		private String phenotype;




		protected boolean prepareColumn(String geneName, String phenotype) {
			this.geneName = geneName;
			this.phenotype = phenotype;
			boolean success = false;
			loadLists();
			if (geneNameList.contains(geneName) && phenotypeList.contains(phenotype)) {
				prepareComboboxes();
				success = true;
			}
			return success;
		}



		protected void prepareColumn() {
			loadLists();
			prepareComboboxes();;
		}



		private void loadLists() {
			SnipletsDB snipletDb = DbConnectionHolder.getInstance().getSnipletsDB();
			geneNameList = snipletDb.getGeneNameList();
			phenotypeList = snipletDb.getPhenotypeNameList();
		}



		private void prepareComboboxes() {
			geneNameBox.getItems().clear();
			geneNameBox.getItems().addAll(geneNameList);
			if (geneNameList.contains(geneName))
				geneNameBox.getSelectionModel().select(geneName);
			TextFields.bindAutoCompletion(geneNameBox.getEditor(), geneNameList);
			geneNameBox.valueProperty().addListener(new ChangeListener<String>() {
				@Override
				public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
					geneName = newValue;
				}
			});

			phenotypeBox.getItems().clear();
			phenotypeBox.getItems().addAll(phenotypeList);
			if (phenotypeList.contains(phenotype)) 
				phenotypeBox.getSelectionModel().select(phenotype);
			TextFields.bindAutoCompletion(phenotypeBox.getEditor(), phenotypeList);
			phenotypeBox.valueProperty().addListener(new ChangeListener<String>() {
				@Override
				public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
					phenotype = newValue;
				}
			});
		}



		public String getGeneName() {
			return geneName;
		}
		public void setGeneName(String geneName) {
			this.geneName = geneName;
		}
		public String getPhenotype() {
			return phenotype;
		}
		public void setPhenotype(String phenotype) {
			this.phenotype = phenotype;
		}
		public ComboBox<String> getGeneNameBox() {
			return geneNameBox;
		}
		public void setGeneNameBox(ComboBox<String> geneNameBox) {
			this.geneNameBox = geneNameBox;
		}
		public ComboBox<String> getPhenotypeBox() {
			return phenotypeBox;
		}
		public void setPhenotypeBox(ComboBox<String> phenotypeBox) {
			this.phenotypeBox = phenotypeBox;
		}
		
	}



}
