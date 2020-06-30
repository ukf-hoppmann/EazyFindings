/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package de.hoppmann.dataReadIn;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableDataNew;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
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

/**
 *
 * @author hoppmann
 */
public class CreateTables {

	private TableView<TableDataNew> tableView;
	private InputRepository inputRepo = InputRepository.getInstance();

	
	
	
	
	
	public CreateTable(TableView<TableDataNew> tableView) {
		this.tableView = tableView;
		
		prepareTable();
		List<String> header = inputRepo.getHeader();
		fillHeader(header);
		fillFindingsTable();
		
	}

	
//	public CreateTable(TableView<TableDataNew> tableView, List<String> includededHeader) {
//		
//		this.tableView = tableView;
//		
//		prepareFileMakerTable();
//		fillHeader(includededHeader);
//		fillFindingsTable();
//		
//	}
	
	
	
	
	
//	private void prepareFileMakerTable () {
//		// make entries copyable
//		tableView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
//		tableView.setEditable(true);
//
//
//
//		final KeyCodeCombination keyCodeCopy = new KeyCodeCombination(KeyCode.C, KeyCodeCombination.CONTROL_ANY);
//		tableView.setOnKeyPressed(event -> {
//			if (keyCodeCopy.match(event)) {
//				copySelectionToClipboard(tableView);
//			}
//		});
//	}
	
	
	
	
	
	private void prepareTable () {
		tableView.getColumns().clear();
//		tableView.getColumns().add(prepareStoreCol());
//		tableView.getColumns().add(prepareNotesColumn());
//		tableView.getColumns().add(prepareNumEvidenceColumn());
//		tableView.getColumns().add(preparePathoColumn());
		
		
		
		// make entries copyable
		tableView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        tableView.setEditable(true);
		
		
        
        final KeyCodeCombination keyCodeCopy = new KeyCodeCombination(KeyCode.C, KeyCodeCombination.CONTROL_ANY);
        tableView.setOnKeyPressed(event -> {
        	if (keyCodeCopy.match(event)) {
        		copySelectionToClipboard(tableView);
        	}
        });
		
	}
	

	
	
	
	
	
	
	
	
	@SuppressWarnings("rawtypes")
	private void copySelectionToClipboard (TableView<TableDataNew> table) {
		
		
		ObservableList<TablePosition> posList = table.getSelectionModel().getSelectedCells();
		StringBuilder clipboardString = new StringBuilder();
		int oldRow = -1;
		
		
		
		for (TablePosition p : posList) {
			int row = p.getRow();
			int col = p.getColumn();
			
			Object cell  = table.getColumns().get(col).getCellData(row);
			
			
			if (cell == null)
				cell = "";
			
			
			if (oldRow == row)
				clipboardString.append('\t');
			else if (oldRow != -1)
				clipboardString.append('\n');
			
			clipboardString.append(cell);
			
			oldRow = row;
		}
		
		
		
		
		
		final ClipboardContent clipboardContent = new ClipboardContent();
		clipboardContent.putString(clipboardString.toString().trim());
		Clipboard.getSystemClipboard().setContent(clipboardContent);
		
	}
	
	
	
	
	
	
	
	
	
//	private TableColumn<TableDataNew, Boolean> prepareNotesColumn() {
//
//		TableColumn<TableDataNew, Boolean> notesColumn = new TableColumn<TableDataNew, Boolean>("Notes");
//
//		notesColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<TableDataNew,Boolean>, ObservableValue<Boolean>>() {
//			@Override
//			public ObservableValue<Boolean> call(CellDataFeatures<TableDataNew, Boolean> param) {
//				TableDataNew TableDataNew = param.getValue();
//				SimpleBooleanProperty booleanProperty = new SimpleBooleanProperty(TableDataNew.hasNotes());
//				return booleanProperty;
//			}
//		});
//
//		
//		
//		notesColumn.setCellFactory(new Callback<TableColumn<TableDataNew,Boolean>, TableCell<TableDataNew,Boolean>>() {
//			@Override
//			public TableCell<TableDataNew, Boolean> call(TableColumn<TableDataNew, Boolean> param) {
//
//				return new TableCell<TableDataNew, Boolean>() {
//					@Override
//					protected void updateItem(Boolean item, boolean empty) {
//						super.updateItem(item, empty);
//						
//						if (item == null || !item) {
//							setText("");
//							setStyle("");
//						} else if (item) {
//							setStyle("-fx-background-color: green");
//						}
//					}
//				};
//			}
//		});
//
//
//
//		return notesColumn;
//		}
//	
	
	
	
	
	
	
	
	
//	private TableColumn<TableDataNew, String> prepareNumEvidenceColumn () {
//		
//		
//		TableColumn<TableDataNew, String> numEvidecnceCol = new TableColumn<TableDataNew, String>("# Evidences");
//		numEvidecnceCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<TableDataNew,String>, ObservableValue<String>>() {
//			
//			@Override
//			public ObservableValue<String> call(CellDataFeatures<TableDataNew, String> param) {
//				TableDataNew TableDataNew = param.getValue();
//				SimpleStringProperty stringProperty = new SimpleStringProperty(TableDataNew.getNumberOfEvidences());
//				
//				return stringProperty;
//			}
//		});
//		
//		return numEvidecnceCol;
//	}
	
	
	
	
	
	
	
	
//	private TableColumn<TableDataNew, String> preparePathoColumn () {
//		
//		
//		TableColumn<TableDataNew,String> pathoCol = new TableColumn<TableDataNew, String>("Evidences");
//		
//		pathoCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<TableDataNew,String>, ObservableValue<String>>() {
//			@Override
//			public ObservableValue<String> call(CellDataFeatures<TableDataNew, String> param) {
//				TableDataNew TableDataNew = param.getValue();
//				SimpleStringProperty stringProperty = new SimpleStringProperty(TableDataNew.getEvidences());
//				
//				return stringProperty;
//			}
//		});
//		
//		
//		return pathoCol;
//	}
	
	
	
	
	

	
	
	
	
