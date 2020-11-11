package de.hoppmann.gui.controller.mainView;

import java.net.URL;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;

import de.hoppmann.dataReadIn.HeaderNaming;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;
import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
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

public class InputTableViewController  implements Initializable {
	
	
	
	
	
	//New Columns
	@FXML private TableView<InputRepositoryData> inputTable;
	
	
	
	
	
	
	// Variants Table
	@FXML private TableColumn<InputRepositoryData, Boolean> storeCol;
	@FXML private TableColumn<InputRepositoryData, Boolean> notesCol;
	@FXML private TableColumn<InputRepositoryData, String> evidenceCol;
	@FXML private TableColumn<InputRepositoryData, Boolean> causalCol;
	@FXML private TableColumn<InputRepositoryData, Boolean> artifactCol;
	
	
	
	private List<TableColumn<InputRepositoryData, ?>> gtColList = new LinkedList<TableColumn<InputRepositoryData,?>>();
	
	
	
	
	// InputRepositoryData
	@FXML private TableColumn<InputRepositoryData, String> chrCol;
	@FXML private TableColumn<InputRepositoryData, String> startCol;
	@FXML private TableColumn<InputRepositoryData, String> endCol;
	@FXML private TableColumn<InputRepositoryData, String> refCol;
	@FXML private TableColumn<InputRepositoryData, String> altCol;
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

	
	@FXML private TableColumn<InputRepositoryData, String> geneCol;
	@FXML private TableColumn<InputRepositoryData, String> acmgCol;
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


	
	
	
	
	
	
	
	
	
	
	
	
	
	
	private void sortColumns (Boolean isMainTable, List<String> columnSortOrder) {
		

		List<TableColumn<InputRepositoryData, ?>> sortedColumns = new LinkedList<TableColumn<InputRepositoryData,?>>();
		List<TableColumn<InputRepositoryData, ?>> origOrder = inputTable.getColumns();
		
		
		addCol(HeaderNaming.STORE, sortedColumns);
		addCol(HeaderNaming.NOTES, sortedColumns);
		addCol(HeaderNaming.EVIDENCE, sortedColumns);
		addCol(HeaderNaming.CAUSAL, sortedColumns);
		addCol(HeaderNaming.ARTIFACT, sortedColumns);
		
		for (String curSortOrderCol : columnSortOrder) {
			addCol(curSortOrderCol, sortedColumns);
		}
		
		if (isMainTable) {
			columnSortOrder.add(HeaderNaming.STORE);
			columnSortOrder.add(HeaderNaming.NOTES);
			columnSortOrder.add(HeaderNaming.EVIDENCE);
			columnSortOrder.add(HeaderNaming.ARTIFACT);
			columnSortOrder.add(HeaderNaming.CAUSAL);
		}
		
		
		List<TableColumn<InputRepositoryData, ?>> remainingCol = new LinkedList<TableColumn<InputRepositoryData,?>>(origOrder);
		remainingCol.removeAll(sortedColumns);
		sortedColumns.addAll(remainingCol);
//		for (TableColumn curCol : sortedColumns) {
//			System.out.println(curCol.getId());
//		}
		
		
		inputTable.getColumns().clear();
		inputTable.getColumns().addAll(sortedColumns);

		for (TableColumn<InputRepositoryData, ?> col : sortedColumns) {
			if (!columnSortOrder.contains(col.getText())) {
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
		 
		 sortColumns(true, columnSortOrder);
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
		
		sortColumns(true, columnSortOrder);
		
		return numberOfVariants;
		
	}
	
	
	
	
	public void fillBillingTable(List<String> columSortOrder, List<InputRepositoryData> billingList) {
		inputTable.getItems().clear();
		sortColumns(false, columSortOrder);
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
		
		ObservableList<TablePosition> posList = inputTable.getSelectionModel().getSelectedCells();
		StringBuilder clipboardString = new StringBuilder();
		int oldRow = -1;
		
		for (TablePosition p : posList) {
			int row = p.getRow();
			int col = p.getColumn();
			
			Object cell = inputTable.getColumns().get(col).getCellData(row);
			
			if (cell == null) {
				cell = "";
			}
			
			if (oldRow == row)
				clipboardString.append('\t');
			else if (oldRow != -1)
				clipboardString.append('\n');
			
			clipboardString.append(cell);
			oldRow = row;
		}
		final ClipboardContent content = new ClipboardContent();
		content.putString(clipboardString.toString());
		Clipboard.getSystemClipboard().setContent(content);
	}
	
	
	
	
	
	
	
	public void addGtColumns () {
		
		inputTable.getColumns().removeAll(gtColList);
		
		for (String patId : InputRepository.getInstance().getPatIds()) {
			
			TableColumn<InputRepositoryData, Number> depthCol = new TableColumn<InputRepositoryData, Number>("Depth " + patId);
			depthCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getPatIdVariantsMap().get(patId).getGtDepth())); 
			
			TableColumn<InputRepositoryData, Number> typeCol = new TableColumn<InputRepositoryData, Number>("Type " + patId);
			typeCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getPatIdVariantsMap().get(patId).getGtType()));

