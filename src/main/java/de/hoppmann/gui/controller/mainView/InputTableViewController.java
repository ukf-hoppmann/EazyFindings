package de.hoppmann.gui.controller.mainView;

import java.net.URL;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;

import de.hoppmann.dataReadIn.TableHeaderNaming;
import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableDataNew;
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
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.util.Callback;

public class InputTableViewController  implements Initializable {
	
	@FXML private TableView<TableDataNew> inputTable;
	@FXML private TableColumn<TableDataNew, Boolean> storeCol;
	@FXML private TableColumn<TableDataNew, Boolean> notesCol;
	@FXML private TableColumn<TableDataNew, String> evidenceCol;
	@FXML private TableColumn<TableDataNew, String> geneCol;
	@FXML private TableColumn<TableDataNew, String> omimCol;
	@FXML private TableColumn<TableDataNew, String> acmgCol;
	@FXML private TableColumn<TableDataNew, String> gNomenCol;
	@FXML private TableColumn<TableDataNew, String> cNomenCol;
	@FXML private TableColumn<TableDataNew, String> pNomenCol;
	@FXML private TableColumn<TableDataNew, String> rsIdCol;
	@FXML private TableColumn<TableDataNew, String> clinVarClinSignifsCol;
	@FXML private TableColumn<TableDataNew, String> clinVarPhenotypesCol;
	@FXML private TableColumn<TableDataNew, String> percentDamagingPredictionsCol;
	@FXML private TableColumn<TableDataNew, String> totalPredictionsCol;
	@FXML private TableColumn<TableDataNew, String> damagingPredictionsCol;
	@FXML private TableColumn<TableDataNew, String> siftScoreCol;
	@FXML private TableColumn<TableDataNew, String> siftPredCol;
	@FXML private TableColumn<TableDataNew, String> polyPhenScoreCol;
	@FXML private TableColumn<TableDataNew, String> polyPhenPredCol;
	@FXML private TableColumn<TableDataNew, String> fathmmScoreCol;
	@FXML private TableColumn<TableDataNew, String> fathmmPredCol;
	@FXML private TableColumn<TableDataNew, String> metaLRScoreCol;
	@FXML private TableColumn<TableDataNew, String> metaLRPredCol;
	@FXML private TableColumn<TableDataNew, String> metaSVMScoreCol;
	@FXML private TableColumn<TableDataNew, String> metaSVMPredCol;
	@FXML private TableColumn<TableDataNew, String> revleScoreCol;
	@FXML private TableColumn<TableDataNew, String> revelPredCol;
	@FXML private TableColumn<TableDataNew, String> caddScoreCol;
	@FXML private TableColumn<TableDataNew, String> caddPredCol;
	@FXML private TableColumn<TableDataNew, String> ssPred15Col;
	@FXML private TableColumn<TableDataNew, String> ssPred45Col;
	@FXML private TableColumn<TableDataNew, String> allSsPredCol;
	@FXML private TableColumn<TableDataNew, String> ssPred15DecCol;
	@FXML private TableColumn<TableDataNew, String> ssPred45DecCol;
	@FXML private TableColumn<TableDataNew, String> gnomadAllCol;
	@FXML private TableColumn<TableDataNew, String> gnomadNFECol;
	@FXML private TableColumn<TableDataNew, String> gnomadAFRCol;
	@FXML private TableColumn<TableDataNew, String> gnomadEASCol;
	@FXML private TableColumn<TableDataNew, String> gnomadSASCol;
	@FXML private TableColumn<TableDataNew, String> startCol;
	@FXML private TableColumn<TableDataNew, String> endCol;
	@FXML private TableColumn<TableDataNew, String> chrCol;
	@FXML private TableColumn<TableDataNew, String> impactSeverityCol;
	@FXML private TableColumn<TableDataNew, String> impactCol;
	@FXML private TableColumn<TableDataNew, String> varTypeCol;
	@FXML private TableColumn<TableDataNew, String> codingEffectCol;
	@FXML private TableColumn<TableDataNew, String> exonCol;
	@FXML private TableColumn<TableDataNew, String> intronCol;
	@FXML private TableColumn<TableDataNew, String> transcriptLengthCol;
	@FXML private TableColumn<TableDataNew, String> localSpliceEffectCol;
	@FXML private TableColumn<TableDataNew, String> rmskCol;
	@FXML private TableColumn<TableDataNew, String> isConservedCol;
	@FXML private TableColumn<TableDataNew, String> pubmedCol;
	@FXML private TableColumn<TableDataNew, Number> arCol;
	@FXML private TableColumn<TableDataNew, Number> adCol;
	@FXML private TableColumn<TableDataNew, Number> xlrCol;
	@FXML private TableColumn<TableDataNew, Number> xldCol;
	
