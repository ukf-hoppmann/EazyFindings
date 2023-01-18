package de.hoppmann.gui.controller.mainView;

import java.net.URL;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;

import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;
import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.TablePosition;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.util.Callback;

public class InputTableViewController extends MainViewController implements Initializable{





	//New Columns
	@FXML private TableView<InputRepositoryData> inputTable;

	// Variants Table
	@FXML private TableColumn<InputRepositoryData, Boolean> storeCol;
	@FXML private TableColumn<InputRepositoryData, Boolean> notesCol;
	@FXML private TableColumn<InputRepositoryData, String> evidenceCol;
	@FXML private TableColumn<InputRepositoryData, String> ownMafCol;
	@FXML private TableColumn<InputRepositoryData, Boolean> artifactCol;
	@FXML private TableColumn<InputRepositoryData, Boolean> causalCol;



	private List<TableColumn<InputRepositoryData, ?>> gtColList = new LinkedList<TableColumn<InputRepositoryData,?>>();




	//// InputRepositoryData
	// variant defining 
	@FXML private TableColumn<InputRepositoryData, String> chrCol;
	@FXML private TableColumn<InputRepositoryData, String> startCol;
	@FXML private TableColumn<InputRepositoryData, String> endCol;
	@FXML private TableColumn<InputRepositoryData, String> refCol;
	@FXML private TableColumn<InputRepositoryData, String> altCol;


	// annotations
	@FXML private TableColumn<InputRepositoryData, String> percentDamagingPredictionsCol;
	@FXML private TableColumn<InputRepositoryData, String> totalPredictionsCol;
	@FXML private TableColumn<InputRepositoryData, String> damagingPredictionsCol;
	@FXML private TableColumn<InputRepositoryData, String> siftScoreCol;
	@FXML private TableColumn<InputRepositoryData, String> siftPredCol;
	@FXML private TableColumn<InputRepositoryData, String> polyPhenScoreCol;
	@FXML private TableColumn<InputRepositoryData, String> polyPhenPredCol;
	@FXML private TableColumn<InputRepositoryData, String> fathmmScoreCol;
	@FXML private TableColumn<InputRepositoryData, String> fathmmPredCol;
	@FXML private TableColumn<InputRepositoryData, String> metaLRScoreCol;
	@FXML private TableColumn<InputRepositoryData, String> metaLRPredCol;
	@FXML private TableColumn<InputRepositoryData, String> metaSVMScoreCol;
	@FXML private TableColumn<InputRepositoryData, String> metaSVMPredCol;
	@FXML private TableColumn<InputRepositoryData, String> revleScoreCol;
	@FXML private TableColumn<InputRepositoryData, String> revelPredCol;
	@FXML private TableColumn<InputRepositoryData, String> caddScoreCol;
	@FXML private TableColumn<InputRepositoryData, String> caddPredCol;
	@FXML private TableColumn<InputRepositoryData, String> ssPred15Col;
	@FXML private TableColumn<InputRepositoryData, String> ssPred45Col;
	@FXML private TableColumn<InputRepositoryData, String> allSsPredCol;
	@FXML private TableColumn<InputRepositoryData, String> ssPred15DecCol;
	@FXML private TableColumn<InputRepositoryData, String> ssPred45DecCol;
	@FXML private TableColumn<InputRepositoryData, String> gnomadAllCol;
	@FXML private TableColumn<InputRepositoryData, String> gnomadNFECol;
	@FXML private TableColumn<InputRepositoryData, String> gnomadAFRCol;
	@FXML private TableColumn<InputRepositoryData, String> gnomadEASCol;
	@FXML private TableColumn<InputRepositoryData, String> gnomadSASCol;
	@FXML private TableColumn<InputRepositoryData, String> gnomadHetCountCol;
	@FXML private TableColumn<InputRepositoryData, String> gnomadHomCountCol;


	@FXML private TableColumn<InputRepositoryData, String> geneCol;
	@FXML private TableColumn<InputRepositoryData, String> acmgCol;
	@FXML private TableColumn<InputRepositoryData, String> acmgEvidenceCol;
	@FXML private TableColumn<InputRepositoryData, String> gNomenCol;
	@FXML private TableColumn<InputRepositoryData, String> cNomenCol;
	@FXML private TableColumn<InputRepositoryData, String> pNomenCol;
	@FXML private TableColumn<InputRepositoryData, String> rsIdCol;
	@FXML private TableColumn<InputRepositoryData, String> clinVarClinSignifsCol;
	@FXML private TableColumn<InputRepositoryData, String> clinVarPhenotypesCol;
	@FXML private TableColumn<InputRepositoryData, String> impactSeverityCol;
	@FXML private TableColumn<InputRepositoryData, String> impactCol;
	@FXML private TableColumn<InputRepositoryData, String> varTypeCol;
	@FXML private TableColumn<InputRepositoryData, String> codingEffectCol;
	@FXML private TableColumn<InputRepositoryData, String> exonCol;
	@FXML private TableColumn<InputRepositoryData, String> intronCol;
	@FXML private TableColumn<InputRepositoryData, String> localSpliceEffectCol;
	@FXML private TableColumn<InputRepositoryData, String> rmskCol;
	@FXML private TableColumn<InputRepositoryData, String> isConservedCol;
	@FXML private TableColumn<InputRepositoryData, String> pubmedCol;


