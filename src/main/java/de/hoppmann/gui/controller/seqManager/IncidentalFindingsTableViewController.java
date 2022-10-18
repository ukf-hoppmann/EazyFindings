package de.hoppmann.gui.controller.seqManager;

import java.net.URL;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Set;

import org.apache.commons.collections.map.HashedMap;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import de.hoppmann.databases.dataDB.variants.Variant;
import de.hoppmann.databases.dataDB.variants.VariantDB;
import de.hoppmann.databases.geneInfoDB.OMIM;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TablePosition;
import javafx.scene.control.TableView;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.stage.Stage;

public class IncidentalFindingsTableViewController implements Initializable {


	@FXML private Button closeButton;
	@FXML private TableView<IncidentalFindingsData> incidentalFindingsTable;
	@FXML private TableColumn<IncidentalFindingsData, String> geneCol;
	@FXML private TableColumn<IncidentalFindingsData, String> posCol;
	@FXML private TableColumn<IncidentalFindingsData, String> cNomenCol;
	@FXML private TableColumn<IncidentalFindingsData, String> cygoCol;
	@FXML private TableColumn<IncidentalFindingsData, String> impactCol;
	@FXML private TableColumn<IncidentalFindingsData, String> rsIdCol;
	@FXML private TableColumn<IncidentalFindingsData, String> mafCol;
	@FXML private TableColumn<IncidentalFindingsData, String> phenoCol;
	@FXML private TableColumn<IncidentalFindingsData, String> moiCol;
	@FXML private TableColumn<IncidentalFindingsData, String> omimIdCol;

	VariantDB varDB = DbConnectionHolder.getInstance().getVariantsDB();
	List<IncidentalFindingsData> findingsDataList = new LinkedList<>();




	@FXML
	private void closeButtonAction () {
		Stage stage = (Stage) closeButton.getScene().getWindow();
		stage.close();
	}



	@FXML
	private void copyButtonAction() {

//		for (IncidentalFindingsData curData : findingsDataList) {
//			
//			
//			
//			
//			
//			
//		}
		copySelectionToClipboard();

//		closeButtonAction();

	}



	private void fillTable() {
		incidentalFindingsTable.getItems().clear();
		incidentalFindingsTable.getItems().addAll(findingsDataList);
	}

	
	
	@SuppressWarnings("rawtypes")
	private void copySelectionToClipboard () {
		
		Map<String, List<String>> outMap = new HashedMap();
		
		for (IncidentalFindingsData curData : findingsDataList) {
			 
//			LinkedList<E>
			
		}
		
		ObservableList<TableColumn<IncidentalFindingsData, ?>> columns = incidentalFindingsTable.getColumns();
		for (Object row : incidentalFindingsTable.getItems()) {
			for (TableColumn column : columns) {
				System.out.println(column.getCellObservableValue(row).getValue());
			}
		}
		
		
//		ObservableList<TableColumn> columns = incidentalFindingsTable.getColumns();
		
		
		
		
		
		
//		incidentalFindingsTable.getSelectionModel().selectAll();
//		ObservableList<TablePosition> posList = incidentalFindingsTable.getSelectionModel().getSelectedCells();
//		posList.stream().forEach(cell -> System.out.println(cell.getColumn()));
//		posList.stream().forEach(cell -> System.out.println(cell.getRow()));
//		
//		int old_r = -1;
//		
//		StringBuilder clipboardString = new StringBuilder();
//		
//		for (TablePosition p : posList) {
//			if (p.getRow() < 0 || p.getColumn() < 0)
//				continue;
//			int r = p.getRow();
//			int c = p.getColumn();
//			Object cell = incidentalFindingsTable.getColumns().get(c).getCellData(r);
//			if (cell == null)
//				cell = "";
//			if (old_r == r)
//				clipboardString.append("\t");
//			else  if (old_r != -1)
//				clipboardString.append("\n");
//			clipboardString.append(cell);
//			old_r = r;
//		}
//		final ClipboardContent content = new ClipboardContent();
//		content.putString(clipboardString.toString());
//		System.out.println(clipboardString);
//		Clipboard.getSystemClipboard().setContent(content);
	}
	
	
	