	private TableColumn<TableDataNew, Boolean> prepareStoreCol() {
		
		TableColumn<TableDataNew, Boolean> storeCol = new TableColumn<TableDataNew, Boolean>("Store");
		
		
		// define cell value facotry
		storeCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<TableDataNew,Boolean>, ObservableValue<Boolean>>() {
			
			@Override
			public ObservableValue<Boolean> call(CellDataFeatures<TableDataNew, Boolean> param) {
				TableDataNew TableDataNew = param.getValue();
				SimpleBooleanProperty boolProp = new SimpleBooleanProperty(TableDataNew.isSelected());
				
				// add listener to check if box is marked
				boolProp.addListener(new ChangeListener<Boolean>() {
					@Override
					public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
						TableDataNew.setSelected(newValue);
					}
				});
				
				return boolProp;
			}
		});

		
		
		
		// define cell factory
		storeCol.setCellFactory(new Callback<TableColumn<TableDataNew,Boolean>, TableCell<TableDataNew,Boolean>>() {

			@Override
			public TableCell<TableDataNew, Boolean> call(TableColumn<TableDataNew, Boolean> param) {
				CheckBoxTableCell<TableDataNew, Boolean> cell = new CheckBoxTableCell<TableDataNew, Boolean>();
				return cell;
			}
			
		});
		
		return storeCol;
	}
	
	
	
	
	
	private Map<String, TableColumn<TableDataNew, ?>> fillHeader(List<String> reducedHeaderList) {

		
		Map<String, TableColumn<TableDataNew,?>> columnMap = new HashMap<>();
		
		if (inputRepo.getHeader() == null) {
			return columnMap;
		}

		
		
		TableColumn<TableDataNew, Boolean> notesColumn = new TableColumn<TableDataNew, Boolean>("Notes");

		notesColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<TableDataNew,Boolean>, ObservableValue<Boolean>>() {
			@Override
			public ObservableValue<Boolean> call(CellDataFeatures<TableDataNew, Boolean> param) {
				TableDataNew TableDataNew = param.getValue();
				SimpleBooleanProperty booleanProperty = new SimpleBooleanProperty(TableDataNew.hasNotes());
				return booleanProperty;
			}
		});
		
		
		
		notesColumn.setCellFactory(new Callback<TableColumn<TableDataNew,Boolean>, TableCell<TableDataNew,Boolean>>() {
			@Override
			public TableCell<TableDataNew, Boolean> call(TableColumn<TableDataNew, Boolean> param) {

				return new TableCell<TableDataNew, Boolean>() {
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
		
		
		
		
		
		TableColumn<TableDataNew, String> numEvidecnceCol = new TableColumn<TableDataNew, String>("# Evidences");
		numEvidecnceCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<TableDataNew,String>, ObservableValue<String>>() {
			
			@Override
			public ObservableValue<String> call(CellDataFeatures<TableDataNew, String> param) {
				TableDataNew TableDataNew = param.getValue();
				SimpleStringProperty stringProperty = new SimpleStringProperty(TableDataNew.getNumberOfEvidences());
				
				return stringProperty;
			}
		});

		
		
		TableColumn<TableDataNew,String> pathoCol = new TableColumn<TableDataNew, String>("Evidences");
		
		pathoCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<TableDataNew,String>, ObservableValue<String>>() {
			@Override
			public ObservableValue<String> call(CellDataFeatures<TableDataNew, String> param) {
				TableDataNew TableDataNew = param.getValue();
				SimpleStringProperty stringProperty = new SimpleStringProperty(TableDataNew.getEvidences());
				
				return stringProperty;
			}
		});
		
		
		
		
		TableColumn<TableDataNew, Boolean> storeCol = new TableColumn<TableDataNew, Boolean>("Store");
		
		
		// define cell value facotry
		storeCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<TableDataNew,Boolean>, ObservableValue<Boolean>>() {
			
			@Override
			public ObservableValue<Boolean> call(CellDataFeatures<TableDataNew, Boolean> param) {
				TableDataNew TableDataNew = param.getValue();
				SimpleBooleanProperty boolProp = new SimpleBooleanProperty(TableDataNew.isSelected());
				
				// add listener to check if box is marked
				boolProp.addListener(new ChangeListener<Boolean>() {
					@Override
					public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
						TableDataNew.setSelected(newValue);
					}
				});
				
				return boolProp;
			}
		});

		
		
		
		// define cell factory
		storeCol.setCellFactory(new Callback<TableColumn<TableDataNew,Boolean>, TableCell<TableDataNew,Boolean>>() {

			@Override
			public TableCell<TableDataNew, Boolean> call(TableColumn<TableDataNew, Boolean> param) {
				CheckBoxTableCell<TableDataNew, Boolean> cell = new CheckBoxTableCell<TableDataNew, Boolean>();
				return cell;
			}
			
		});

		
		
		
		
		
		
		
		
		TableColumn<TableDataNew, String> geneCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.GENE_COL);
		geneCol.setPrefWidth(100);
		geneCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getGene()));
		columnMap.put(InputHeaderNamings.GENE_COL, geneCol);
		
		TableColumn<TableDataNew, String> omimCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.OMIM_COL);
		omimCol.setPrefWidth(100);
		omimCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getOMIM()));
		columnMap.put(InputHeaderNamings.OMIM_COL, omimCol);
		
		TableColumn<TableDataNew, String> acmgCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.ACMG_COL);
		acmgCol.setPrefWidth(100);
		acmgCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getACMG()));
		columnMap.put(InputHeaderNamings.ACMG_COL, acmgCol);
		
		TableColumn<TableDataNew, String> gNomenCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.GNOMEN_COL);
		gNomenCol.setPrefWidth(100);
		gNomenCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getgNomen()));
		columnMap.put(InputHeaderNamings.GNOMEN_COL, gNomenCol);
		
		TableColumn<TableDataNew, String> cNomenCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.CNOMEN_COL);
		cNomenCol.setPrefWidth(100);
		cNomenCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getcNomen()));
		columnMap.put(InputHeaderNamings.CNOMEN_COL, cNomenCol);
		
		TableColumn<TableDataNew, String> pNomenCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.PNOMEN_COL);
		pNomenCol.setPrefWidth(100);
		pNomenCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getpNomen()));
		columnMap.put(InputHeaderNamings.PNOMEN_COL, pNomenCol);
		
		TableColumn<TableDataNew, String> clinVarSigCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.CLINVAR_CLINSIG_COL);
		clinVarSigCol.setPrefWidth(100);
		clinVarSigCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getClinVarClinSignifs()));
		columnMap.put(InputHeaderNamings.CLINVAR_CLINSIG_COL, clinVarSigCol);
		
		TableColumn<TableDataNew, String> clinVarPhenoCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.CLINVAR_PHENO_COL);
		clinVarPhenoCol.setPrefWidth(100);
		clinVarPhenoCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getClinVarPhenotypes()));
		columnMap.put(InputHeaderNamings.CLINVAR_PHENO_COL, clinVarPhenoCol);
		
		TableColumn<TableDataNew, String> percentDamagingCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.PERCENT_DAMAGING_PREDICTIONS_COL);
		percentDamagingCol.setPrefWidth(100);
		percentDamagingCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getPercentDamagingPredictions()));
		columnMap.put(InputHeaderNamings.PERCENT_DAMAGING_PREDICTIONS_COL, percentDamagingCol);
		
		TableColumn<TableDataNew, String> totalPredictionsCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.TOTAL_PREDICTIONS_COL);
		totalPredictionsCol.setPrefWidth(100);
		totalPredictionsCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getTotalPredictions()));
		columnMap.put(InputHeaderNamings.TOTAL_PREDICTIONS_COL, totalPredictionsCol);
		
		TableColumn<TableDataNew, String> damagingPredCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.DAMAGING_PREDICTIONS_COL);
		damagingPredCol.setPrefWidth(100);
		damagingPredCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getDamagingPredictions()));
		columnMap.put(InputHeaderNamings.DAMAGING_PREDICTIONS_COL, damagingPredCol);
		
		TableColumn<TableDataNew, String> siftPredCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.SIFT_PRED_COL);
		siftPredCol.setPrefWidth(100);
		siftPredCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getSiftPred()));
		columnMap.put(InputHeaderNamings.SIFT_PRED_COL, siftPredCol);
		
		TableColumn<TableDataNew, String> polyPhenPredCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.POLYPHEN_PRED_COL);
		polyPhenPredCol.setPrefWidth(100);
		polyPhenPredCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getPolyphenPred()));
		columnMap.put(InputHeaderNamings.POLYPHEN_PRED_COL, polyPhenPredCol);
		
		TableColumn<TableDataNew, String> fathmmPredCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.FATHMM_PRED_COL);
		fathmmPredCol.setPrefWidth(100);
		fathmmPredCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getVepFathmmPred()));
		columnMap.put(InputHeaderNamings.FATHMM_PRED_COL, fathmmPredCol);
		
		TableColumn<TableDataNew, String> metaLrPredCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.VEP_METALR_PRED_COL);
		metaLrPredCol.setPrefWidth(100);
		metaLrPredCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getVepMetalrPred()));
		columnMap.put(InputHeaderNamings.VEP_METALR_PRED_COL, metaLrPredCol);
		
		TableColumn<TableDataNew, String> metaSvnPredCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.VEP_METASVN_PRED_COL);
		metaSvnPredCol.setPrefWidth(100);
		metaSvnPredCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getVepMetasvmPred()));
		columnMap.put(InputHeaderNamings.VEP_METASVN_PRED_COL, metaSvnPredCol);
		
		TableColumn<TableDataNew, String> revelPredCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.REVEL_SCORE_PRED_COL);
		revelPredCol.setPrefWidth(100);
		revelPredCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getRevelScorePred()));
		columnMap.put(InputHeaderNamings.REVEL_SCORE_PRED_COL, revelPredCol);
		
		TableColumn<TableDataNew, String> caddpredCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.CADD_PRED_COL);
		caddpredCol.setPrefWidth(100);
		caddpredCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getCadd_pred()));
		columnMap.put(InputHeaderNamings.CADD_PRED_COL, caddpredCol);
		
		TableColumn<TableDataNew, String> ssPred15Col = new TableColumn<TableDataNew, String>(InputHeaderNamings.SSPRED15_COL);
		ssPred15Col.setPrefWidth(100);
		ssPred15Col.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getSSPred15()));
		columnMap.put(InputHeaderNamings.SSPRED15_COL, ssPred15Col);
		
		TableColumn<TableDataNew, String> ssPred45Col = new TableColumn<TableDataNew, String>(InputHeaderNamings.SSPRED45_COL);
		ssPred45Col.setPrefWidth(100);
		ssPred45Col.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getSSPred45()));
		columnMap.put(InputHeaderNamings.SSPRED45_COL, ssPred45Col);
		
		TableColumn<TableDataNew, String> allPredCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.ALLSSPRED_COL);
		allPredCol.setPrefWidth(100);
		allPredCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getAllSSPred()));
		columnMap.put(InputHeaderNamings.ALLSSPRED_COL, allPredCol);
		
		TableColumn<TableDataNew, String> ssPred15DecCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.SSPRED15_DEC_COL);
		ssPred15DecCol.setPrefWidth(100);
		ssPred15DecCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getSSPred15Dec()));
		columnMap.put(InputHeaderNamings.SSPRED15_DEC_COL, ssPred15DecCol);
		
		TableColumn<TableDataNew, String> ssPred45DecCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.SSPRED45_DEC_COL);
		ssPred45DecCol.setPrefWidth(100);
		ssPred45DecCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getSSPred45Dec()));
		columnMap.put(InputHeaderNamings.SSPRED45_DEC_COL, ssPred45DecCol);
		
		TableColumn<TableDataNew, String> gnomadAllCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.GNOMAD_ALL_COL);
		gnomadAllCol.setPrefWidth(100);
		gnomadAllCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getGnomadAltFreqAll()));
		columnMap.put(InputHeaderNamings.GNOMAD_ALL_COL, gnomadAllCol);
		
		TableColumn<TableDataNew, String> gnomadNfeCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.GNOMAD_NFE_COL);
		gnomadNfeCol.setPrefWidth(100);
		gnomadNfeCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getGnomadAltFreqNfe()));
		columnMap.put(InputHeaderNamings.GNOMAD_NFE_COL, gnomadNfeCol);
		
		TableColumn<TableDataNew, String> gnomadAfrCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.GNOMAD_AFR_COL);
		gnomadAfrCol.setPrefWidth(100);
		gnomadAfrCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getGnomadAltFreqAfr()));
		columnMap.put(InputHeaderNamings.GNOMAD_AFR_COL, gnomadAfrCol);
		
		TableColumn<TableDataNew, String> gnomadEasCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.GNOMAD_EAS_COL);
		gnomadEasCol.setPrefWidth(100);
		gnomadEasCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getGnomadAltFreqEas()));
		columnMap.put(InputHeaderNamings.GNOMAD_EAS_COL, gnomadEasCol);
		
		TableColumn<TableDataNew, String> gnomadSasCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.GNOMAD_SAS_COL);
		gnomadSasCol.setPrefWidth(100);
		gnomadSasCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getGnomadAltFreqSas()));
		columnMap.put(InputHeaderNamings.GNOMAD_SAS_COL, gnomadSasCol);
		
		TableColumn<TableDataNew, String> startCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.START_COL);
		startCol.setPrefWidth(100);
		startCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getStart()));
		columnMap.put(InputHeaderNamings.START_COL, startCol);
		
		TableColumn<TableDataNew, String> endCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.END_COL);
		endCol.setPrefWidth(100);
		endCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getEnd()));
		columnMap.put(InputHeaderNamings.END_COL, endCol);
		
		TableColumn<TableDataNew, String> chrCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.CHR_COL);
		chrCol.setPrefWidth(100);
		chrCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getChr()));
		columnMap.put(InputHeaderNamings.CHR_COL, chrCol);
		
		TableColumn<TableDataNew, String> impactSeverityCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.IMPACT_SEVERITY_COL);
		impactSeverityCol.setPrefWidth(100);
		impactSeverityCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getImpactSeverity()));
		columnMap.put(InputHeaderNamings.IMPACT_SEVERITY_COL, impactSeverityCol);
		
		TableColumn<TableDataNew, String> impactCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.IMPACT_COL);
		impactCol.setPrefWidth(100);
		impactCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getImpact()));
		columnMap.put(InputHeaderNamings.IMPACT_COL, impactCol);
		
		TableColumn<TableDataNew, String> vartypeCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.VARTYPE_COL);
		vartypeCol.setPrefWidth(100);
		vartypeCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getVarType()));
		columnMap.put(InputHeaderNamings.VARTYPE_COL, vartypeCol);
		
		TableColumn<TableDataNew, String> codingEffectCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.CODING_EFFECT_COL);
		codingEffectCol.setPrefWidth(100);
		codingEffectCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getCodingEffect()));
		columnMap.put(InputHeaderNamings.CODING_EFFECT_COL, codingEffectCol);
		
		TableColumn<TableDataNew, String> exonCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.EXON_COL);
		exonCol.setPrefWidth(100);
		exonCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getExon()));
		columnMap.put(InputHeaderNamings.EXON_COL, exonCol);
		
		TableColumn<TableDataNew, String> intronCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.INTRON_COL);
		intronCol.setPrefWidth(100);
		intronCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getIntron()));
		columnMap.put(InputHeaderNamings.INTRON_COL, intronCol);
		
		TableColumn<TableDataNew, String> transcriptLengthCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.TRANSCRIPT_LENGTH_COL);
		transcriptLengthCol.setPrefWidth(100);
		transcriptLengthCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getTransLen()));
		columnMap.put(InputHeaderNamings.TRANSCRIPT_LENGTH_COL, transcriptLengthCol);
		
		TableColumn<TableDataNew, String> localSpliceEffectCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.LOCAL_SPLICE_EFFECT_COL);
		localSpliceEffectCol.setPrefWidth(100);
		localSpliceEffectCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getLocalSpliceEffect()));
		columnMap.put(InputHeaderNamings.LOCAL_SPLICE_EFFECT_COL, localSpliceEffectCol);
		
		TableColumn<TableDataNew, String> isConservedCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.IS_CONSERVED_COL);
		isConservedCol.setPrefWidth(100);
		isConservedCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getIsConserved()));
		columnMap.put(InputHeaderNamings.IS_CONSERVED_COL, isConservedCol);
		
		TableColumn<TableDataNew, String> pubmedCol = new TableColumn<TableDataNew, String>(InputHeaderNamings.PUBMED_COL);
		pubmedCol.setPrefWidth(100);
		pubmedCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getVepPubmed()));
		columnMap.put(InputHeaderNamings.PUBMED_COL, pubmedCol);
		
		
		for (String curHeader : columnMap.keySet()) {
			tableView.getColumns().add(columnMap.get(curHeader));
		}
		
		return columnMap;
		
