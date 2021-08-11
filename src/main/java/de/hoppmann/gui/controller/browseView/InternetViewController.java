/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.browseView;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Set;

import de.hoppmann.databases.geneInfoDB.DbNSFP;
import de.hoppmann.databases.geneInfoDB.GeneInfoDB;
import de.hoppmann.databases.geneInfoDB.OMIM;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class InternetViewController implements Initializable {

    @FXML private ComboBox<String> omimCBox;
    @FXML private ComboBox<String> refSeqCBox;
    @FXML private ComboBox<String> hgmdCBox;
    @FXML private ComboBox<String> dbSnpCBox;
    @FXML private ComboBox<String> clinVarCBox;
    
    
    private Map<String, Integer> omimMap = new HashMap<String, Integer>();
    private Map<String, String> genePnomenMap;
    private Set<String> rsIdSet = new HashSet<String>();
    private Set<String> refSeqIdSet = new HashSet<String>();
    
    
    
    
    
    
    
    @FXML
    private void clinVarButtonAction (ActionEvent event) {
    	if (clinVarCBox.getValue() == null)
    		return;
    	String clinVarBaseURL = "https://www.ncbi.nlm.nih.gov/clinvar/?term=";
    	String geneName = clinVarCBox.getValue();
    	if (geneName == null)
    		return;
    	
    	String pNomen = genePnomenMap.get(geneName).replace("*", "ter");
//    	String chr = selectedRow.getAnnotation().getAnnotationId().getChr();
//    	String pos = selectedRow.getAnnotation().getAnnotationId().getEnd().toString();
//    	String variableURL = chr + "[chr]+AND+" + pos + "[chrpos37]";
    	String variableURL = geneName + "+AND+" + pNomen;
    	
    	openBrowser(clinVarBaseURL + variableURL);
    }
    
    
    
    
    
    
    @FXML
    private void omimButtonAction (ActionEvent event) {
    	
    	if (omimCBox.getValue() == null) {
    		return;
    	}
    	
    	String omimURL = "https://www.omim.org/entry/";
    	Integer omimId = omimMap.get(omimCBox.getValue());
    	
    	openBrowser(omimURL + omimId);
    	
    }
    
    
    
    
    
    
    @FXML
    private void refSeqButtonAction (ActionEvent event) {
    	if (refSeqCBox.getValue() == null) {
    		return;
    	}
    	String refSeqURL = "https://www.ncbi.nlm.nih.gov/gene/?term=";
//    	String refSeqURL = "https://www.ncbi.nlm.nih.gov/nuccore/";
    	
    	String refSeqId = refSeqCBox.getValue();
    	
    	openBrowser(refSeqURL + refSeqId);
    	
    }
    
    
    
    
    
    
    @FXML
    private void hgmdButtonAction (ActionEvent event) {
    	
    	if (hgmdCBox.getValue() == null) {
    		return;
    	}
    	
    	String hgmdURL = "https://portal.biobase-international.com/hgmd/pro/gene.php?gene=";
    	
    	String hgmdGeneName = hgmdCBox.getValue();
    	
    	openBrowser(hgmdURL + hgmdGeneName);
    	
    }
    
    
    
    
    @FXML
    private void dbsnpButtonAction (ActionEvent event) {
    	
    	if (dbSnpCBox.getValue() == null) {
    		return;
    	}
    	
    	String dbSnpURL = "https://www.ncbi.nlm.nih.gov/snp/";
    	String rsId = dbSnpCBox.getValue();
    	
    	openBrowser(dbSnpURL + rsId);
    	
    }
    
    
    
    
    
    
    
    private void openBrowser(String url) {
    	
    	try {
			Desktop.getDesktop().browse(new URI(url));
		} catch (IOException | URISyntaxException e) {
			e.printStackTrace();
		}
    	
    }
    
    
    
    
    
    
    
    
    private void getGeneInfos (Map<String, String> genePnomenMap, InputRepository input, InputRepositoryData selectedRow) {
    	
    	
    	List<OMIM> omimList = new ArrayList<OMIM>();
    	List<DbNSFP> dbnsfpList = new ArrayList<DbNSFP>();
    	
    	
    	for (String geneName : genePnomenMap.keySet()) {
    		
    		// get geneInfo from DB
    		omimList.addAll(new GeneInfoDB().getOmimInfoByGene(geneName));
    		dbnsfpList.addAll(new GeneInfoDB().getdbNSFPInfoByGene(geneName));
    		
    		
    		
        	// add rsId (from) for dbSNP if available
    		if (selectedRow.getAnnotation().getRsId() != null) {
    			rsIdSet.addAll(Arrays.asList(selectedRow.getAnnotation().getRsId().split(",")));
    		}
    		
    		
    	}
    	

    	for (OMIM curOmimEntry : omimList) {
    		omimMap.put(curOmimEntry.getGeneName(), curOmimEntry.getOmimGeneId());
    	}
    	
    	
    	
    	// add refseq ID if available
    	for (DbNSFP curDbnsfpEntry : dbnsfpList) {
    		if (curDbnsfpEntry.getRefseqId() != null && !curDbnsfpEntry.getRefseqId().isEmpty() && !curDbnsfpEntry.getRefseqId().equals(".")) {
    			Set<String> splitLine = new HashSet<String>(Arrays.asList(curDbnsfpEntry.getRefseqId().split(";")));
    			refSeqIdSet.addAll(splitLine);
    		}
    	}
    }
    

    
    
    
    
    
    
    
    
    private void fillBoxes (Map<String, String> genePnomenMap, InputRepositoryData selectedRow) {
    	
    	omimCBox.getItems().addAll(omimMap.keySet());
    	omimCBox.getSelectionModel().selectFirst();
    	
        refSeqCBox.getItems().addAll(genePnomenMap.keySet());
        refSeqCBox.getSelectionModel().selectFirst();
        
        hgmdCBox.getItems().addAll(genePnomenMap.keySet());
        hgmdCBox.getSelectionModel().selectFirst();
        
        clinVarCBox.getItems().addAll(genePnomenMap.keySet());
        clinVarCBox.getSelectionModel().selectFirst();
        
//        String chr = selectedRow.getAnnotation().getAnnotationId().getChr();
//        String pos = selectedRow.getAnnotation().getAnnotationId().getStart().toString();
//        clinVarCBox.getItems().add("chr" + chr + ":" + pos);
//        clinVarCBox.getSelectionModel().selectFirst();
        
        rsIdSet.remove("");
        dbSnpCBox.getItems().addAll(rsIdSet);
    	dbSnpCBox.getSelectionModel().selectFirst();
    	
    }
    
    
    
    
    
    public void init (Map<String, String> genePnomenMap, InputRepository input, InputRepositoryData selectedRow) {
    	this.genePnomenMap = genePnomenMap;
    	getGeneInfos(genePnomenMap, input, selectedRow);
    	fillBoxes(genePnomenMap, selectedRow);
    }
    
    
    
    
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
