package de.hoppmann.gui.controller.seqManager;

import java.net.URL;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

import org.controlsfx.control.textfield.TextFields;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class RunInfoEntryMaskController implements Initializable{

    @FXML private ComboBox<String> sequencerBox;
    @FXML private TextField runNumberField;
    @FXML private TextField barcode1Field;
    @FXML private ComboBox<String> barcode1IndexCBox;
    @FXML private TextField barcode2Field;
    @FXML private ComboBox<String> barcode2IndexCBox;
    @FXML private TextField chemistryField;
    @FXML private TextArea runNotesArea;
    @FXML private DatePicker runDatePicker;

    private RunInfo runInfo;
    private PatientInfo patInfo;
    private final ObservableList<String> seqBoxOptions = 
            FXCollections.observableArrayList("NextSeq", "Proton", "SOLiD"); 

	
    
    
    @FXML
    private void saveButtonAction (ActionEvent event) {
    	
    	retrieveEntries();
    	DbConnectionHolder.getSeqManagerDB().persist(patInfo, runInfo);
    	Stage stage = (Stage) runNotesArea.getScene().getWindow();
    	stage.close();
    }
	
    
    @FXML
    private void cancelButtonAction (ActionEvent event) {
    	runInfo = null;
    	Stage stage = (Stage) runNotesArea.getScene().getWindow();
    	stage.close();
    }
	
    
    private void fillFields () {
    	sequencerBox.setValue(runInfo.getSequencer());
    	runNumberField.setText(runInfo.getRunNumber());
    	barcode1IndexCBox.setValue(runInfo.getBarcode1Index());
    	barcode1Field.setText(runInfo.getBarcode1());
    	barcode2IndexCBox.setValue(runInfo.getBarcode2Index());
    	barcode2Field.setText(runInfo.getBarcode2());
    	chemistryField.setText(runInfo.getRunChemistry());
    	runNotesArea.setText(runInfo.getRunNotes());
    	if (runInfo.getRunDate() != null) {
    		try {
				runDatePicker.setValue(LocalDate.parse(runInfo.getRunDate()));
			} catch (Exception e) {
				runDatePicker.setValue(null);
			}
    	}
    	
    	
    }
    
    
    private void retrieveEntries () {
    	
    	runInfo.setSequencer(sequencerBox.getValue());
    	runInfo.setRunNumber(runNumberField.getText());
    	runInfo.setBarcode1Index(barcode1IndexCBox.getValue());
    	runInfo.setBarcode1(barcode1Field.getText());
    	runInfo.setBarcode2Index(barcode2IndexCBox.getValue());
    	runInfo.setBarcode2(barcode2Field.getText());
    	runInfo.setRunChemistry(chemistryField.getText());
    	runInfo.setRunNotes(runNotesArea.getText());
    	
    	if (runDatePicker.getValue() != null) {
    		runInfo.setRunDate(runDatePicker.getValue().toString());
    	} else {
    		runInfo.setRunDate("");
    	}
    }
    
    
    public void init(PatientInfo patInfo, RunInfo runInfo) {
    	this.runInfo = runInfo;
    	this.patInfo = patInfo;
    	fillFields();
    }
    
    
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		
		sequencerBox.setEditable(true);
		sequencerBox.getItems().setAll(seqBoxOptions);
		
		
		barcode1IndexCBox.setEditable(true);
		List<String> barcodeIndices = new LinkedList<String>(IndexMaps.barcodeIndexMap.keySet());
		Collections.sort(barcodeIndices);
		barcode1IndexCBox.getItems().addAll(barcodeIndices);
		TextFields.bindAutoCompletion(barcode1IndexCBox.getEditor(), IndexMaps.barcodeIndexMap.keySet());
		barcode1IndexCBox.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				if (IndexMaps.barcodeIndexMap.containsKey(newValue)) {
					barcode1Field.setText(IndexMaps.barcodeIndexMap.get(newValue).get(0));
					barcode2Field.setText(IndexMaps.barcodeIndexMap.get(newValue).get(1));
					
				}
			}
		});
		
		
