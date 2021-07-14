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
import javafx.scene.control.cell.PropertyValueFactory;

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
		return string.replaceAll(";", "\n");
		
	}

	/**
	 * Initializes the controller class.
	 */
	@Override
	public void initialize(URL url, ResourceBundle rb) {

		geneName.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("geneName"));
		entrezGeneIdCol.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("entrezGeneId"));
		ensemblGeneIdCol.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("ensemblGene"));
		ccdsId.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("ccdsId"));
		refSeqId.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("refseqId"));
		ucscId.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("ucscId"));
		mimId.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("mimId"));
		functionDescriptionCol.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("functionDescription"));
		diseaseDescriptionCol.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("diseaseDescription"));
//		gwasAssociationCol.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("traitAssociationGwas"));
		gwasAssociationCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(newLineOnSemicolon(cellData.getValue().getTraitAssociationGwas())));
//		biologicalProcessCol.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("goBiologicalProcess"));
		biologicalProcessCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(newLineOnSemicolon(cellData.getValue().getGoBiologicalProcess())));
//		cellularComponentCol.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("goCellularComponent"));
		cellularComponentCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(newLineOnSemicolon(cellData.getValue().getGoCellularComponent())));
//		molecularFunctionCol.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("goMolecularFunction"));
		molecularFunctionCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(newLineOnSemicolon(cellData.getValue().getGoMolecularFunction())));
//		mouseGeneCol.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("mgiMouseGene"));
		mouseGeneCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(newLineOnSemicolon(cellData.getValue().getMgiMouseGene())));
		mousePhenotypeCol.setCellValueFactory (cellData -> new ReadOnlyStringWrapper(newLineOnSemicolon(cellData.getValue().getMgiMousePhenotype())));

	}    

}