//		List <String> fullHeader = inputRepo.getHeader();
//		List<String> header = new LinkedList<String>();
//
//		header = fullHeader.stream().distinct().filter(reducedHeaderList::contains).collect(Collectors.toList());
		

		
		
		
		
		
//		for (String curHeader : header) {
//			
//			final int finalIdx = fullHeader.indexOf(curHeader);
//			TableColumn<TableDataNew, String> column = new TableColumn<TableDataNew, String>(curHeader);
//			column.setPrefWidth(100);
//			column.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getEntry(finalIdx)));
//			
//			tableView.getColumns().add(column);
//		}
	}
	
	
	
	
	
	
	
	
	
	public int fillInputTable () {
		
		int numberOfVariants = 0;
		
		if (inputRepo.getRowData() == null) {
			return numberOfVariants;
		}
		
		List<TableDataNew> lines = inputRepo.getRowData();
		
		tableView.getItems().clear();

		lines.forEach(curLine -> {
			if(curLine.isKeep()) {
				tableView.getItems().add(curLine);
			}
		});
		
		
		for (TableDataNew curRow : inputRepo.getRowData()) {
			if (curRow.isKeep()) {
				numberOfVariants++;
			}
		}
		
		return numberOfVariants;
	}
	
	
	
	
	
	
	
	
	public int fillFindingsTable() {

		int numberOfVariants = 0;
		
		if (inputRepo.getRowData() == null) {
			return numberOfVariants;
		}
		
		
		List<TableDataNew> lines = inputRepo.getRowData();

		System.out.println(lines.size());
		
		tableView.getItems().clear();
		lines.forEach(curLine -> {
			if (curLine.isSelected()) {
				tableView.getItems().add(curLine);
			}
		});
		

		for (TableDataNew curRow : inputRepo.getRowData()) {
			if (curRow.isSelected()) {
				numberOfVariants++;
			}
		}
		
		return numberOfVariants;
		
	}
	
	
	
	
	
	
	

}