//		barcode2IndexCBox.setEditable(false);
//		barcode2IndexCBox.getItems().addAll(IndexMaps.barcode2IndexMap.keySet());
//		TextFields.bindAutoCompletion(barcode2IndexCBox.getEditor(), IndexMaps.barcode2IndexMap.keySet());
//		barcode2IndexCBox.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>() {
//			@Override
//			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
//				if (IndexMaps.barcode2IndexMap.containsKey(newValue)) {
//					barcode2Field.setText(IndexMaps.barcode2IndexMap.get(newValue));
//				}
//			}
//		});
		
		
		
	}


	public RunInfo getRunInfo() {
		return runInfo;
	}
	
	
	
	
	private static class IndexMaps {
		
		protected static Map<String, List<String>> barcodeIndexMap = new HashMap<String, List<String>>();
		
//		protected static Map<String, String> barcode2IndexMap = new HashMap<String, String>();
		
		static {
			barcodeIndexMap.put("UDI_A_A01", new LinkedList<String>(Arrays.asList("TATCTTCAGC", "CGAATATTGG")));
			barcodeIndexMap.put("UDI_A_B01", new LinkedList<String>(Arrays.asList("TGCACGGATA", "GTTGTCTGCG")));
			barcodeIndexMap.put("UDI_A_C01", new LinkedList<String>(Arrays.asList("GGTTGATAGA", "TCTGCTCCGA")));
			barcodeIndexMap.put("UDI_A_D01", new LinkedList<String>(Arrays.asList("ACTCCTGCCT", "CTACGGACTC")));
			barcodeIndexMap.put("UDI_A_E01", new LinkedList<String>(Arrays.asList("CCGATAGTCG", "ACGTGAACAT")));
			barcodeIndexMap.put("UDI_A_F01", new LinkedList<String>(Arrays.asList("CAAGATCGAA", "AACCATCGAA")));
			barcodeIndexMap.put("UDI_A_G01", new LinkedList<String>(Arrays.asList("AGGCTCCTTC", "TGCACGGATA")));
			barcodeIndexMap.put("UDI_A_H01", new LinkedList<String>(Arrays.asList("ATACGGATAG", "CTCTGCGCTT")));
			barcodeIndexMap.put("UDI_A_A02", new LinkedList<String>(Arrays.asList("AATAGCCTCA", "ACTAAGTCGG")));
			barcodeIndexMap.put("UDI_A_B02", new LinkedList<String>(Arrays.asList("CTGCAATCGG", "CGATGCAGAA")));
			barcodeIndexMap.put("UDI_A_C02", new LinkedList<String>(Arrays.asList("CCTGAGTTAT", "TGGCACTTCC")));
			barcodeIndexMap.put("UDI_A_D02", new LinkedList<String>(Arrays.asList("GACGTCCAGA", "GGTTGAATCT")));
			barcodeIndexMap.put("UDI_A_E02", new LinkedList<String>(Arrays.asList("GAATAATCGG", "ATCTCCTGAA")));
			barcodeIndexMap.put("UDI_A_F02", new LinkedList<String>(Arrays.asList("CGGAGTGTGT", "CAGACGCCTT")));
			barcodeIndexMap.put("UDI_A_G02", new LinkedList<String>(Arrays.asList("TTACCGACCG", "TGTCAAGCGT")));
			barcodeIndexMap.put("UDI_A_H02", new LinkedList<String>(Arrays.asList("AGTGTTCGCC", "TCACTTCATG")));
			barcodeIndexMap.put("UDI_A_A03", new LinkedList<String>(Arrays.asList("CTACGTTCTT", "CAGGTCGTAA")));
			barcodeIndexMap.put("UDI_A_B03", new LinkedList<String>(Arrays.asList("TCGACACGAA", "CGGCTTGCAT")));
			barcodeIndexMap.put("UDI_A_C03", new LinkedList<String>(Arrays.asList("CCGATAACTT", "GTATACGGAG")));
			barcodeIndexMap.put("UDI_A_D03", new LinkedList<String>(Arrays.asList("TTGGACATCG", "GACCAGATTC")));
			barcodeIndexMap.put("UDI_A_E03", new LinkedList<String>(Arrays.asList("AACGTTGAGA", "TTACCGACCG")));
			barcodeIndexMap.put("UDI_A_F03", new LinkedList<String>(Arrays.asList("GGCCAGTGAA", "CATTAGCAGA")));
			barcodeIndexMap.put("UDI_A_G03", new LinkedList<String>(Arrays.asList("ATGTCTCCGG", "CGAATAAGAG")));
			barcodeIndexMap.put("UDI_A_H03", new LinkedList<String>(Arrays.asList("GAAGGCGTTC", "GCTAGAGGTG")));
			barcodeIndexMap.put("UDI_A_A04", new LinkedList<String>(Arrays.asList("TGTTCCTAGA", "CGGTAAGTAA")));
			barcodeIndexMap.put("UDI_A_B04", new LinkedList<String>(Arrays.asList("CTCTCGAGGT", "TAAGGCATAG")));
			barcodeIndexMap.put("UDI_A_C04", new LinkedList<String>(Arrays.asList("CTGTACGGTA", "CGTACCTTCC")));
			barcodeIndexMap.put("UDI_A_D04", new LinkedList<String>(Arrays.asList("CTTATGGCAA", "ACGTCTCCTC")));
			barcodeIndexMap.put("UDI_A_E04", new LinkedList<String>(Arrays.asList("TCCGCATAGC", "TGCCTTGCGT")));
			barcodeIndexMap.put("UDI_A_F04", new LinkedList<String>(Arrays.asList("GCAAGCACCT", "CGTCAGGATA")));
			barcodeIndexMap.put("UDI_A_G04", new LinkedList<String>(Arrays.asList("GCCTGTCCTA", "AGCGGTCTTC")));
			barcodeIndexMap.put("UDI_A_H04", new LinkedList<String>(Arrays.asList("ACTGTCTATC", "GTCCACGTTG")));
			barcodeIndexMap.put("UDI_A_A05", new LinkedList<String>(Arrays.asList("CGTCCATGTA", "CGAGCACTTA")));
			barcodeIndexMap.put("UDI_A_B05", new LinkedList<String>(Arrays.asList("CTAACTGCAA", "CTACGATGTG")));
			barcodeIndexMap.put("UDI_A_C05", new LinkedList<String>(Arrays.asList("TGCTTGTGGT", "CCTCGGTAGT")));
			barcodeIndexMap.put("UDI_A_D05", new LinkedList<String>(Arrays.asList("TGTAAGCACA", "AGAACACATC")));
			barcodeIndexMap.put("UDI_A_E05", new LinkedList<String>(Arrays.asList("CTCGTTGCGT", "TACGACACTT")));
			barcodeIndexMap.put("UDI_A_F05", new LinkedList<String>(Arrays.asList("GCTAGAGGTG", "GTGGTTCTCC")));
			barcodeIndexMap.put("UDI_A_G05", new LinkedList<String>(Arrays.asList("AAGCGGAGAA", "AGTTCGTACA")));
			barcodeIndexMap.put("UDI_A_H05", new LinkedList<String>(Arrays.asList("AATGACGCTG", "GCACTCATCC")));
			barcodeIndexMap.put("UDI_A_A06", new LinkedList<String>(Arrays.asList("TTGGTACGCG", "TGTCCTACTA")));
			barcodeIndexMap.put("UDI_A_B06", new LinkedList<String>(Arrays.asList("TGAAGGTGAA", "AACGAGGCGT")));
			barcodeIndexMap.put("UDI_A_C06", new LinkedList<String>(Arrays.asList("GTAGTGGCTT", "AACAGCGGTG")));
			barcodeIndexMap.put("UDI_A_D06", new LinkedList<String>(Arrays.asList("CGTAACAGAA", "CCGCTATAGA")));
			barcodeIndexMap.put("UDI_A_E06", new LinkedList<String>(Arrays.asList("AAGGCCATAA", "TGTCCATCGG")));
			barcodeIndexMap.put("UDI_A_F06", new LinkedList<String>(Arrays.asList("TTCATAGACC", "GCATGTTGAA")));
			barcodeIndexMap.put("UDI_A_G06", new LinkedList<String>(Arrays.asList("CCAACTCCGA", "GCGTTACTCC")));
			barcodeIndexMap.put("UDI_A_H06", new LinkedList<String>(Arrays.asList("CACGAGTATG", "CGCTAAGGCT")));
			barcodeIndexMap.put("UDI_A_A07", new LinkedList<String>(Arrays.asList("CCGCTACCAA", "ACTGAGGTAA")));
			barcodeIndexMap.put("UDI_A_B07", new LinkedList<String>(Arrays.asList("CTGAACCTCC", "ACAATGCCTG")));
			barcodeIndexMap.put("UDI_A_C07", new LinkedList<String>(Arrays.asList("GGCCTTGTTA", "CGTGGAACAC")));
			barcodeIndexMap.put("UDI_A_D07", new LinkedList<String>(Arrays.asList("TTAACGCAGA", "GGCGGATCAA")));
			barcodeIndexMap.put("UDI_A_E07", new LinkedList<String>(Arrays.asList("AGGTAGTGCG", "ATCAGCCTCC")));
			barcodeIndexMap.put("UDI_A_F07", new LinkedList<String>(Arrays.asList("CGTGTAACTT", "TTGTCACGTT")));
			barcodeIndexMap.put("UDI_A_G07", new LinkedList<String>(Arrays.asList("ACTTGTGACG", "GGAGCTTGTG")));
			barcodeIndexMap.put("UDI_A_H07", new LinkedList<String>(Arrays.asList("CCATGCGTTG", "GACAACACGG")));
			barcodeIndexMap.put("UDI_A_A08", new LinkedList<String>(Arrays.asList("CCTTGTAGCG", "GCTGGCTCAA")));
			barcodeIndexMap.put("UDI_A_B08", new LinkedList<String>(Arrays.asList("ACATACGTGA", "TCTGTAACGC")));
			barcodeIndexMap.put("UDI_A_C08", new LinkedList<String>(Arrays.asList("CTTGATATCC", "AATGTCTGGA")));
			barcodeIndexMap.put("UDI_A_D08", new LinkedList<String>(Arrays.asList("CAGCCGATGT", "AAGAGTTCGA")));
			barcodeIndexMap.put("UDI_A_E08", new LinkedList<String>(Arrays.asList("TCATGCGCTA", "CCGAGAAGGT")));
			barcodeIndexMap.put("UDI_A_F08", new LinkedList<String>(Arrays.asList("ACTCCGTCCA", "GTTGGCGTCT")));
			barcodeIndexMap.put("UDI_A_G08", new LinkedList<String>(Arrays.asList("GACAGCCTTG", "ATTACGGTTG")));
			barcodeIndexMap.put("UDI_A_H08", new LinkedList<String>(Arrays.asList("CGGTTATCTG", "CAACGCATAA")));
			barcodeIndexMap.put("UDI_A_A09", new LinkedList<String>(Arrays.asList("TACTCCACGG", "GTTCTCATAG")));
			barcodeIndexMap.put("UDI_A_B09", new LinkedList<String>(Arrays.asList("ACTTCCGGCA", "CGTGTAACTT")));
			barcodeIndexMap.put("UDI_A_C09", new LinkedList<String>(Arrays.asList("GTGAAGCTGC", "CTCACATTGC")));
			barcodeIndexMap.put("UDI_A_D09", new LinkedList<String>(Arrays.asList("TTGCTCTTCT", "TGCGACTTCG")));
			barcodeIndexMap.put("UDI_A_E09", new LinkedList<String>(Arrays.asList("AACGCACGTA", "TTGAATCAGG")));
			barcodeIndexMap.put("UDI_A_F09", new LinkedList<String>(Arrays.asList("TTACTGCAGG", "GCACGTTCTA")));
			barcodeIndexMap.put("UDI_A_G09", new LinkedList<String>(Arrays.asList("CCAGTTGAGG", "ACCTTGCGAA")));
			barcodeIndexMap.put("UDI_A_H09", new LinkedList<String>(Arrays.asList("TGTGCGTTAA", "TCGGCATTAA")));
			barcodeIndexMap.put("UDI_A_A10", new LinkedList<String>(Arrays.asList("ACTAGTGCTT", "ACTCTGTTCT")));
			barcodeIndexMap.put("UDI_A_B10", new LinkedList<String>(Arrays.asList("CGTGGAACAC", "GAACAGATGG")));
			barcodeIndexMap.put("UDI_A_C10", new LinkedList<String>(Arrays.asList("ATGGAAGTGG", "CACCTACGAA")));
			barcodeIndexMap.put("UDI_A_D10", new LinkedList<String>(Arrays.asList("TGAGATCACA", "TGTACCGTGC")));
			barcodeIndexMap.put("UDI_A_E10", new LinkedList<String>(Arrays.asList("GTCCTTGGTG", "CCTCTTGACA")));
			barcodeIndexMap.put("UDI_A_F10", new LinkedList<String>(Arrays.asList("GAGCGTGGAA", "GTACCTTAGA")));
			barcodeIndexMap.put("UDI_A_G10", new LinkedList<String>(Arrays.asList("CACACGCTGT", "GTCTCCGTTC")));
			barcodeIndexMap.put("UDI_A_H10", new LinkedList<String>(Arrays.asList("TGGTTGTACA", "GATGGTAGCG")));
			barcodeIndexMap.put("UDI_A_A11", new LinkedList<String>(Arrays.asList("ATCACTCACA", "GTTACCGTAA")));
			barcodeIndexMap.put("UDI_A_B11", new LinkedList<String>(Arrays.asList("CGGAGGTAGA", "TCCATCTGAA")));
			barcodeIndexMap.put("UDI_A_C11", new LinkedList<String>(Arrays.asList("GAGTTGACAA", "ACAGATGCTA")));
			barcodeIndexMap.put("UDI_A_D11", new LinkedList<String>(Arrays.asList("GCCGAACTTG", "GATCTCGTCC")));
			barcodeIndexMap.put("UDI_A_E11", new LinkedList<String>(Arrays.asList("AGGCCTCACA", "AACAGAACCT")));
			barcodeIndexMap.put("UDI_A_F11", new LinkedList<String>(Arrays.asList("TCTCTGTTAG", "CACGAGTATG")));
			barcodeIndexMap.put("UDI_A_G11", new LinkedList<String>(Arrays.asList("TCCGACGATT", "TGGTATCCGG")));
			barcodeIndexMap.put("UDI_A_H11", new LinkedList<String>(Arrays.asList("AGGCTATGTT", "CGGTGGACAT")));
			barcodeIndexMap.put("UDI_A_A12", new LinkedList<String>(Arrays.asList("CGTTCTCTTG", "CCACTTGGTG")));
			barcodeIndexMap.put("UDI_A_B12", new LinkedList<String>(Arrays.asList("TTGTCTATGG", "GTGTACTCAA")));
			barcodeIndexMap.put("UDI_A_C12", new LinkedList<String>(Arrays.asList("GATGGATACA", "TACGGAACCG")));
			barcodeIndexMap.put("UDI_A_D12", new LinkedList<String>(Arrays.asList("CACTTAGGCG", "TAGGACCTCC")));
			barcodeIndexMap.put("UDI_A_E12", new LinkedList<String>(Arrays.asList("ACACTGGCTA", "TCCAAGCAGG")));
			barcodeIndexMap.put("UDI_A_F12", new LinkedList<String>(Arrays.asList("ATCGCCACTG", "CTGACGTGAA")));
			barcodeIndexMap.put("UDI_A_G12", new LinkedList<String>(Arrays.asList("CTGACGTGAA", "AGGCTATGTT")));
			barcodeIndexMap.put("UDI_A_H12", new LinkedList<String>(Arrays.asList("TCAATCGTCT", "GACTATGTCA")));
		}		
		
	}
	
	
	
	
	
}
