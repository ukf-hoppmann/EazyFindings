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


		for (String geneName : geneNameSet) {
			ObservableList<DbNSFP> resultList = FXCollections.observableArrayList(getGeneInfos(geneName));
			dbnsfpTable.setItems(resultList);

		}

	}




	/**
	 * Initializes the controller class.
	 */
	@Override
	public void initialize(URL url, ResourceBundle rb) {

		geneName.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("geneName"));
		entrezGeneIdCol.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("Entrez_gene_id"));
		ensemblGeneIdCol.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("Ensembl_gene"));
		ccdsId.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("CCDS_id"));
		refSeqId.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("Refseq_id"));
		ucscId.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("ucsc_id"));
		mimId.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("MIM_id"));
		functionDescriptionCol.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("Function_description"));
		diseaseDescriptionCol.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("Disease_description"));
		gwasAssociationCol.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("Trais_association_GWAS"));
		biologicalProcessCol.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("GO_biological_process"));
		cellularComponentCol.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("GO_cellular_component"));
		molecularFunctionCol.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("GO_molecular_function"));
		mouseGeneCol.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("MGI_mouse_gene"));
		mousePhenotypeCol.setCellValueFactory(new PropertyValueFactory<DbNSFP, String>("MGI_mouse_phenotype"));

	
	}    

}
