package de.hoppmann.gui.controller.mainView;

import java.net.URL;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;

import de.hoppmann.dataReadIn.HeaderNaming;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;
import javafx.beans.property.ReadOnlyDoubleWrapper;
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
	@FXML private TableColumn<InputRepositoryData, String> chrCol;
	@FXML private TableColumn<InputRepositoryData, Number> startCol;
	@FXML private TableColumn<InputRepositoryData, Number> endCol;
	@FXML private TableColumn<InputRepositoryData, String> refCol;
	@FXML private TableColumn<InputRepositoryData, String> altCol;
	@FXML private TableColumn<InputRepositoryData, Boolean> storeCol;
	@FXML private TableColumn<InputRepositoryData, Boolean> notesCol;
	@FXML private TableColumn<InputRepositoryData, String> evidenceCol;
	
	
	
	private List<TableColumn<InputRepositoryData, ?>> gtColList = new LinkedList<TableColumn<InputRepositoryData,?>>();
	
	
	
	
	// InputRepositoryData
	
	@FXML private TableColumn<InputRepositoryData, Number> percentDamagingPredictionsCol;
	@FXML private TableColumn<InputRepositoryData, Number> totalPredictionsCol;
	@FXML private TableColumn<InputRepositoryData, Number> damagingPredictionsCol;
	@FXML private TableColumn<InputRepositoryData, Number> siftScoreCol;
	@FXML private TableColumn<InputRepositoryData, Number> siftPredCol;
	@FXML private TableColumn<InputRepositoryData, Number> polyPhenScoreCol;
	@FXML private TableColumn<InputRepositoryData, Number> polyPhenPredCol;
	@FXML private TableColumn<InputRepositoryData, Number> fathmmScoreCol;
	@FXML private TableColumn<InputRepositoryData, Number> fathmmPredCol;
	@FXML private TableColumn<InputRepositoryData, Number> metaLRScoreCol;
	@FXML private TableColumn<InputRepositoryData, Number> metaLRPredCol;
	@FXML private TableColumn<InputRepositoryData, Number> metaSVMScoreCol;
	@FXML private TableColumn<InputRepositoryData, Number> metaSVMPredCol;
	@FXML private TableColumn<InputRepositoryData, Number> revleScoreCol;
	@FXML private TableColumn<InputRepositoryData, Number> revelPredCol;
	@FXML private TableColumn<InputRepositoryData, Number> caddScoreCol;
	@FXML private TableColumn<InputRepositoryData, Number> caddPredCol;
	@FXML private TableColumn<InputRepositoryData, Number> ssPred15Col;
	@FXML private TableColumn<InputRepositoryData, Number> ssPred45Col;
	@FXML private TableColumn<InputRepositoryData, Number> allSsPredCol;
	@FXML private TableColumn<InputRepositoryData, Number> ssPred15DecCol;
	@FXML private TableColumn<InputRepositoryData, Number> ssPred45DecCol;
	@FXML private TableColumn<InputRepositoryData, Number> gnomadAllCol;
	@FXML private TableColumn<InputRepositoryData, Number> gnomadNFECol;
	@FXML private TableColumn<InputRepositoryData, Number> gnomadAFRCol;
	@FXML private TableColumn<InputRepositoryData, Number> gnomadEASCol;
	@FXML private TableColumn<InputRepositoryData, Number> gnomadSASCol;

	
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
	
	
	@FXML private TableColumn<InputRepositoryData, Number> omimGeneIdCol;
	@FXML private TableColumn<InputRepositoryData, String> omimPhenotypesCol;
	@FXML private TableColumn<InputRepositoryData, String> omimPhneoIdCol;
	@FXML private TableColumn<InputRepositoryData, Number> arCol;
	@FXML private TableColumn<InputRepositoryData, Number> adCol;
	@FXML private TableColumn<InputRepositoryData, Number> xlrCol;
	@FXML private TableColumn<InputRepositoryData, Number> xldCol;
	@FXML private TableColumn<InputRepositoryData, String> fullOmimMoiCol;

	
	@FXML private TableColumn<InputRepositoryData, String> refSeqIdCol;
	
	
	@FXML private TableColumn<InputRepositoryData, Number> transcriptLengthCol;
	
	
	@FXML private TableColumn<InputRepositoryData, Number> multiplyerCol;

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	private void sortColumns (Boolean isMainTable, List<String> columnSortOrder) {
		

		List<TableColumn<InputRepositoryData, ?>> sortedColumns = new LinkedList<TableColumn<InputRepositoryData,?>>();
		List<TableColumn<InputRepositoryData, ?>> origOrder = inputTable.getColumns();
		
		addCol(HeaderNaming.STORE, sortedColumns);
		addCol(HeaderNaming.NOTES, sortedColumns);
		addCol(HeaderNaming.EVIDENCE, sortedColumns);
		
		for (String curSortOrderCol : columnSortOrder) {
			addCol(curSortOrderCol, sortedColumns);
		}
		
		if (isMainTable) {
			columnSortOrder.add(HeaderNaming.STORE);
			columnSortOrder.add(HeaderNaming.NOTES);
			columnSortOrder.add(HeaderNaming.EVIDENCE);
		}
		
		
		List<TableColumn<InputRepositoryData, ?>> remainingCol = new LinkedList<TableColumn<InputRepositoryData,?>>(origOrder);
		remainingCol.removeAll(sortedColumns);
		sortedColumns.addAll(remainingCol);
		
		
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
			if (curRow.getVariant().getSelected()) {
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
		InputRepository inputRepo = InputRepository.getInstance();
		
		inputTable.getItems().clear();
		
		if (inputRepo.getRowDataList() == null) {
			return;
		}
		
		for (InputRepositoryData curRow : inputRepo.getRowDataList()) {
			if (curRow.getVariant().getSelected()) {
				inputTable.getItems().add(curRow);
			}
		}
		
		sortColumns(false, columnSortOrder);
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
			
			TableColumn<InputRepositoryData, String> depthCol = new TableColumn<InputRepositoryData, String>("Depth " + patId);
			depthCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getVariant().getGtDepth(patId)));
			
			TableColumn<InputRepositoryData, String> typeCol = new TableColumn<InputRepositoryData, String>("Type " + patId);
			typeCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getGtType(patId)));

			inputTable.getColumns().add(depthCol);
			gtColList.add(depthCol);
			inputTable.getColumns().add(typeCol);
			gtColList.add(typeCol);
			
		}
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
				SimpleBooleanProperty  booleanProperty = new SimpleBooleanProperty(tableData.getVariant().hasNotes());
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
				SimpleBooleanProperty boolProp = new SimpleBooleanProperty(data.getVariant().getSelected());
				boolProp.addListener(new ChangeListener<Boolean>() {
					@Override
					public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue,
							Boolean newValue) {
						data.getVariant().setSelected(newValue);
					}
				});
				
				return boolProp;
			}
		});
		storeCol.setCellFactory(col -> new CheckBoxTableCell<InputRepositoryData, Boolean>());
		storeCol.setEditable(true);
		
		
		
		
		// Variant DB
		startCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getVariant().getVariantId().getStart()));
		endCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getVariant().getVariantId().getEnd()));
		chrCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getVariant().getVariantId().getChr()));
		refCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getVariant().getVariantId().getRef()));
		altCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getVariant().getVariantId().getAlt()));

		
		
		
		
