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
			barcodeIndexMap.put("UDI_A_A01", new LinkedList<String>(Arrays.asList("CGAATATTGG", "TATCTTCAGC")));
			barcodeIndexMap.put("UDI_A_B01", new LinkedList<String>(Arrays.asList("GTTGTCTGCG", "TGCACGGATA")));
			barcodeIndexMap.put("UDI_A_C01", new LinkedList<String>(Arrays.asList("TCTGCTCCGA", "GGTTGATAGA")));
			barcodeIndexMap.put("UDI_A_D01", new LinkedList<String>(Arrays.asList("CTACGGACTC", "ACTCCTGCCT")));
			barcodeIndexMap.put("UDI_A_E01", new LinkedList<String>(Arrays.asList("ACGTGAACAT", "CCGATAGTCG")));
			barcodeIndexMap.put("UDI_A_F01", new LinkedList<String>(Arrays.asList("AACCATCGAA", "CAAGATCGAA")));
			barcodeIndexMap.put("UDI_A_G01", new LinkedList<String>(Arrays.asList("TGCACGGATA", "AGGCTCCTTC")));
			barcodeIndexMap.put("UDI_A_H01", new LinkedList<String>(Arrays.asList("CTCTGCGCTT", "ATACGGATAG")));
			barcodeIndexMap.put("UDI_A_A02", new LinkedList<String>(Arrays.asList("ACTAAGTCGG", "AATAGCCTCA")));
			barcodeIndexMap.put("UDI_A_B02", new LinkedList<String>(Arrays.asList("CGATGCAGAA", "CTGCAATCGG")));
			barcodeIndexMap.put("UDI_A_C02", new LinkedList<String>(Arrays.asList("TGGCACTTCC", "CCTGAGTTAT")));
			barcodeIndexMap.put("UDI_A_D02", new LinkedList<String>(Arrays.asList("GGTTGAATCT", "GACGTCCAGA")));
			barcodeIndexMap.put("UDI_A_E02", new LinkedList<String>(Arrays.asList("ATCTCCTGAA", "GAATAATCGG")));
			barcodeIndexMap.put("UDI_A_F02", new LinkedList<String>(Arrays.asList("CAGACGCCTT", "CGGAGTGTGT")));
			barcodeIndexMap.put("UDI_A_G02", new LinkedList<String>(Arrays.asList("TGTCAAGCGT", "TTACCGACCG")));
			barcodeIndexMap.put("UDI_A_H02", new LinkedList<String>(Arrays.asList("TCACTTCATG", "AGTGTTCGCC")));
			barcodeIndexMap.put("UDI_A_A03", new LinkedList<String>(Arrays.asList("CAGGTCGTAA", "CTACGTTCTT")));
			barcodeIndexMap.put("UDI_A_B03", new LinkedList<String>(Arrays.asList("CGGCTTGCAT", "TCGACACGAA")));
			barcodeIndexMap.put("UDI_A_C03", new LinkedList<String>(Arrays.asList("GTATACGGAG", "CCGATAACTT")));
			barcodeIndexMap.put("UDI_A_D03", new LinkedList<String>(Arrays.asList("GACCAGATTC", "TTGGACATCG")));
			barcodeIndexMap.put("UDI_A_E03", new LinkedList<String>(Arrays.asList("TTACCGACCG", "AACGTTGAGA")));
			barcodeIndexMap.put("UDI_A_F03", new LinkedList<String>(Arrays.asList("CATTAGCAGA", "GGCCAGTGAA")));
			barcodeIndexMap.put("UDI_A_G03", new LinkedList<String>(Arrays.asList("CGAATAAGAG", "ATGTCTCCGG")));
			barcodeIndexMap.put("UDI_A_H03", new LinkedList<String>(Arrays.asList("GCTAGAGGTG", "GAAGGCGTTC")));
			barcodeIndexMap.put("UDI_A_A04", new LinkedList<String>(Arrays.asList("CGGTAAGTAA", "TGTTCCTAGA")));
			barcodeIndexMap.put("UDI_A_B04", new LinkedList<String>(Arrays.asList("TAAGGCATAG", "CTCTCGAGGT")));
			barcodeIndexMap.put("UDI_A_C04", new LinkedList<String>(Arrays.asList("CGTACCTTCC", "CTGTACGGTA")));
			barcodeIndexMap.put("UDI_A_D04", new LinkedList<String>(Arrays.asList("ACGTCTCCTC", "CTTATGGCAA")));
			barcodeIndexMap.put("UDI_A_E04", new LinkedList<String>(Arrays.asList("TGCCTTGCGT", "TCCGCATAGC")));
			barcodeIndexMap.put("UDI_A_F04", new LinkedList<String>(Arrays.asList("CGTCAGGATA", "GCAAGCACCT")));
			barcodeIndexMap.put("UDI_A_G04", new LinkedList<String>(Arrays.asList("AGCGGTCTTC", "GCCTGTCCTA")));
			barcodeIndexMap.put("UDI_A_H04", new LinkedList<String>(Arrays.asList("GTCCACGTTG", "ACTGTCTATC")));
			barcodeIndexMap.put("UDI_A_A05", new LinkedList<String>(Arrays.asList("CGAGCACTTA", "CGTCCATGTA")));
			barcodeIndexMap.put("UDI_A_B05", new LinkedList<String>(Arrays.asList("CTACGATGTG", "CTAACTGCAA")));
			barcodeIndexMap.put("UDI_A_C05", new LinkedList<String>(Arrays.asList("CCTCGGTAGT", "TGCTTGTGGT")));
			barcodeIndexMap.put("UDI_A_D05", new LinkedList<String>(Arrays.asList("AGAACACATC", "TGTAAGCACA")));
			barcodeIndexMap.put("UDI_A_E05", new LinkedList<String>(Arrays.asList("TACGACACTT", "CTCGTTGCGT")));
			barcodeIndexMap.put("UDI_A_F05", new LinkedList<String>(Arrays.asList("GTGGTTCTCC", "GCTAGAGGTG")));
			barcodeIndexMap.put("UDI_A_G05", new LinkedList<String>(Arrays.asList("AGTTCGTACA", "AAGCGGAGAA")));
			barcodeIndexMap.put("UDI_A_H05", new LinkedList<String>(Arrays.asList("GCACTCATCC", "AATGACGCTG")));
			barcodeIndexMap.put("UDI_A_A06", new LinkedList<String>(Arrays.asList("TGTCCTACTA", "TTGGTACGCG")));
			barcodeIndexMap.put("UDI_A_B06", new LinkedList<String>(Arrays.asList("AACGAGGCGT", "TGAAGGTGAA")));
			barcodeIndexMap.put("UDI_A_C06", new LinkedList<String>(Arrays.asList("AACAGCGGTG", "GTAGTGGCTT")));
			barcodeIndexMap.put("UDI_A_D06", new LinkedList<String>(Arrays.asList("CCGCTATAGA", "CGTAACAGAA")));
			barcodeIndexMap.put("UDI_A_E06", new LinkedList<String>(Arrays.asList("TGTCCATCGG", "AAGGCCATAA")));
			barcodeIndexMap.put("UDI_A_F06", new LinkedList<String>(Arrays.asList("GCATGTTGAA", "TTCATAGACC")));
			barcodeIndexMap.put("UDI_A_G06", new LinkedList<String>(Arrays.asList("GCGTTACTCC", "CCAACTCCGA")));
			barcodeIndexMap.put("UDI_A_H06", new LinkedList<String>(Arrays.asList("CGCTAAGGCT", "CACGAGTATG")));
			barcodeIndexMap.put("UDI_A_A07", new LinkedList<String>(Arrays.asList("ACTGAGGTAA", "CCGCTACCAA")));
			barcodeIndexMap.put("UDI_A_B07", new LinkedList<String>(Arrays.asList("ACAATGCCTG", "CTGAACCTCC")));
			barcodeIndexMap.put("UDI_A_C07", new LinkedList<String>(Arrays.asList("CGTGGAACAC", "GGCCTTGTTA")));
			barcodeIndexMap.put("UDI_A_D07", new LinkedList<String>(Arrays.asList("GGCGGATCAA", "TTAACGCAGA")));
			barcodeIndexMap.put("UDI_A_E07", new LinkedList<String>(Arrays.asList("ATCAGCCTCC", "AGGTAGTGCG")));
			barcodeIndexMap.put("UDI_A_F07", new LinkedList<String>(Arrays.asList("TTGTCACGTT", "CGTGTAACTT")));
			barcodeIndexMap.put("UDI_A_G07", new LinkedList<String>(Arrays.asList("GGAGCTTGTG", "ACTTGTGACG")));
			barcodeIndexMap.put("UDI_A_H07", new LinkedList<String>(Arrays.asList("GACAACACGG", "CCATGCGTTG")));
			barcodeIndexMap.put("UDI_A_A08", new LinkedList<String>(Arrays.asList("GCTGGCTCAA", "CCTTGTAGCG")));
			barcodeIndexMap.put("UDI_A_B08", new LinkedList<String>(Arrays.asList("TCTGTAACGC", "ACATACGTGA")));
			barcodeIndexMap.put("UDI_A_C08", new LinkedList<String>(Arrays.asList("AATGTCTGGA", "CTTGATATCC")));
			barcodeIndexMap.put("UDI_A_D08", new LinkedList<String>(Arrays.asList("AAGAGTTCGA", "CAGCCGATGT")));
			barcodeIndexMap.put("UDI_A_E08", new LinkedList<String>(Arrays.asList("CCGAGAAGGT", "TCATGCGCTA")));
			barcodeIndexMap.put("UDI_A_F08", new LinkedList<String>(Arrays.asList("GTTGGCGTCT", "ACTCCGTCCA")));
			barcodeIndexMap.put("UDI_A_G08", new LinkedList<String>(Arrays.asList("ATTACGGTTG", "GACAGCCTTG")));
			barcodeIndexMap.put("UDI_A_H08", new LinkedList<String>(Arrays.asList("CAACGCATAA", "CGGTTATCTG")));
			barcodeIndexMap.put("UDI_A_A09", new LinkedList<String>(Arrays.asList("GTTCTCATAG", "TACTCCACGG")));
			barcodeIndexMap.put("UDI_A_B09", new LinkedList<String>(Arrays.asList("CGTGTAACTT", "ACTTCCGGCA")));
			barcodeIndexMap.put("UDI_A_C09", new LinkedList<String>(Arrays.asList("CTCACATTGC", "GTGAAGCTGC")));
			barcodeIndexMap.put("UDI_A_D09", new LinkedList<String>(Arrays.asList("TGCGACTTCG", "TTGCTCTTCT")));
			barcodeIndexMap.put("UDI_A_E09", new LinkedList<String>(Arrays.asList("TTGAATCAGG", "AACGCACGTA")));
			barcodeIndexMap.put("UDI_A_F09", new LinkedList<String>(Arrays.asList("GCACGTTCTA", "TTACTGCAGG")));
			barcodeIndexMap.put("UDI_A_G09", new LinkedList<String>(Arrays.asList("ACCTTGCGAA", "CCAGTTGAGG")));
			barcodeIndexMap.put("UDI_A_H09", new LinkedList<String>(Arrays.asList("TCGGCATTAA", "TGTGCGTTAA")));
			barcodeIndexMap.put("UDI_A_A10", new LinkedList<String>(Arrays.asList("ACTCTGTTCT", "ACTAGTGCTT")));
			barcodeIndexMap.put("UDI_A_B10", new LinkedList<String>(Arrays.asList("GAACAGATGG", "CGTGGAACAC")));
			barcodeIndexMap.put("UDI_A_C10", new LinkedList<String>(Arrays.asList("CACCTACGAA", "ATGGAAGTGG")));
			barcodeIndexMap.put("UDI_A_D10", new LinkedList<String>(Arrays.asList("TGTACCGTGC", "TGAGATCACA")));
			barcodeIndexMap.put("UDI_A_E10", new LinkedList<String>(Arrays.asList("CCTCTTGACA", "GTCCTTGGTG")));
			barcodeIndexMap.put("UDI_A_F10", new LinkedList<String>(Arrays.asList("GTACCTTAGA", "GAGCGTGGAA")));
			barcodeIndexMap.put("UDI_A_G10", new LinkedList<String>(Arrays.asList("GTCTCCGTTC", "CACACGCTGT")));
			barcodeIndexMap.put("UDI_A_H10", new LinkedList<String>(Arrays.asList("GATGGTAGCG", "TGGTTGTACA")));
			barcodeIndexMap.put("UDI_A_A11", new LinkedList<String>(Arrays.asList("GTTACCGTAA", "ATCACTCACA")));
			barcodeIndexMap.put("UDI_A_B11", new LinkedList<String>(Arrays.asList("TCCATCTGAA", "CGGAGGTAGA")));
			barcodeIndexMap.put("UDI_A_C11", new LinkedList<String>(Arrays.asList("ACAGATGCTA", "GAGTTGACAA")));
			barcodeIndexMap.put("UDI_A_D11", new LinkedList<String>(Arrays.asList("GATCTCGTCC", "GCCGAACTTG")));
			barcodeIndexMap.put("UDI_A_E11", new LinkedList<String>(Arrays.asList("AACAGAACCT", "AGGCCTCACA")));
			barcodeIndexMap.put("UDI_A_F11", new LinkedList<String>(Arrays.asList("CACGAGTATG", "TCTCTGTTAG")));
			barcodeIndexMap.put("UDI_A_G11", new LinkedList<String>(Arrays.asList("TGGTATCCGG", "TCCGACGATT")));
			barcodeIndexMap.put("UDI_A_H11", new LinkedList<String>(Arrays.asList("CGGTGGACAT", "AGGCTATGTT")));
			barcodeIndexMap.put("UDI_A_A12", new LinkedList<String>(Arrays.asList("CCACTTGGTG", "CGTTCTCTTG")));
			barcodeIndexMap.put("UDI_A_B12", new LinkedList<String>(Arrays.asList("GTGTACTCAA", "TTGTCTATGG")));
			barcodeIndexMap.put("UDI_A_C12", new LinkedList<String>(Arrays.asList("TACGGAACCG", "GATGGATACA")));
			barcodeIndexMap.put("UDI_A_D12", new LinkedList<String>(Arrays.asList("TAGGACCTCC", "CACTTAGGCG")));
			barcodeIndexMap.put("UDI_A_E12", new LinkedList<String>(Arrays.asList("TCCAAGCAGG", "ACACTGGCTA")));
			barcodeIndexMap.put("UDI_A_F12", new LinkedList<String>(Arrays.asList("CTGACGTGAA", "ATCGCCACTG")));
			barcodeIndexMap.put("UDI_A_G12", new LinkedList<String>(Arrays.asList("AGGCTATGTT", "CTGACGTGAA")));
			barcodeIndexMap.put("UDI_A_H12", new LinkedList<String>(Arrays.asList("GACTATGTCA", "TCAATCGTCT")));
		}		
		
	}
	
	
	
	
	
}
