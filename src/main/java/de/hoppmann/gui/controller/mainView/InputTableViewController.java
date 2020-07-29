package de.hoppmann.gui.controller.mainView;

import java.net.URL;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;

import de.hoppmann.dataReadIn.HeaderNaming;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableData;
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
	
	@FXML private TableView<TableData> inputTable;
	@FXML private TableColumn<TableData, Boolean> storeCol;
	@FXML private TableColumn<TableData, Boolean> notesCol;
	@FXML private TableColumn<TableData, String> evidenceCol;
	@FXML private TableColumn<TableData, String> geneCol;
	@FXML private TableColumn<TableData, String> acmgCol;
	@FXML private TableColumn<TableData, String> gNomenCol;
	@FXML private TableColumn<TableData, String> cNomenCol;
	@FXML private TableColumn<TableData, String> pNomenCol;
	@FXML private TableColumn<TableData, String> rsIdCol;
	@FXML private TableColumn<TableData, String> clinVarClinSignifsCol;
	@FXML private TableColumn<TableData, String> clinVarPhenotypesCol;
	@FXML private TableColumn<TableData, String> percentDamagingPredictionsCol;
	@FXML private TableColumn<TableData, String> totalPredictionsCol;
	@FXML private TableColumn<TableData, String> damagingPredictionsCol;
	@FXML private TableColumn<TableData, String> siftScoreCol;
	@FXML private TableColumn<TableData, String> siftPredCol;
	@FXML private TableColumn<TableData, String> polyPhenScoreCol;
	@FXML private TableColumn<TableData, String> polyPhenPredCol;
	@FXML private TableColumn<TableData, String> fathmmScoreCol;
	@FXML private TableColumn<TableData, String> fathmmPredCol;
	@FXML private TableColumn<TableData, String> metaLRScoreCol;
	@FXML private TableColumn<TableData, String> metaLRPredCol;
	@FXML private TableColumn<TableData, String> metaSVMScoreCol;
	@FXML private TableColumn<TableData, String> metaSVMPredCol;
	@FXML private TableColumn<TableData, String> revleScoreCol;
	@FXML private TableColumn<TableData, String> revelPredCol;
	@FXML private TableColumn<TableData, String> caddScoreCol;
	@FXML private TableColumn<TableData, String> caddPredCol;
	@FXML private TableColumn<TableData, String> ssPred15Col;
	@FXML private TableColumn<TableData, String> ssPred45Col;
	@FXML private TableColumn<TableData, String> allSsPredCol;
	@FXML private TableColumn<TableData, String> ssPred15DecCol;
	@FXML private TableColumn<TableData, String> ssPred45DecCol;
	@FXML private TableColumn<TableData, String> gnomadAllCol;
	@FXML private TableColumn<TableData, String> gnomadNFECol;
	@FXML private TableColumn<TableData, String> gnomadAFRCol;
	@FXML private TableColumn<TableData, String> gnomadEASCol;
	@FXML private TableColumn<TableData, String> gnomadSASCol;
	@FXML private TableColumn<TableData, String> startCol;
	@FXML private TableColumn<TableData, String> endCol;
	@FXML private TableColumn<TableData, String> chrCol;
	@FXML private TableColumn<TableData, String> impactSeverityCol;
	@FXML private TableColumn<TableData, String> impactCol;
	@FXML private TableColumn<TableData, String> varTypeCol;
	@FXML private TableColumn<TableData, String> codingEffectCol;
	@FXML private TableColumn<TableData, String> exonCol;
	@FXML private TableColumn<TableData, String> intronCol;
	@FXML private TableColumn<TableData, String> localSpliceEffectCol;
	@FXML private TableColumn<TableData, String> rmskCol;
	@FXML private TableColumn<TableData, String> isConservedCol;
	@FXML private TableColumn<TableData, String> pubmedCol;
	
	
	@FXML private TableColumn<TableData, String> omimGeneIdCol;
	@FXML private TableColumn<TableData, String> omimPhenotypesCol;
	@FXML private TableColumn<TableData, String> omimPhneoIdCol;
	@FXML private TableColumn<TableData, Number> arCol;
	@FXML private TableColumn<TableData, Number> adCol;
	@FXML private TableColumn<TableData, Number> xlrCol;
	@FXML private TableColumn<TableData, Number> xldCol;
	@FXML private TableColumn<TableData, String> fullOmimMoiCol;

	
	@FXML private TableColumn<TableData, String> refSeqIdCol;
	
	
	@FXML private TableColumn<TableData, Number> transcriptLengthCol;
	
	@FXML private TableColumn<TableData, Number> multiplyerCol;

	
	
	
	private List<TableColumn<TableData, ?>> gtColList = new LinkedList<TableColumn<TableData,?>>();
	
	
	
	
	
	
	
	
	
	
	
	
	private void sortColumns (Boolean isMainTable, List<String> columnSortOrder) {
		

		List<TableColumn<TableData, ?>> sortedColumns = new LinkedList<TableColumn<TableData,?>>();
		List<TableColumn<TableData, ?>> origOrder = inputTable.getColumns();
		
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
		
		
		List<TableColumn<TableData, ?>> remainingCol = new LinkedList<TableColumn<TableData,?>>(origOrder);
		remainingCol.removeAll(sortedColumns);
		sortedColumns.addAll(remainingCol);
		
		
		inputTable.getColumns().clear();
		inputTable.getColumns().addAll(sortedColumns);

		for (TableColumn<TableData, ?> col : sortedColumns) {
			if (!columnSortOrder.contains(col.getText())) {
				col.setVisible(false);
			} else {
				col.setVisible(true);
			}
		}
		
	}
	

	
	private void addCol (String colNameToAdd, List<TableColumn<TableData, ?>> sortedColumns) {
		
		for (TableColumn<TableData, ?> curOrigCol : inputTable.getColumns()) {
			if (curOrigCol.getText().matches(colNameToAdd)) {
				sortedColumns.add(curOrigCol);
			}
		}
		
	}
	
	
	
	
	public int fillInputTable(List<String> columnSortOrder) {
		
		InputRepository inputRepo = InputRepository.getInstance();
		int numberofVariants = 0;
		 if (inputRepo.getRowData() == null) {
			 return numberofVariants;
		 }
		
		 
		 inputTable.getItems().clear();
		 
		 for (TableData curRow : inputRepo.getRowData()) {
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
		
		if (inputRepo.getRowData() == null) {
			return numberOfVariants;
		}
		
		
		for (TableData curRow : inputRepo.getRowData()) {
			if (curRow.getIsSelected()) {
				inputTable.getItems().add(curRow);
				numberOfVariants++;
			}
		}
		
		sortColumns(true, columnSortOrder);
		
		return numberOfVariants;
		
	}
	
	
	
	
	public void fillBillingTable(List<String> columSortOrder, List<TableData> billingList) {
		inputTable.getItems().clear();
		sortColumns(false, columSortOrder);
		billingList.stream().forEach(curRow -> inputTable.getItems().add(curRow));
		
	}
	
	
	
	
	public void fillFileMakerTable (List<String> columnSortOrder) {
		InputRepository inputRepo = InputRepository.getInstance();
		
		inputTable.getItems().clear();
		
		if (inputRepo.getRowData() == null) {
			return;
		}
		
		for (TableData curRow : inputRepo.getRowData()) {
			if (curRow.getIsSelected()) {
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
			
			TableColumn<TableData, String> depthCol = new TableColumn<TableData, String>("Depth " + patId);
			depthCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getGtDepth(patId)));
			
			TableColumn<TableData, String> typeCol = new TableColumn<TableData, String>("Type " + patId);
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
		
		
		
		
		
		
		notesCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<TableData,Boolean>, ObservableValue<Boolean>>() {
			@Override
			public ObservableValue<Boolean> call(CellDataFeatures<TableData, Boolean> param) {
				TableData tableData = param.getValue();
				SimpleBooleanProperty  booleanProperty = new SimpleBooleanProperty(tableData.hasNotes());
				return booleanProperty;
			}
		});
		
		notesCol.setCellFactory(new Callback<TableColumn<TableData,Boolean>, TableCell<TableData,Boolean>>() {
			@Override
			public TableCell<TableData, Boolean> call(TableColumn<TableData, Boolean> param) {
				return new TableCell<TableData, Boolean>(){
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
		
		
		
		
		
		storeCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<TableData,Boolean>, ObservableValue<Boolean>>() {
			@Override
			public ObservableValue<Boolean> call(CellDataFeatures<TableData, Boolean> param) {
				TableData tableData = param.getValue();
				SimpleBooleanProperty boolProp = new SimpleBooleanProperty(tableData.getIsSelected());
				boolProp.addListener(new ChangeListener<Boolean>() {
					@Override
					public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue,
							Boolean newValue) {
						tableData.setIsSelected(newValue);
					}
				});
				
				return boolProp;
			}
		});
		storeCol.setCellFactory(col -> new CheckBoxTableCell<TableData, Boolean>());
		storeCol.setEditable(true);
		
		
		evidenceCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getEvidences()));
		geneCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getGene()));
		acmgCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getACMG()));
		gNomenCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getgNomen()));
		cNomenCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getcNomen()));
		pNomenCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getpNomen()));
		rsIdCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getRsId()));
		clinVarClinSignifsCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getClinVarClinSignifs()));
		clinVarPhenotypesCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getClinVarPhenotypes()));
		percentDamagingPredictionsCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getPercentDamagingPredictions()));
		totalPredictionsCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getTotalPredictions()));
		damagingPredictionsCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getDamagingPredictions()));
		siftScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getSiftScore()));
		siftPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getSiftPred()));
		polyPhenScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getPolyPhenScore()));
		polyPhenPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getPolyphenPred()));
		fathmmScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getFathmmScore()));
		fathmmPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getFathmmPred()));
		metaLRScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getMetalrScore()));
		metaLRPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getMetalrPred()));
		metaSVMScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getMetasvmScore()));
		metaSVMPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getMetasvmPred()));
		revleScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getRevelScore()));
		revelPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getRevelPred()));
		caddScoreCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getCaddScore()));
		caddPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getCaddPred()));
		ssPred15Col.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getSSPred15()));
		ssPred45Col.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getSSPred45()));
		allSsPredCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAllSSPred()));
		ssPred15DecCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getSSPred15Dec()));
		ssPred45DecCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getSSPred45Dec()));
		gnomadAllCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getGnomadAll()));
		gnomadNFECol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getGnomadNfe()));
		gnomadAFRCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getGnomadAfr()));
		gnomadEASCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getGnomadEas()));
		gnomadSASCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getGnomadSas()));
		startCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getStart()));
		endCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getEnd()));
		chrCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getChr()));
		impactSeverityCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getImpactSeverity()));
		impactCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getImpact()));
		varTypeCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getVarType()));
		codingEffectCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getCodingEffect()));
		exonCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getExon()));
		intronCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getIntron()));
		localSpliceEffectCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getLocalSpliceEffect()));
		rmskCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getRmsk()));
		isConservedCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getIsConserved()));
		pubmedCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getPubmed()));
		
		
		
		omimGeneIdCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getOmimGeneId()));
		omimPhenotypesCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getOmimPhenotypes()));
		omimPhneoIdCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getOmimPhenoId()));
		arCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getAr()));
		adCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getAd()));
		xlrCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getXlr()));
		xldCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getXld()));
		fullOmimMoiCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getFullMoiAsString()));
		
		transcriptLengthCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getTransLen()));
		
		
		refSeqIdCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getRefSeqId()));
		
		multiplyerCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getGeneMultiplyer()));
		
	}



	public TableView<TableData> getInputTableView() {
		return inputTable;
	}



	public void setInputTableView(TableView<TableData> inputTableView) {
		this.inputTable = inputTableView;
	}

	public List<TableColumn<TableData, ?>> getGtColList() {
		return gtColList;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