//		polyPhenPredCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getAnnotations().getPolyphenPred()));
//		fathmmPredCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getAnnotations().getFathmmPred()));
//		metaLRPredCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getAnnotations().getMetalrPred()));
//		metaSVMPredCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getAnnotations().getMetasvmPred()));
//		revelPredCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getAnnotations().getRevelPred()));
//		caddPredCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getAnnotations().getCaddPred()));

		
		
		// Annotation DB
		
		percentDamagingPredictionsCol.setCellValueFactory(cellData -> new ReadOnlyDoubleWrapper (cellData.getValue().getAnnotations().getPercentDamagingPredictions()));
		totalPredictionsCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getAnnotations().getTotalVariantPredictions()));
		damagingPredictionsCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getAnnotations().getDamagingVariantsPredictions()));
		siftScoreCol.setCellValueFactory(cellData -> new ReadOnlyDoubleWrapper(cellData.getValue().getAnnotations().getSiftScore()));
		polyPhenScoreCol.setCellValueFactory(cellData -> new ReadOnlyDoubleWrapper(cellData.getValue().getAnnotations().getPolyPhenScore()));
		fathmmScoreCol.setCellValueFactory(cellData -> new ReadOnlyDoubleWrapper(cellData.getValue().getAnnotations().getFathmmScore()));
		metaLRScoreCol.setCellValueFactory(cellData -> new ReadOnlyDoubleWrapper(cellData.getValue().getAnnotations().getMetalrScore()));
		metaSVMScoreCol.setCellValueFactory(cellData -> new ReadOnlyDoubleWrapper(cellData.getValue().getAnnotations().getMetaSvmScore()));
		revleScoreCol.setCellValueFactory(cellData -> new ReadOnlyDoubleWrapper(cellData.getValue().getAnnotations().getRevelScore()));
		caddScoreCol.setCellValueFactory(cellData -> new ReadOnlyDoubleWrapper(cellData.getValue().getAnnotations().getCaddScaledScore()));
		ssPred15Col.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getAnnotations().getSsPred15()));
		ssPred45Col.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getAnnotations().getSsPred45()));
		allSsPredCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getAnnotations().getAllSSPredictions()));
		ssPred15DecCol.setCellValueFactory(cellData -> new ReadOnlyDoubleWrapper(cellData.getValue().getAnnotations().getSsPred15()));
		ssPred45DecCol.setCellValueFactory(cellData -> new ReadOnlyDoubleWrapper(cellData.getValue().getAnnotations().getSsPred45()));
		gnomadAllCol.setCellValueFactory(cellData -> new ReadOnlyDoubleWrapper(cellData.getValue().getAnnotations().getGnomadAltFreqAll()));
		gnomadNFECol.setCellValueFactory(cellData -> new ReadOnlyDoubleWrapper(cellData.getValue().getAnnotations().getGnomadAltFreqNfe()));
		gnomadAFRCol.setCellValueFactory(cellData -> new ReadOnlyDoubleWrapper(cellData.getValue().getAnnotations().getGnomadAltFreqAfr()));
		gnomadEASCol.setCellValueFactory(cellData -> new ReadOnlyDoubleWrapper(cellData.getValue().getAnnotations().getGnomadAltFreqEas()));
		gnomadSASCol.setCellValueFactory(cellData -> new ReadOnlyDoubleWrapper(cellData.getValue().getAnnotations().getGnomadAltFreqSas()));
		
		
		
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
		omimGeneIdCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(Integer.valueOf(cellData.getValue().getOmimGeneId())));
		omimPhenotypesCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getOmimPhenotypes()));
		omimPhneoIdCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getOmimPhenoId()));
		arCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getAR()));
		adCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getAD()));
		xlrCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getXLR()));
		xldCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getXLD()));
		fullOmimMoiCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getFullMoiAsString()));
		
		
		
		//CCDS
		transcriptLengthCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getTransLen()));
		
		
		// Calculated
		multiplyerCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getGeneMultiplyer()));
		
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