	@FXML private TableColumn<InputRepositoryData, String> omimGeneIdCol;
	@FXML private TableColumn<InputRepositoryData, String> omimPhenotypesCol;
	@FXML private TableColumn<InputRepositoryData, String> omimPhneoIdCol;
	@FXML private TableColumn<InputRepositoryData, String> arCol;
	@FXML private TableColumn<InputRepositoryData, String> adCol;
	@FXML private TableColumn<InputRepositoryData, String> xlrCol;
	@FXML private TableColumn<InputRepositoryData, String> xldCol;
	@FXML private TableColumn<InputRepositoryData, String> fullOmimMoiCol;


	@FXML private TableColumn<InputRepositoryData, String> refSeqIdCol;


	@FXML private TableColumn<InputRepositoryData, String> transcriptLengthCol;


	@FXML private TableColumn<InputRepositoryData, String> multiplyerCol;
	
	@FXML private TableColumn<InputRepositoryData, Integer> evidenceScoreCol; 
















	private void sortColumns ( List<String> columnSortOrder) {


		List<TableColumn<InputRepositoryData, ?>> sortedColumns = new LinkedList<TableColumn<InputRepositoryData,?>>();
		List<TableColumn<InputRepositoryData, ?>> origOrder = inputTable.getColumns();
		

		for (String curSortOrderCol : columnSortOrder) {
			addCol(curSortOrderCol, sortedColumns);
		}



		List<TableColumn<InputRepositoryData, ?>> remainingCol = new LinkedList<TableColumn<InputRepositoryData,?>>(origOrder);
		remainingCol.removeAll(sortedColumns);
		sortedColumns.addAll(remainingCol);
		
		inputTable.getColumns().clear();
		inputTable.getColumns().addAll(sortedColumns);
		
		for (TableColumn<InputRepositoryData, ?> col : sortedColumns) {
			if (!columnSortOrder.contains(col.getText()) && !gtColList.contains(col)) {
				col.setVisible(false);
			} else {
				col.setVisible(true);
			}
		}

	}



	private void addCol (String colNameToAdd, List<TableColumn<InputRepositoryData, ?>> sortedColumns) {
		for (TableColumn<InputRepositoryData, ?> curOrigCol : inputTable.getColumns()) {
			if (curOrigCol.getText().matches(colNameToAdd)) {
				sortedColumns.add(curOrigCol);
			}
		}

	}




	public int fillInputTable(List<String> columnSortOrder) {

		InputRepository inputRepo = InputRepository.getInstance();
		int numberofVariants = 0;
		if (inputRepo.getRowDataList() == null) {
			return numberofVariants;
		}


		inputTable.getItems().clear();

		for (InputRepositoryData curRow : inputRepo.getRowDataList()) {
			if (curRow.getKeep()) {
				inputTable.getItems().add(curRow);
				numberofVariants++;
			}
		}

		sortColumns( columnSortOrder);
		return numberofVariants;
	}







	public int fillFindingsTable (List<String> columnSortOrder) {
		int numberOfVariants = 0;
		InputRepository inputRepo = InputRepository.getInstance();

		inputTable.getItems().clear();

		if (inputRepo.getRowDataList() == null) {
			return numberOfVariants;
		}


		for (InputRepositoryData curRow : inputRepo.getRowDataList()) {
			if (curRow.getSelected()) {
				inputTable.getItems().add(curRow);
				numberOfVariants++;
			}
		}

		sortColumns(columnSortOrder);

		return numberOfVariants;

	}




	public void fillBillingTable(List<String> columSortOrder, List<InputRepositoryData> billingList) {
		inputTable.getItems().clear();
		sortColumns(columSortOrder);
		billingList.stream().forEach(curRow -> inputTable.getItems().add(curRow));

	}




	public void fillFileMakerTable (List<String> columnSortOrder) {
		//		InputRepository inputRepo = InputRepository.getInstance();
		//		
		//		inputTable.getItems().clear();
		//		
		//		if (inputRepo.getRowDataList() == null) {
		//			return;
		//		}
		//		
		//		for (InputRepositoryData curRow : inputRepo.getRowDataList()) {
		//			if (curRow.getVariantList().getSelected()) {
		//				inputTable.getItems().add(curRow);
		//			}
		//		}
		//		
		//		sortColumns(false, columnSortOrder);
	}






