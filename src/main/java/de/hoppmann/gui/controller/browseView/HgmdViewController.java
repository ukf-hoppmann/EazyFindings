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

import de.hoppmann.databases.geneInfoDB.GeneInfoDB;
import de.hoppmann.databases.geneInfoDB.HGMD;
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
public class HgmdViewController implements Initializable {

	@FXML private TableView<HGMD> hgmdTableView;
	@FXML private TableColumn<HGMD, String> geneCol;
	@FXML private TableColumn<HGMD, String> accessionCol;
	@FXML private TableColumn<HGMD, String> codonChangeCol;
	@FXML private TableColumn<HGMD, String> aaChangeCol;
	@FXML private TableColumn<HGMD, String> cNomenCol;
	@FXML private TableColumn<HGMD, String> pNomenCol;
	@FXML private TableColumn<HGMD, String> variantClassVolCol;
	@FXML private TableColumn<HGMD, String> reportedPhenotypeCol;
	@FXML private TableColumn<HGMD, String> referenceCol;





	private List<HGMD> getGeneInfos (String geneName) {

		GeneInfoDB geneInfoDB = new GeneInfoDB();
		List<HGMD> resultList = geneInfoDB.getHGMDInfoByGene(geneName);
		return resultList;
	}



	public void fillTable (Set<String> geneNameSet) {

		ObservableList<HGMD> resultList = FXCollections.observableArrayList();
		for (String geneName : geneNameSet) {
			resultList.addAll(getGeneInfos(geneName));
		}
		hgmdTableView.setItems(resultList);
	}







	/**
	 * Initializes the controller class.
	 */
	@Override
	public void initialize(URL url, ResourceBundle rb) {

		geneCol.setCellValueFactory(new PropertyValueFactory<HGMD, String>("geneName"));
		accessionCol.setCellValueFactory(new PropertyValueFactory<HGMD, String>("HGMD_accession"));
		codonChangeCol.setCellValueFactory(new PropertyValueFactory<HGMD, String>("HGMD_codon_change"));
		aaChangeCol.setCellValueFactory(new PropertyValueFactory<HGMD, String>("HGMD_amino_acid_change"));
		cNomenCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getpNomen()));
		pNomenCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getcNomen()));
		variantClassVolCol.setCellValueFactory(new PropertyValueFactory<HGMD, String>("Variant_Class"));
		reportedPhenotypeCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getReported_phenotype()));
		referenceCol.setCellValueFactory(new PropertyValueFactory<HGMD, String>("Reference"));
	}    

}
