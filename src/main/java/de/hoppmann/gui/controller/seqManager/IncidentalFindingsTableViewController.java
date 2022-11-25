package de.hoppmann.gui.controller.seqManager;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Set;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import de.hoppmann.databases.dataDB.variants.Variant;
import de.hoppmann.databases.dataDB.variants.VariantDB;
import de.hoppmann.databases.geneInfoDB.OMIM;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.FileChooser;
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
	@FXML private TableColumn<IncidentalFindingsData, String> clinvarCol;

	VariantDB varDB = DbConnectionHolder.getInstance().getVariantsDB();
	List<IncidentalFindingsData> findingsDataList = new LinkedList<>();




	@FXML
	private void closeButtonAction () {
		Stage stage = (Stage) closeButton.getScene().getWindow();
		stage.close();
	}



	@FXML
	private void exportButtonAction() {

		toCsv();

	}



	private void fillTable() {
		incidentalFindingsTable.getItems().clear();
		incidentalFindingsTable.getItems().addAll(findingsDataList);
	}

	

	
	
	
	
	
	private void toCsv () {
		
		List<String> listOfLines = new LinkedList<>();
		
		
		List<String> line = new LinkedList<>();
		line.add("\"Gen\"");
		line.add("\"Position\"");
		line.add("\"Sequenzveränderung\"");
		line.add("\"Auswirkung\"");
		line.add("\"db-SNP ID\nMAF\"");
		line.add("\"Phänotyp\"");
		line.add("\"Erbgang\"");
		line.add("\"OMIM Referenz\"");
		line.add("\"ClinVar\"");
		
		listOfLines.add(String.join(";", line));
		
		
		for (IncidentalFindingsData curData : findingsDataList) {
			line = new LinkedList<String>();
			line.add("\"" + newLineOnSeperator(curData.getGeneName()) + "\"");
			line.add("\"" + newLineOnSeperator(curData.getExon()) + "\"");
			line.add("\"" + newLineOnSeperator(curData.getcNomen()) + "\n" + curData.getGtType() + "\"");
			line.add("\"" + newLineOnSeperator(curData.getpNomen()) + "\"");
			line.add("\"" + newLineOnSeperator(curData.rsId) + "\n" + curData.getMaf() + "\"");
			line.add("\"" + newLineOnSeperator(curData.phenotype) + "\"");
			line.add("\"" + newLineOnSeperator(curData.moi) + "\"");
			line.add("\"" + newLineOnSeperator(curData.phenoMim) + "\"");
			line.add("\"" + newLineOnSeperator(curData.clinVar) + "\"");
			
			listOfLines.add(String.join(";", line));
		}
		
		FileChooser chooser = new FileChooser();
		chooser.setInitialFileName("incidentalFindings_Export.csv");
		File fileOut = chooser.showSaveDialog(new Stage());
		
		if (fileOut != null) {

			
			try {
				BufferedWriter writer = new BufferedWriter(new FileWriter(fileOut));
				writer.write(String.join("\n", listOfLines));
				writer.close();
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			
		}
		
		
		
	}
	
	
	private String doubleToString(Double doubleToCheck) {
		
		if (doubleToCheck != null) {
			return doubleToCheck.toString();
		} else {
			return "";
		}
		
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
				curData.setMaf(doubleToString(curVar.getVariantId().getAnnotation().getGnomadAltFreqAll()));
				curData.setClinVar(curVar.getVariantId().getAnnotation().getClinVarSignificance());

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
		System.out.println(runInfo);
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
	
	
	private String newLineOnSeperator (String string) {
		if (string == null)
			return "";
		
		List<String> splitString = Arrays.asList(Arrays.stream(string.split("[;|]")).filter(e -> e.trim().length() > 0).toArray(String[]::new));
		
		return String.join("\n", splitString);
	}

	
	
	

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		incidentalFindingsTable.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
		incidentalFindingsTable.getSelectionModel().setCellSelectionEnabled(false);
		geneCol.setCellValueFactory((cellData -> new ReadOnlyStringWrapper(newLineOnSeperator(cellData.getValue().getGeneName()))));
		posCol.setCellValueFactory((cellData -> new ReadOnlyStringWrapper(newLineOnSeperator(cellData.getValue().getExon()))));
		cNomenCol.setCellValueFactory((cellData -> new ReadOnlyStringWrapper(newLineOnSeperator(cellData.getValue().getcNomen()))));
		cygoCol.setCellValueFactory((cellData -> new ReadOnlyStringWrapper(newLineOnSeperator(cellData.getValue().getGtType()))));
		impactCol.setCellValueFactory((cellData -> new ReadOnlyStringWrapper(newLineOnSeperator(cellData.getValue().getpNomen()))));
		rsIdCol.setCellValueFactory((cellData -> new ReadOnlyStringWrapper(newLineOnSeperator(cellData.getValue().getRsId()))));
		mafCol.setCellValueFactory((cellData -> new ReadOnlyStringWrapper(newLineOnSeperator(cellData.getValue().getMaf()))));
		phenoCol.setCellValueFactory((cellData -> new ReadOnlyStringWrapper(newLineOnSeperator(cellData.getValue().getPhenotype()))));
		moiCol.setCellValueFactory((cellData -> new ReadOnlyStringWrapper(newLineOnSeperator(cellData.getValue().getMoi()))));
		omimIdCol.setCellValueFactory((cellData -> new ReadOnlyStringWrapper(newLineOnSeperator(cellData.getValue().getPhenoMim()))));
		clinvarCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(newLineOnSeperator(cellData.getValue().getClinVar())));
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
		String clinVar = "";

		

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
		public String getClinVar() {
			return clinVar;
		}
		public void setClinVar(String clinVar) {
			this.clinVar = clinVar;
		}
		
	}


}