	@SuppressWarnings("rawtypes")
	private void copySelectionToClipboard () {
//		System.out.println("I'm Here");

		ObservableList<TablePosition> posList = inputTable.getSelectionModel().getSelectedCells();
		int old_r = -1;
		
		StringBuilder clipboardString = new StringBuilder();
		
		for (TablePosition p : posList) {
			int r = p.getRow();
			int c = p.getColumn();
			Object cell = inputTable.getColumns().get(c).getCellData(r);
			if (cell == null)
				cell = "";
			if (old_r == r)
				clipboardString.append("\t");
			else  if (old_r != -1)
				clipboardString.append("\n");
			clipboardString.append(cell);
			old_r = r;
		}
		final ClipboardContent content = new ClipboardContent();
		content.putString(clipboardString.toString());
		Clipboard.getSystemClipboard().setContent(content);
//		System.out.println(content.getString());
	}






	@SuppressWarnings({ "rawtypes", "unchecked" })
	public void addGtColumns () {

		inputTable.getColumns().removeAll(gtColList);
		List<TableColumn> depthList = new LinkedList<>();
		List<TableColumn> typeList = new LinkedList<>();

		for (String patId : InputRepository.getInstance().getPatIds()) {

			TableColumn<InputRepositoryData, Number> depthCol = new TableColumn<InputRepositoryData, Number>("Depth " + patId);
			depthCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getPatIdVariantsMap().get(patId).getGtDepth()));

