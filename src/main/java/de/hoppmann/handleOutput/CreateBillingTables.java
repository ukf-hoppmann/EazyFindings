package de.hoppmann.handleOutput;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.StringJoiner;
import java.util.TreeSet;

import de.hoppmann.databases.geneInfoDB.CCDS;
import de.hoppmann.databases.geneInfoDB.DbNSFP;
import de.hoppmann.databases.geneInfoDB.GeneInfoDB;
import de.hoppmann.databases.geneInfoDB.OMIM;
import de.hoppmann.gui.modelsAndData.BillingTableData;
import javafx.collections.ObservableList;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TablePosition;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;

public class CreateBillingTables {
	
	final static GeneInfoDB geneDB = new GeneInfoDB();
	
	

	
	
	
	
	
	
	private static Set<Integer> getTablePositionList(TableView tableView) {
		
		final Set<Integer> rows = new TreeSet<Integer>();
		ObservableList<TablePosition> posList = tableView.getSelectionModel().getSelectedCells();
		
		for (final TablePosition tablePosition : posList) {
			rows.add(tablePosition.getRow());
		}
		
		return rows;
		
	}
	
	
	
	
	private static void copyToClipboard(Set<Integer> rows, TableView tableView) {
		
		final StringBuilder strb = new StringBuilder();
		boolean firstRow = true;
		
		for (final Integer row : rows) {
			if (!firstRow) {
				strb.append("\n");
			}
			firstRow = false;
			
			boolean firstCol = true;
			List<TableColumn<?, ?>> tableColList = tableView.getColumns();
			for (final TableColumn<?, ?> column : tableColList) {
				if (!firstCol) {
					strb.append("\t");
				}
				firstCol = false;
				final Object cellData = column.getCellData(row);
				strb.append(cellData == null ? "" : cellData.toString());
			}
		}
		
		final ClipboardContent clipboardContent = new ClipboardContent();
		clipboardContent.putString(strb.toString());
		Clipboard.getSystemClipboard().setContent(clipboardContent);
		
		
	}
	
	
	
	
	
	
	
	private static List<BillingTableData> getBillingTableData (Set<String> geneNameSet) {


		List<BillingTableData> billingTableList = new LinkedList<BillingTableData>();
		
		for (String curGene : geneNameSet) {

			BillingTableData billingData = new BillingTableData();
			
			List<OMIM> omimList = geneDB.getOmimInfoByGene(curGene);

			StringJoiner omimId = new StringJoiner("\n");
			StringJoiner moi = new StringJoiner("\n");
			StringJoiner refSeqId = new StringJoiner("\n");
			StringJoiner disease = new StringJoiner("\n");
			StringJoiner diseaseId = new StringJoiner("\n");
			
			
			
			for (OMIM omim : omimList) {
				
				disease.add(String.join("\n", Arrays.asList(omim.getPhenotypes().split(";"))));
				diseaseId.add(String.join("\n", Arrays.asList(omim.getPhenoMimId().split(";"))));
				
				omimId.add(omim.getID().toString());

				StringJoiner moiJoiner = new StringJoiner(", ");
				if (omim.getAD() == 1) {
					moiJoiner.add("AD");
				}
				if (omim.getAR() == 1) {
					moiJoiner.add("AR");
				}
				if (omim.getXLD() == 1) {
					moiJoiner.add("XLD");
				}
				if (omim.getXLR() == 1) {
					moiJoiner.add("XLR");
				}
				moi.add(moiJoiner.toString());
			}
			
			billingData.setGeneName(curGene);
			billingData.setDisease(disease.toString());
			billingData.setDiseaseId(diseaseId.toString());
			billingData.setOmimGeneId(omimId.toString());
			billingData.setMoi(moi.toString());


			List<DbNSFP> dbNsfpList = geneDB.getdbNSFPInfoByGene(curGene);
			for (DbNSFP dbNsfp : dbNsfpList) {
				refSeqId.add(dbNsfp.getRefseqId());
			}
			
			billingData.setRefSeqId(refSeqId.toString());
			

			List<CCDS> ccdsList = geneDB.getCCDSinfoByGene(curGene);
			List<Integer> lengthList = new LinkedList<Integer>();
			for (CCDS ccds : ccdsList) {
				lengthList.add(ccds.getCds_length());
			}

			if (lengthList != null && lengthList.size() > 0) {
				Collections.sort(lengthList);
				billingData.setGeneLength(lengthList.get(lengthList.size() - 1));
			} else {
				billingData.setGeneLength(0);
			}

			billingTableList.add(billingData);

		}
		
		return billingTableList;

	}

	

	
	
	
	
	
	private static TableColumn<BillingTableData, String> prepareColumn (String colHeaderName, String colDataName) {
		
		TableColumn<BillingTableData, String> tableCol = new TableColumn<BillingTableData, String>(colHeaderName);
		tableCol.setCellValueFactory(new PropertyValueFactory<>(colDataName));
		
		return tableCol;
		
	}
	
	
	
	
	
	private static void prepareBillingColumns (TableView<BillingTableData> billingTable) {
		
		
		billingTable.getColumns().add(prepareColumn("Genname", "geneName"));
		billingTable.getColumns().add(prepareColumn("OMIM ID", "omimGeneId"));
		billingTable.getColumns().add(prepareColumn("Vererbung", "moi"));
		billingTable.getColumns().add(prepareColumn("NCBI RefSeq", "refSeqId"));
		billingTable.getColumns().add(prepareColumn("Kodierender Bereich", "geneLength"));
		billingTable.getColumns().add(prepareColumn("Multiplikator", "multiplyer"));
		billingTable.getColumns().add(prepareColumn("Erkrankung", "disease"));
		billingTable.getColumns().add(prepareColumn("OMIM Erkrankung ID", "diseaseId"));
		
	}
	
	
	
	
	private static void fillTable (TableView<BillingTableData> billingTable, List<BillingTableData> billingData) {
		
		billingTable.getItems().clear();
		
		billingData.forEach(curLine -> {
			billingTable.getItems().add(curLine);
		});
		
	}
	
	
	
	
	
	
	public static void createBillingTable (TableView<BillingTableData> billingTableView, Set<String> geneNameSet) {
		
		
		billingTableView.getColumns().clear();
		billingTableView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
		
		List<BillingTableData> billingData = getBillingTableData(geneNameSet);
		prepareBillingColumns(billingTableView);
		fillTable(billingTableView, billingData);

		final KeyCodeCombination keyCodeCopy = new KeyCodeCombination(KeyCode.C, KeyCodeCombination.CONTROL_ANY);
        billingTableView.setOnKeyPressed(event -> {
        	if (keyCodeCopy.match(event)) {
        		copyToClipboard(getTablePositionList(billingTableView), billingTableView);
        	}
        });
		
	}
	
	
	
	
	
	
	
	
	
	
	

}
