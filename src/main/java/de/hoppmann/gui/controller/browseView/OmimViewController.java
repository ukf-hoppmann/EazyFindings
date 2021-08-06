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
import de.hoppmann.databases.geneInfoDB.OMIM;
import javafx.beans.property.ReadOnlyIntegerProperty;
import javafx.beans.property.ReadOnlyIntegerWrapper;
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
public class OmimViewController implements Initializable {

	@FXML private TableView<OMIM> omimTableView;
	@FXML private TableColumn<OMIM, String> geneNameCol;
	@FXML private TableColumn<OMIM, String> geneAliasCol;
	@FXML private TableColumn<OMIM, String> longGeneNameCol;
	@FXML private TableColumn<OMIM, String> phenotypesCol;
	@FXML private TableColumn<OMIM, Integer> phenoMimIdCol;
	@FXML private TableColumn<OMIM, String> arCol;
	@FXML private TableColumn<OMIM, String> adCol;
	@FXML private TableColumn<OMIM, String> xlrCol;
	@FXML private TableColumn<OMIM, String> xldCol;
	@FXML private TableColumn<OMIM, Integer> mimIdCol;
	
	
	
	private List<OMIM> getGeneInfos (String geneName) {

		GeneInfoDB geneInfoDB = new GeneInfoDB();
		List<OMIM> resultList = geneInfoDB.getOmimInfoByGene(geneName);
		return resultList;
	}



	public void fillTable (Set<String> geneNameSet) {
		
		ObservableList<OMIM> resultList = FXCollections.observableArrayList();
		for (String geneName : geneNameSet) {
			resultList.addAll(getGeneInfos(geneName));
		}
		omimTableView.setItems(resultList);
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

    	geneNameCol.setCellValueFactory(new PropertyValueFactory<OMIM, String>("geneName"));
    	geneAliasCol.setCellValueFactory(new PropertyValueFactory<OMIM, String>("geneAlias"));
    	longGeneNameCol.setCellValueFactory(new PropertyValueFactory<OMIM, String>("longGeneName"));
    	phenotypesCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(newLineOnSemicolon(param.getValue().getPhenotypes())));
    	phenoMimIdCol.setCellValueFactory(new PropertyValueFactory<OMIM, Integer>("phenoMimId"));
    	arCol.setCellValueFactory(new PropertyValueFactory<OMIM, String>("AR"));
    	adCol.setCellValueFactory(new PropertyValueFactory<OMIM, String>("AD"));
    	xlrCol.setCellValueFactory(new PropertyValueFactory<OMIM, String>("XLR"));
    	xldCol.setCellValueFactory(new PropertyValueFactory<OMIM, String>("XLD"));
    	mimIdCol.setCellValueFactory(new PropertyValueFactory<OMIM, Integer>("omimGeneId"));
    
    
    }    
    
}