			TableColumn<InputRepositoryData, Number> typeCol = new TableColumn<InputRepositoryData, Number>("Type " + patId);
			typeCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getPatIdVariantsMap().get(patId).getGtType()));

			depthList.add(depthCol);
			typeList.add(typeCol);
			gtColList.add(depthCol);
			gtColList.add(typeCol);

		}

		for (TableColumn curCol : typeList) {
			curCol.setVisible(true);
			inputTable.getColumns().add(curCol);
		}
		for (TableColumn curCol : depthList) {
			curCol.setVisible(true);
			inputTable.getColumns().add(curCol);
		}

	}





	private String doubleToString (Double d) {
		if (d == null)
			return "";
		else 
			return d.toString();
	}


	private String intToString (Integer i) {
		if (i == null)
			return "";
		else
			return i.toString();
	}






	@Override
	public void initialize(URL location, ResourceBundle resources) {

		inputTable.setEditable(true);
		inputTable.getSelectionModel().setCellSelectionEnabled(true);
		inputTable.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

		final KeyCodeCombination keyCodeCopy = new KeyCodeCombination(KeyCode.C, KeyCodeCombination.CONTROL_ANY);
		

		inputTable.setOnKeyPressed(event -> {
			if (keyCodeCopy.match(event)) {
				copySelectionToClipboard();
			}
		});
		
		
		
		
		MenuItem item = new MenuItem("Copy");
		item.setOnAction(event -> copySelectionToClipboard());
		ContextMenu menu = new ContextMenu();
		menu.getItems().add(item);
		inputTable.setContextMenu(menu);
		
		
		




		notesCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<InputRepositoryData,Boolean>, ObservableValue<Boolean>>() {
			@Override
			public ObservableValue<Boolean> call(CellDataFeatures<InputRepositoryData, Boolean> param) {
				InputRepositoryData tableData = param.getValue();
				SimpleBooleanProperty  booleanProperty = new SimpleBooleanProperty(tableData.hasNotes());
				return booleanProperty;
			}
		});

		notesCol.setCellFactory(new Callback<TableColumn<InputRepositoryData,Boolean>, TableCell<InputRepositoryData,Boolean>>() {
			@Override
			public TableCell<InputRepositoryData, Boolean> call(TableColumn<InputRepositoryData, Boolean> param) {
				return new TableCell<InputRepositoryData, Boolean>(){
					@Override
					protected void updateItem(Boolean item, boolean empty) {
						super.updateItem(item, empty);

						if (item == null || !item) {
							setText("");
							setStyle("");
						} else if (item) {
							setStyle("-fx-background-color: green");
						}
					}
				};
			}
		});




		storeCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<InputRepositoryData,Boolean>, ObservableValue<Boolean>>() {
			@Override
			public ObservableValue<Boolean> call(CellDataFeatures<InputRepositoryData, Boolean> param) {
				InputRepositoryData data = param.getValue();
				SimpleBooleanProperty boolProp = new SimpleBooleanProperty(data.getSelected());
				boolProp.addListener(new ChangeListener<Boolean>() {
					@Override
					public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue,
							Boolean newValue) {
						data.setSelected(newValue);
					}
				});
				return boolProp;
			}
		});
		storeCol.setCellFactory(col -> new CheckBoxTableCell<InputRepositoryData, Boolean>());
		storeCol.setEditable(true);




		// Variant DB
		startCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getAnnotation().getAnnotationId().getStart())));
		endCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getAnnotation().getAnnotationId().getEnd())));
		chrCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getAnnotationId().getChr()));
		refCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getAnnotationId().getRef()));
		altCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getAnnotationId().getAlt()));




		siftPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getSiftPred()));
		polyPhenPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getPolyPhenPred()));
		fathmmPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getFathmmPred()));
		metaLRPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getMetaLrPred()));
		metaSVMPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getMetaSvmPred()));
		revelPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getRevelPred()));
		caddPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getCaddPred()));



		// Annotation DB

		percentDamagingPredictionsCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotation().getPercentDamagingPredictions())));
		percentDamagingPredictionsCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotation().getPercentDamagingPredictions())));
		totalPredictionsCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getAnnotation().getTotalVariantPredictions())));
		damagingPredictionsCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getAnnotation().getDamagingVariantsPredictions())));
		siftScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotation().getSiftScore())));
		polyPhenScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotation().getPolyPhenScore())));
		fathmmScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotation().getFathmmScore())));
		metaLRScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotation().getMetaLrScore())));
		metaSVMScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotation().getMetaSvmScore())));
		revleScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotation().getRevelScore())));
		caddScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotation().getCaddScaledScore())));
		ssPred15Col.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getAnnotation().getSsPred15())));
		ssPred45Col.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getAnnotation().getSsPred45())));
		allSsPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getAnnotation().getAllSSPredictions())));
		ssPred15DecCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotation().getSsPred15Dec())));
		ssPred45DecCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotation().getSsPred45Dec())));
		gnomadAllCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotation().getGnomadAltFreqAll())));
		gnomadAllCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotation().getGnomadAltFreqAll())));
		gnomadNFECol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotation().getGnomadAltFreqNfe())));
		gnomadAFRCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotation().getGnomadAltFreqAfr())));
		gnomadEASCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotation().getGnomadAltFreqEas())));
		gnomadSASCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotation().getGnomadAltFreqSas())));
		gnomadHetCountCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getAnnotation().getGnomadHetCount())));
		gnomadHomCountCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getAnnotation().getGnomadHomCount())));


		evidenceCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getEvidences()));
		geneCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getGeneName()));
		acmgCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getAcmg()));
		acmgEvidenceCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getAnnotation().getAcmgEvidence()));
		gNomenCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getgNomen()));
		cNomenCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getcNomen()));
		pNomenCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getpNomen()));
		rsIdCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getRsId()));
		clinVarClinSignifsCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getClinVarSignificance()));
		clinVarPhenotypesCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getClinVarPhenotypes()));
		impactSeverityCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getImpactSeverity()));
		impactCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getImpact()));
		varTypeCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getVarType()));
		codingEffectCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getCodingEffect()));
		exonCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getExon()));
		intronCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getIntron()));
		localSpliceEffectCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getLocalSpliceEffect()));
		rmskCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getRmsk()));
		isConservedCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getIsConserved()));
		pubmedCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotation().getPubmedId()));


		// OMIM
		omimGeneIdCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getOmimGeneId()));
		omimPhenotypesCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getOmimPhenotypes()));
		omimPhneoIdCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getOmimPhenoId()));
		arCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getAR())));
		adCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getAD())));
		xlrCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getXLR())));
		xldCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getXLD())));
		fullOmimMoiCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getFullMoiAsString()));



		//CCDS
		transcriptLengthCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getTransLen())));
		refSeqIdCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getRefSeqId()));


		// Calculated
		multiplyerCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getGeneMultiplyer())));
		ownMafCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotation().getOwnMaf())));
//		evidenceScoreCol.setCellValueFactory(new PropertyValueFactory<InputRepositoryData, Integer>("evidenceScore"));
//		evidenceScoreCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getEvidenceScore()));
		evidenceScoreCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<InputRepositoryData,Integer>, ObservableValue<Integer>>() {
			@Override
			public ObservableValue<Integer> call(CellDataFeatures<InputRepositoryData, Integer> param) {
				return new SimpleObjectProperty<>(param.getValue().getEvidenceScore());
			}
		
		});

	}



	public TableView<InputRepositoryData> getInputTableView() {
		return inputTable;
	}



	public void setInputTableView(TableView<InputRepositoryData> inputTableView) {
		this.inputTable = inputTableView;
	}
	

	public List<TableColumn<InputRepositoryData, ?>> getGtColList() {
		return gtColList;
	}
















}