			inputTable.getColumns().add(depthCol);
			gtColList.add(depthCol);
			inputTable.getColumns().add(typeCol);
			gtColList.add(typeCol);
			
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
		inputTable.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
		
		final KeyCodeCombination keyCodeCopy = new KeyCodeCombination(KeyCode.C, KeyCodeCombination.CONTROL_ANY);
		inputTable.setOnKeyPressed(event -> {
			if (keyCodeCopy.match(event)) {
				copySelectionToClipboard();
			}
		});
		
		
		
		
		
		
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
		
		
		
		
		artifactCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<InputRepositoryData,Boolean>, ObservableValue<Boolean>>() {
			@Override
			public ObservableValue<Boolean> call(CellDataFeatures<InputRepositoryData, Boolean> param) {
				InputRepositoryData data = param.getValue();
				SimpleBooleanProperty boolProp = new SimpleBooleanProperty(data.getAnnotations().getArtifact());
				boolProp.addListener(new ChangeListener<Boolean>() {
					@Override
					public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue,
							Boolean newValue) {
						data.getAnnotations().setArtifact(newValue);
					}
				});
				return boolProp;
			}
		});
		artifactCol.setCellFactory(col -> new CheckBoxTableCell<InputRepositoryData, Boolean>());
		artifactCol.setEditable(true);
		
		
		
		
		
		causalCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<InputRepositoryData,Boolean>, ObservableValue<Boolean>>() {
			@Override
			public ObservableValue<Boolean> call(CellDataFeatures<InputRepositoryData, Boolean> param) {
				InputRepositoryData data = param.getValue();
				SimpleBooleanProperty boolProp = new SimpleBooleanProperty(data.getAnnotations().getCausal());
				boolProp.addListener(new ChangeListener<Boolean>() {
					@Override
					public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue,
							Boolean newValue) {
						data.getAnnotations().setCausal(newValue);
					}
				});
				return boolProp;
			}
		});
		causalCol.setCellFactory(col -> new CheckBoxTableCell<InputRepositoryData, Boolean>());
		causalCol.setEditable(true);
		
		
		
		
		
		// Variant DB
		startCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getAnnotations().getAnnotationId().getStart())));
		endCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getAnnotations().getAnnotationId().getEnd())));
		chrCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getAnnotationId().getChr()));
		refCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getAnnotationId().getRef()));
		altCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getAnnotationId().getAlt()));

		
		
		
		siftPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getSiftPred()));
		polyPhenPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getPolyPhenPred()));
		fathmmPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getFathmmPred()));
		metaLRPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getMetaLrPred()));
		metaSVMPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getMetaSvmPred()));
		revelPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getRevelPred()));
		caddPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getCaddPred()));

		
		
		// Annotation DB
		
		percentDamagingPredictionsCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotations().getPercentDamagingPredictions())));
		percentDamagingPredictionsCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotations().getPercentDamagingPredictions())));
		totalPredictionsCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getAnnotations().getTotalVariantPredictions())));
		damagingPredictionsCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getAnnotations().getDamagingVariantsPredictions())));
		siftScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotations().getSiftScore())));
		polyPhenScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotations().getPolyPhenScore())));
		fathmmScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotations().getFathmmScore())));
		metaLRScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotations().getMetaLrScore())));
		metaSVMScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotations().getMetaSvmScore())));
		revleScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotations().getRevelScore())));
		caddScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotations().getCaddScaledScore())));
		ssPred15Col.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getAnnotations().getSsPred15())));
		ssPred45Col.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getAnnotations().getSsPred45())));
		allSsPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getAnnotations().getAllSSPredictions())));
		ssPred15DecCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotations().getSsPred15Dec())));
		ssPred45DecCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotations().getSsPred45Dec())));
		gnomadAllCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotations().getGnomadAltFreqAll())));
		gnomadAllCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotations().getGnomadAltFreqAll())));
		gnomadNFECol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotations().getGnomadAltFreqNfe())));
		gnomadAFRCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotations().getGnomadAltFreqAfr())));
		gnomadEASCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotations().getGnomadAltFreqEas())));
		gnomadSASCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(doubleToString(cellData.getValue().getAnnotations().getGnomadAltFreqSas())));
		
		
		
		evidenceCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getEvidences()));
		geneCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getGeneName()));
		acmgCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getAcmg()));
		gNomenCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getgNomen()));
		cNomenCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getcNomen()));
		pNomenCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getpNomen()));
		rsIdCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getRsId()));
		clinVarClinSignifsCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getClinVarSIgnificance()));
		clinVarPhenotypesCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getClinVarPhenotypes()));
		impactSeverityCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getImpactSeverity()));
		impactCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getImpact()));
		varTypeCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getVarType()));
		codingEffectCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getCodingEffect()));
		exonCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getExon()));
		intronCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getIntron()));
		localSpliceEffectCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getLocalSpliceEffect()));
		rmskCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getRmsk()));
		isConservedCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getIsConserved()));
		pubmedCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getPubmedId()));
		refSeqIdCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAnnotations().getRefSeqId()));

		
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
		
		
		// Calculated
		multiplyerCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(intToString(cellData.getValue().getGeneMultiplyer())));
		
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
