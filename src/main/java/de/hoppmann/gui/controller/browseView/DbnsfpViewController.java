/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.browseView;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Set;

import de.hoppmann.databases.geneInfoDB.DbNSFP;
import de.hoppmann.databases.geneInfoDB.GeneInfoDB;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class DbnsfpViewController implements Initializable {

	@FXML private TableView<DbNSFP> dbnsfpTable;
	@FXML private TableColumn<DbNSFP, String> geneName;
	@FXML private TableColumn<DbNSFP, String> entrezGeneIdCol;
	@FXML private TableColumn<DbNSFP, String> ensemblGeneIdCol;
	@FXML private TableColumn<DbNSFP, String> ccdsId;
	@FXML private TableColumn<DbNSFP, String> refSeqId;
	@FXML private TableColumn<DbNSFP, String> ucscId;
	@FXML private TableColumn<DbNSFP, String> mimId;
	@FXML private TableColumn<DbNSFP, String> functionDescriptionCol;
	@FXML private TableColumn<DbNSFP, String> diseaseDescriptionCol;
	@FXML private TableColumn<DbNSFP, String> gwasAssociationCol;
	@FXML private TableColumn<DbNSFP, String> biologicalProcessCol;
	@FXML private TableColumn<DbNSFP, String> cellularComponentCol;
	@FXML private TableColumn<DbNSFP, String> molecularFunctionCol;
	@FXML private TableColumn<DbNSFP, String> mouseGeneCol;
	@FXML private TableColumn<DbNSFP, String> mousePhenotypeCol;







	private List<DbNSFP> getGeneInfos (String geneName) {

		GeneInfoDB geneInfoDB = new GeneInfoDB();
		List<DbNSFP> resultList = geneInfoDB.getdbNSFPInfoByGene(geneName);
		return resultList;
	}

	
	
	
	


	public void fillTable (Set<String> geneNameSet) {

		ObservableList<DbNSFP> resultList = FXCollections.observableArrayList();
		for (String geneName : geneNameSet) {
			resultList.addAll(getGeneInfos(geneName));
		}
		dbnsfpTable.setItems(resultList);
	}





	private String newLineOnSemicolon (String string) {
		if (string != null)
			return string.replaceAll(";", "\n");
		else
			return "";
		
	}

	/**
	 * Initializes the controller class.
	 */
	@Override
	public void initialize(URL url, ResourceBundle rb) {

		geneName.setCellValueFactory(param -> new ReadOnlyStringWrapper(newLineOnSemicolon(param.getValue().getGeneName())));
		entrezGeneIdCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(newLineOnSemicolon(param.getValue().getEntrezGeneId())));
		ensemblGeneIdCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(newLineOnSemicolon(param.getValue().getEnsemblGene())));
		ccdsId.setCellValueFactory(param -> new ReadOnlyStringWrapper(newLineOnSemicolon(param.getValue().getCcdsId())));
		refSeqId.setCellValueFactory(param -> new ReadOnlyStringWrapper(newLineOnSemicolon(param.getValue().getRefseqId())));
		ucscId.setCellValueFactory(param -> new ReadOnlyStringWrapper(newLineOnSemicolon(param.getValue().getUcscId())));
		mimId.setCellValueFactory(param -> new ReadOnlyStringWrapper(newLineOnSemicolon(param.getValue().getMimId())));
		functionDescriptionCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(newLineOnSemicolon(param.getValue().getFunctionDescription())));
		diseaseDescriptionCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(newLineOnSemicolon(param.getValue().getDiseaseDescription())));
		gwasAssociationCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(newLineOnSemicolon(param.getValue().getTraitAssociationGwas())));
		biologicalProcessCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(newLineOnSemicolon(param.getValue().getGoBiologicalProcess())));
		cellularComponentCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(newLineOnSemicolon(param.getValue().getGoCellularComponent())));
		molecularFunctionCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(newLineOnSemicolon(param.getValue().getGoMolecularFunction())));
		mouseGeneCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(newLineOnSemicolon(param.getValue().getMgiMouseGene())));
		mousePhenotypeCol.setCellValueFactory (param -> new ReadOnlyStringWrapper(newLineOnSemicolon(param.getValue().getMgiMousePhenotype())));

	}    

}
