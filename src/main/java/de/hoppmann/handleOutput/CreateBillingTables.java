package de.hoppmann.handleOutput;

import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import de.hoppmann.dataReadIn.HeaderNaming;
import de.hoppmann.gui.controller.mainView.InputTableViewController;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;
import javafx.collections.ObservableList;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TablePosition;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;

public class CreateBillingTables {
	
//	final static GeneInfoDB geneDB = new GeneInfoDB();
	
	

	@SuppressWarnings("rawtypes")
	private static void copyToClipboard(TableView<InputRepositoryData> table) {
		
		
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
	
	
	
	
	
	private static List<String> prepareBillingColumns () {
		
		List<String> colOrderList = new LinkedList<String>();
		colOrderList.add(HeaderNaming.GENE);
		colOrderList.add(HeaderNaming.OMIM_GENE_ID);
		colOrderList.add(HeaderNaming.FULL_OMIM_MOI);
		colOrderList.add(HeaderNaming.REFSEQ_ID);
		colOrderList.add(HeaderNaming.TRANSCRIPT_LENGTH);
		colOrderList.add(HeaderNaming.GENE_MULTIPLYER);
		colOrderList.add(HeaderNaming.OMIM_PHENOTYPES);
		colOrderList.add(HeaderNaming.OMIM_PHENO_ID);
		
		return colOrderList;
	}
	
	
	
	
	private static List<InputRepositoryData> prepareTableData(Set<String> geneSet) {
		
		List<InputRepositoryData> billingList = new LinkedList<InputRepositoryData>();
		geneSet.stream().forEach(curGene -> billingList.add(new InputRepositoryData(curGene)));
		return billingList;
	}
	
	
	
	private static void fillTextFields (List<InputRepositoryData> billingList, TextField panelSizeField, TextField sumMultiplyerField) {
		
		Integer panelMulitplyer = 0;
		Integer panelSize = 0;
		for (InputRepositoryData curRow : billingList) {
			panelMulitplyer += curRow.getGeneMultiplyer();
			panelSize += curRow.getTransLen();
		}
		
		Double panelSizeDouble = panelSize / 1000.0;
		
		sumMultiplyerField.setText(panelMulitplyer.toString());
		panelSizeField.setText(panelSizeDouble.toString());
		
	}
	
	
	
	
	
	public static void createBillingTable (InputTableViewController inputTableViewController, Set<String> geneNameSet, TextField panleSizeField, TextField sumMultiplyerField) {

		TableView<InputRepositoryData> billingTableView = inputTableViewController.getInputTableView();
		billingTableView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
		billingTableView.getSelectionModel().setCellSelectionEnabled(true);
		
		List<InputRepositoryData> billingList = prepareTableData(geneNameSet);
		
		inputTableViewController.fillBillingTable(prepareBillingColumns(), billingList);
		fillTextFields(billingList, panleSizeField, sumMultiplyerField);
		
		final KeyCodeCombination keyCodeCopy = new KeyCodeCombination(KeyCode.C, KeyCodeCombination.CONTROL_ANY);
        billingTableView.setOnKeyPressed(event -> {
        	if (keyCodeCopy.match(event)) {
        		copyToClipboard(billingTableView);
        	}
        });
		
	}
	
	
	
	
	
	
	
	
	
	
	

}
