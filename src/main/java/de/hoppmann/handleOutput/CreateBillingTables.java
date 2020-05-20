package de.hoppmann.handleOutput;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.StringJoiner;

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
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;

public class CreateBillingTables {
	
	final static GeneInfoDB geneDB = new GeneInfoDB();
	
	

	@SuppressWarnings("rawtypes")
	private static void copyToClipboard(TableView<BillingTableData> table) {
		
		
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
	
	
	
	
	
	
	
	private static List<BillingTableData> getBillingTableData (Set<String> geneNameSet, TextField panelSizeFiled, TextField sumMultiplyerField) {


		List<BillingTableData> billingTableList = new LinkedList<BillingTableData>();
		Integer totLength = 0;
		
		for (String curGene : geneNameSet) {

			BillingTableData billingData = new BillingTableData();
			
			List<OMIM> omimList = geneDB.getOmimInfoByGene(curGene);

			StringJoiner omimId = new StringJoiner(System.lineSeparator());
			StringJoiner moi = new StringJoiner(System.lineSeparator());
			StringJoiner refSeqId = new StringJoiner(System.lineSeparator());
			StringJoiner disease = new StringJoiner(System.lineSeparator());
			StringJoiner diseaseId = new StringJoiner(System.lineSeparator());
			
			
			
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
				totLength += lengthList.get(lengthList.size() - 1);
			} else {
				billingData.setGeneLength(0);
			}

			billingTableList.add(billingData);

		}

		Double divisor = 1000.0;
		panelSizeFiled.setText(Double.toString(totLength/divisor));
		
		
		Integer sumOfMultiplyer = 0;
		for (BillingTableData curEntry : billingTableList) {
			sumOfMultiplyer += Integer.valueOf(curEntry.getMultiplyer());
		}
		sumMultiplyerField.setText(sumOfMultiplyer.toString());
		
		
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
	
	
	
	
	
	
	public static void createBillingTable (TableView<BillingTableData> billingTableView, Set<String> geneNameSet, TextField panleSizeField, TextField sumMultiplyerField) {
		
		
		billingTableView.getColumns().clear();
		billingTableView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
		billingTableView.getSelectionModel().setCellSelectionEnabled(true);
		
		List<BillingTableData> billingData = getBillingTableData(geneNameSet, panleSizeField, sumMultiplyerField);
		prepareBillingColumns(billingTableView);
		fillTable(billingTableView, billingData);

		final KeyCodeCombination keyCodeCopy = new KeyCodeCombination(KeyCode.C, KeyCodeCombination.CONTROL_ANY);
        billingTableView.setOnKeyPressed(event -> {
        	if (keyCodeCopy.match(event)) {
        		copyToClipboard(billingTableView);
        	}
        });
		
	}
	
	
	
	
	
	
	
	
	
	
	

}