	private void retrieveVariants(RunInfo runInfo) {
		List<Variant> varList = DbConnectionHolder.getInstance().getVariantsDB().getClinvarPathogenicVariantsByPatientAndRun(runInfo.getPatientInfo(), runInfo);


		for (Variant curVar : varList) {
			IncidentalFindingsData curData = new IncidentalFindingsData();
			Set<String> geneNameSet = new HashSet<>(Arrays.asList(curVar.getVariantId().getAnnotation().getGeneName().split(",")));

			for (String curGene : geneNameSet) {
				curData.setGeneName(curGene);
				curData.setGtType(transformGtType(curVar.getGtType()));
				curData.setpNomen(curVar.getVariantId().getAnnotation().getpNomen());
				curData.setcNomen(curVar.getVariantId().getAnnotation().getcNomen());
				curData.setExon(curVar.getVariantId().getAnnotation().getExon());
				curData.setpNomen(curVar.getVariantId().getAnnotation().getpNomen());
				curData.setRsId(curVar.getVariantId().getAnnotation().getRsId());
				curData.setMaf(curVar.getVariantId().getAnnotation().getGnomadAltFreqAll().toString());


				List<OMIM> omimList = DbConnectionHolder.getInstance().getGeneInfoDB().getOmimInfoByGene(curGene);

				if (omimList.size() > 0) {
					OMIM omim = omimList.get(0);
					curData.setPhenotype(omim.getPhenotypes());
					curData.setPhenoMim(omim.getPhenoMimId());
					curData.setMoi(omim.getFullMoi());
				}
			}
			findingsDataList.add(curData);
		}
	}



	public void init(RunInfo runInfo) {
		retrieveVariants(runInfo);
		fillTable();
	}

	
	
	
	private String transformGtType(int gtType) {

		switch (gtType) {
		case 0:
			return "Homozygot REF";
		case 1: 
			return "heterozygot";
		case 2:
			return "homozygot";
		default: 
			return "";
		}
	}
	
	
	private String newLineOnSemicolon (String string) {
		if (string == null)
			return "";
		
		List<String> splitString = Arrays.asList(Arrays.stream(string.split(";")).filter(e -> e.trim().length() > 0).toArray(String[]::new));
		
		return String.join("\n", splitString);
	}

	
	
	

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		incidentalFindingsTable.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
		incidentalFindingsTable.getSelectionModel().setCellSelectionEnabled(false);
		geneCol.setCellValueFactory((cellData -> new ReadOnlyStringWrapper(newLineOnSemicolon(cellData.getValue().getGeneName()))));
		posCol.setCellValueFactory((cellData -> new ReadOnlyStringWrapper(newLineOnSemicolon(cellData.getValue().getExon()))));
		cNomenCol.setCellValueFactory((cellData -> new ReadOnlyStringWrapper(newLineOnSemicolon(cellData.getValue().getcNomen()))));
		cygoCol.setCellValueFactory((cellData -> new ReadOnlyStringWrapper(newLineOnSemicolon(cellData.getValue().getGtType()))));
		impactCol.setCellValueFactory((cellData -> new ReadOnlyStringWrapper(newLineOnSemicolon(cellData.getValue().getpNomen()))));
		rsIdCol.setCellValueFactory((cellData -> new ReadOnlyStringWrapper(newLineOnSemicolon(cellData.getValue().getRsId()))));
		mafCol.setCellValueFactory((cellData -> new ReadOnlyStringWrapper(newLineOnSemicolon(cellData.getValue().getMaf()))));
		phenoCol.setCellValueFactory((cellData -> new ReadOnlyStringWrapper(newLineOnSemicolon(cellData.getValue().getPhenotype()))));
		moiCol.setCellValueFactory((cellData -> new ReadOnlyStringWrapper(newLineOnSemicolon(cellData.getValue().getMoi()))));
		omimIdCol.setCellValueFactory((cellData -> new ReadOnlyStringWrapper(newLineOnSemicolon(cellData.getValue().getPhenoMim()))));

	}	

	public class IncidentalFindingsData  {

		String geneName = "";
		String exon = "";
		String cNomen = "";
		String gtType = "";
		String pNomen = "";
		String rsId = "";
		String maf = "";
		String phenotype = "";
		String moi = "";
		String phenoMim = "";

		

		public String getGeneName() {
			return geneName;
		}
		public void setGeneName(String geneName) {
			this.geneName = geneName;
		}
		public String getExon() {
			return exon;
		}
		public void setExon(String exon) {
			this.exon = exon;
		}
		public String getcNomen() {
			return cNomen;
		}
		public void setcNomen(String cNomen) {
			this.cNomen = cNomen;
		}
		public String getGtType() {
			return gtType;
		}
		public void setGtType(String gtType) {
			this.gtType = gtType;
		}
		public String getpNomen() {
			return pNomen;
		}
		public void setpNomen(String pNomen) {
			this.pNomen = pNomen;
		}
		public String getMoi() {
			return moi;
		}
		public void setMoi(String moi) {
			this.moi = moi;
		}
		public String getPhenoMim() {
			return phenoMim;
		}
		public void setPhenoMim(String phenoMim) {
			this.phenoMim = phenoMim;
		}
		public String getPhenotype() {
			return phenotype;
		}
		public void setPhenotype(String phenotype) {
			this.phenotype = phenotype;
		}
		public String getRsId() {
			return rsId;
		}
		public void setRsId(String rsId) {
			this.rsId = rsId;
		}
		public String getMaf() {
			return maf;
		}
		public void setMaf(String maf) {
			this.maf = maf;
		}
		
	}


}
