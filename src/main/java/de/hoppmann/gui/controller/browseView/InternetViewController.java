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

import de.hoppmann.databases.configDB.config.ConfigDB;
import de.hoppmann.databases.configDB.config.User;
import de.hoppmann.databases.geneInfoDB.DbNSFP;
import de.hoppmann.databases.geneInfoDB.GeneInfoDB;
import de.hoppmann.databases.geneInfoDB.OMIM;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableData;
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
    
    
    private Map<String, Integer> omimMap = new HashMap<String, Integer>();
    private Set<String> rsIdSet = new HashSet<String>();
    private Set<String> refSeqIdSet = new HashSet<String>();
    
    
    
    
    
    
    
    
    
    
    
    
    
    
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
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    private void getGeneInfos (Set<String> geneNameSet, InputRepository input, TableData selectedRow) {
    	
    	
    	List<OMIM> omimList = new ArrayList<OMIM>();
    	List<DbNSFP> dbnsfpList = new ArrayList<DbNSFP>();
    	
    	for (String geneName : geneNameSet) {
    		
    		// get geneInfo from DB
    		omimList.addAll(new GeneInfoDB().getOmimInfoByGene(geneName));
    		dbnsfpList.addAll(new GeneInfoDB().getdbNSFPInfoByGene(geneName));
    		
    		
    		
        	// add rsId (from) for dbSNP if available
    		User user = ConfigDB.getInstance().getUser();
    		if (user.getRsIdCol() != null && input.getHeaderMap().get(user.getRsIdCol()) != null) {
    			rsIdSet.addAll(selectedRow.getSplitEntry(input.getHeaderMap().get(user.getRsIdCol()), ","));
    		}
    		
    		
    	}
    	

    	for (OMIM curOmimEntry : omimList) {
    		omimMap.put(curOmimEntry.getGeneName(), curOmimEntry.getMimId());
    	}
    	
    	
    	
    	// add refseq ID if available
    	for (DbNSFP curDbnsfpEntry : dbnsfpList) {
    		if (curDbnsfpEntry.getRefseqId() != null && !curDbnsfpEntry.getRefseqId().isEmpty() && !curDbnsfpEntry.getRefseqId().equals(".")) {
    			Set<String> splitLine = new HashSet<String>(Arrays.asList(curDbnsfpEntry.getRefseqId().split(";")));
    			refSeqIdSet.addAll(splitLine);
    		}
    	}

    	
    	
    	

    	
    	
    }
    
    
    
    
    
    
    
    private void fillBoxes (Set<String> geneNameSet) {
    	
    	omimCBox.getItems().addAll(omimMap.keySet());
    	omimCBox.getSelectionModel().selectFirst();
    	
        refSeqCBox.getItems().addAll(geneNameSet);
        refSeqCBox.getSelectionModel().selectFirst();
        
        hgmdCBox.getItems().addAll(geneNameSet);
        hgmdCBox.getSelectionModel().selectFirst();
        
        rsIdSet.remove("");
        dbSnpCBox.getItems().addAll(rsIdSet);
    	dbSnpCBox.getSelectionModel().selectFirst();
    	
    }
    
    
    
    
    
    
    public void init (Set<String> geneNameSet, InputRepository input, TableData selectedRow) {
    	getGeneInfos(geneNameSet, input, selectedRow);
    	fillBoxes(geneNameSet);
    }
    
    
    
    
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