	private List<TableColumn<TableDataNew, ?>> gtColList = new LinkedList<TableColumn<TableDataNew,?>>();
	
	
	
	
	
	
	
	
	
	
	
	
	private void sortColumns () {
		

		List<String> sortOrder = DbConnectionHolder.getConfigDB().getUser().getVisibleColumns();
		List<TableColumn<TableDataNew, ?>> sortedColumns = new LinkedList<TableColumn<TableDataNew,?>>();
		List<TableColumn<TableDataNew, ?>> origOrder = inputTable.getColumns();
		
		addCol(TableHeaderNaming.STORE, sortedColumns);
		addCol(TableHeaderNaming.NOTES, sortedColumns);
		addCol(TableHeaderNaming.EVIDENCE, sortedColumns);
		
		for (String curSortOrderCol : sortOrder) {
			addCol(curSortOrderCol, sortedColumns);
		}
		
		sortOrder.add(TableHeaderNaming.STORE);
		sortOrder.add(TableHeaderNaming.NOTES);
		sortOrder.add(TableHeaderNaming.EVIDENCE);
		
		List<TableColumn<TableDataNew, ?>> remainingCol = new LinkedList<TableColumn<TableDataNew,?>>(origOrder);
		remainingCol.removeAll(sortedColumns);
		sortedColumns.addAll(remainingCol);

		inputTable.getColumns().clear();
		inputTable.getColumns().addAll(sortedColumns);

		for (TableColumn<TableDataNew, ?> col : sortedColumns) {
			if (!sortOrder.contains(col.getText())) {
				col.setVisible(false);
			}
		}
		
	}
	

	
	private void addCol (String colNameToAdd, List<TableColumn<TableDataNew, ?>> sortedColumns) {
		
		for (TableColumn<TableDataNew, ?> curOrigCol : inputTable.getColumns()) {
			if (curOrigCol.getText().matches(colNameToAdd)) {
				sortedColumns.add(curOrigCol);
			}
		}
		
	}
	
	
	
	
	public int fillInputTable() {
		
		InputRepository inputRepo = InputRepository.getInstance();
		int numberofVariants = 0;
		 if (inputRepo.getRowData() == null) {
			 return numberofVariants;
		 }
		
		 
		 inputTable.getItems().clear();
		 
		 for (TableDataNew curRow : inputRepo.getRowData()) {
			 if (curRow.getKeep()) {
				 inputTable.getItems().add(curRow);
				 numberofVariants++;
			 }
		 }
		 
		 sortColumns();
		
		return numberofVariants;
	}
	
	
	
	
	
	
	
	public int fillFindingsTable () {
		
		int numberOfVariants = 0;
		InputRepository inputRepo = InputRepository.getInstance();
		
		inputTable.getItems().clear();
		
		if (inputRepo.getRowData() == null) {
			return numberOfVariants;
		}
		
		
		for (TableDataNew curRow : inputRepo.getRowData()) {
			if (curRow.getIsSelected()) {
				inputTable.getItems().add(curRow);
				numberOfVariants++;
			}
		}
		
		sortColumns();
		
		return numberOfVariants;
		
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
		
	}
	
	
	
	
	
	
	
	public void addGtColumns () {
		
		inputTable.getColumns().removeAll(gtColList);
		
		for (String patId : InputRepository.getInstance().getPatIds()) {
			
			TableColumn<TableDataNew, String> depthCol = new TableColumn<TableDataNew, String>("Depth " + patId);
			depthCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getGtDepth(patId)));
			
			TableColumn<TableDataNew, String> typeCol = new TableColumn<TableDataNew, String>("Type " + patId);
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
		
		
		
		
		
		
		notesCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<TableDataNew,Boolean>, ObservableValue<Boolean>>() {
			@Override
			public ObservableValue<Boolean> call(CellDataFeatures<TableDataNew, Boolean> param) {
				TableDataNew tableData = param.getValue();
				SimpleBooleanProperty  booleanProperty = new SimpleBooleanProperty(tableData.hasNotes());
				return booleanProperty;
			}
		});
		
		notesCol.setCellFactory(new Callback<TableColumn<TableDataNew,Boolean>, TableCell<TableDataNew,Boolean>>() {
			@Override
			public TableCell<TableDataNew, Boolean> call(TableColumn<TableDataNew, Boolean> param) {
				return new TableCell<TableDataNew, Boolean>(){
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
		
		
		
		
		
		storeCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<TableDataNew,Boolean>, ObservableValue<Boolean>>() {
			@Override
			public ObservableValue<Boolean> call(CellDataFeatures<TableDataNew, Boolean> param) {
				TableDataNew tableData = param.getValue();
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
		storeCol.setCellFactory(col -> new CheckBoxTableCell<TableDataNew, Boolean>());
		storeCol.setEditable(true);
		
		
		evidenceCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getEvidences()));
		geneCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getGene()));
		omimCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getOMIM()));
		acmgCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getACMG()));
		gNomenCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getgNomen()));
		cNomenCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getcNomen()));
		pNomenCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getpNomen()));
		rsIdCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getRsId()));
		clinVarClinSignifsCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getClinVarClinSignifs()));
		clinVarPhenotypesCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getClinVarPhenotypes()));
		percentDamagingPredictionsCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getPercentDamagingPredictions()));
		totalPredictionsCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getTotalPredictions()));
		damagingPredictionsCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getTotalPredictions()));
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
		transcriptLengthCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getTransLen()));
		localSpliceEffectCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getLocalSpliceEffect()));
		rmskCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getRmsk()));
		isConservedCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getIsConserved()));
		pubmedCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getPubmed()));
		
		arCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getAr()));
		adCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getAd()));
		xlrCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getXlr()));
		xldCol.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().getXld()));
		
		
		
		
	}



	public TableView<TableDataNew> getInputTableView() {
		return inputTable;
	}



	public void setInputTableView(TableView<TableDataNew> inputTableView) {
		this.inputTable = inputTableView;
	}

	public List<TableColumn<TableDataNew, ?>> getGtColList() {
		return gtColList;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
