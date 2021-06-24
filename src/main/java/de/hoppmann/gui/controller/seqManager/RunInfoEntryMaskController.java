package de.hoppmann.gui.controller.seqManager;

import java.net.URL;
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
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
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
    @FXML private Button saveButton;
    @FXML private Button cancelButton;

    private RunInfo runInfo;
    private PatientInfo patInfo;
    private final ObservableList<String> seqBoxOptions = FXCollections.observableArrayList("NextSeq", "Proton", "SOLiD");
    private Boolean newPatient;

	
    
    
    
    
    
    
    @FXML
    protected void saveButtonAction (ActionEvent event) {
    	
    	retrieveEntries();
    	DbConnectionHolder.getInstance().getSeqManagerDB().persist(patInfo, runInfo);
    	if (!newPatient) {
	    	Stage stage = (Stage) runNotesArea.getScene().getWindow();
	    	stage.close();
    	}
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
    	runNotesArea.setText(CheckVlaues.replaceNewLine(runInfo.getRunNotes()));
    	runDatePicker.setValue(runInfo.getRunDate());
    }
    
    
    private void retrieveEntries () {
    	
    	runInfo.setSequencer(sequencerBox.getValue());
    	runInfo.setRunNumber(runNumberField.getText());
    	runInfo.setBarcode1Index(CheckVlaues.removeWhiteSpace(barcode1IndexCBox.getValue()));
    	runInfo.setBarcode1(CheckVlaues.removeWhiteSpace(barcode1Field.getText()));
    	runInfo.setBarcode2Index(CheckVlaues.removeWhiteSpace(barcode2IndexCBox.getValue()));
    	runInfo.setBarcode2(CheckVlaues.removeWhiteSpace(barcode2Field.getText()));
    	runInfo.setRunChemistry(chemistryField.getText());
    	runInfo.setRunNotes(CheckVlaues.replaceNewLine(runNotesArea.getText()));
    	runInfo.setRunDate(runDatePicker.getValue());
    }
    
    
    
    public void init(PatientInfo patInfo, RunInfo runInfo, Boolean newPatient) {
    	this.runInfo = runInfo;
    	this.patInfo = patInfo;
    	this.newPatient = newPatient;
    	if (newPatient) {
    		saveButton.setVisible(false);
    		cancelButton.setVisible(false);
    	}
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
		
		
		
		sequencerBox.setOnKeyPressed(event -> {
			if (event.getCode() == KeyCode.ENTER) {
				saveButtonAction(new ActionEvent());
			}
		});
		runNumberField.setOnKeyPressed(event -> {
			if (event.getCode() == KeyCode.ENTER) {
				saveButtonAction(new ActionEvent());
			}
		});
		barcode1Field.setOnKeyPressed(event -> {
			if (event.getCode() == KeyCode.ENTER) {
				saveButtonAction(new ActionEvent());
			}
		});
		barcode1IndexCBox.setOnKeyPressed(event -> {
			if (event.getCode() == KeyCode.ENTER) {
				saveButtonAction(new ActionEvent());
			}
		});
		barcode2Field.setOnKeyPressed(event -> {
			if (event.getCode() == KeyCode.ENTER) {
				saveButtonAction(new ActionEvent());
			}
		});
		barcode2IndexCBox.setOnKeyPressed(event -> {
			if (event.getCode() == KeyCode.ENTER) {
				saveButtonAction(new ActionEvent());
			}
		});
		chemistryField.setOnKeyPressed(event -> {
			if (event.getCode() == KeyCode.ENTER) {
				saveButtonAction(new ActionEvent());
			}
		});
		runDatePicker.setOnKeyPressed(event -> {
			if (event.getCode() == KeyCode.ENTER) {
				saveButtonAction(new ActionEvent());
			}
		});

		
		
		
		
		
		
	}


	public RunInfo getRunInfo() {
		return runInfo;
	}
	
	
	
	
	private static class IndexMaps {
		
		protected static Map<String, List<String>> barcodeIndexMap = new HashMap<String, List<String>>();
		
		
		static {
			// Barcodes in A-Plate
			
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
			
			
			//// Barcodes in B-plate
			barcodeIndexMap.put("UDI_B_A01", new LinkedList<String>(Arrays.asList("ATCGCCTATA", "TATGAGCCAA")));
			barcodeIndexMap.put("UDI_B_B01", new LinkedList<String>(Arrays.asList("CGGATTCCTG", "CCGTATTCTG")));
			barcodeIndexMap.put("UDI_B_C01", new LinkedList<String>(Arrays.asList("TCACACGTGG", "GACCTATACA")));
			barcodeIndexMap.put("UDI_B_D01", new LinkedList<String>(Arrays.asList("GCAGCATTCC", "TGTGGTATAC")));
			barcodeIndexMap.put("UDI_B_E01", new LinkedList<String>(Arrays.asList("CCGTGGTGAA", "CCGTCCAGTT")));
			barcodeIndexMap.put("UDI_B_F01", new LinkedList<String>(Arrays.asList("CACAGAACGG", "ATCACTCACA")));
			barcodeIndexMap.put("UDI_B_G01", new LinkedList<String>(Arrays.asList("ATGGATCGAA", "TTGCTGAGTT")));
			barcodeIndexMap.put("UDI_B_H01", new LinkedList<String>(Arrays.asList("GGTCTCACCT", "TCAATCGTCT")));
			barcodeIndexMap.put("UDI_B_A02", new LinkedList<String>(Arrays.asList("CAACACCGTA", "GAACAAGCCG")));
			barcodeIndexMap.put("UDI_B_B02", new LinkedList<String>(Arrays.asList("CGAATATTGG", "CAGCACGGAA")));
			barcodeIndexMap.put("UDI_B_C02", new LinkedList<String>(Arrays.asList("TAATTCCAGC", "ATCGTATTCG")));
			barcodeIndexMap.put("UDI_B_D02", new LinkedList<String>(Arrays.asList("GTCGCGGTTA", "CTGGTGAGGT")));
			barcodeIndexMap.put("UDI_B_E02", new LinkedList<String>(Arrays.asList("TTCTGCGTCG", "GGTGTACGAA")));
			barcodeIndexMap.put("UDI_B_F02", new LinkedList<String>(Arrays.asList("ACGCATACTT", "TCTCGTACTT")));
			barcodeIndexMap.put("UDI_B_G02", new LinkedList<String>(Arrays.asList("GGCTGCACAA", "AGAGGTCCGA")));
			barcodeIndexMap.put("UDI_B_H02", new LinkedList<String>(Arrays.asList("ACCAAGCCAA", "TACAAGGCGG")));
			barcodeIndexMap.put("UDI_B_A03", new LinkedList<String>(Arrays.asList("CCAATTGTCC", "GCTCATACGC")));
			barcodeIndexMap.put("UDI_B_B03", new LinkedList<String>(Arrays.asList("CAGACGCCTT", "CAGAGCTCAA")));
			barcodeIndexMap.put("UDI_B_C03", new LinkedList<String>(Arrays.asList("AATTGCCAGA", "ACGGTACGTT")));
			barcodeIndexMap.put("UDI_B_D03", new LinkedList<String>(Arrays.asList("TGATACCAGA", "TGTGAAGGCC")));
			barcodeIndexMap.put("UDI_B_E03", new LinkedList<String>(Arrays.asList("GAGGTTGTTA", "CCAGTGCACA")));
			barcodeIndexMap.put("UDI_B_F03", new LinkedList<String>(Arrays.asList("AGAGTATCAG", "ACCTGTATCC")));
			barcodeIndexMap.put("UDI_B_G03", new LinkedList<String>(Arrays.asList("CTGGCGTATG", "GTAACATTGG")));
			barcodeIndexMap.put("UDI_B_H03", new LinkedList<String>(Arrays.asList("GGTCATCTCG", "TCCGCATAGC")));
			barcodeIndexMap.put("UDI_B_A04", new LinkedList<String>(Arrays.asList("TGTCGAACAA", "TAGATTCTGG")));
			barcodeIndexMap.put("UDI_B_B04", new LinkedList<String>(Arrays.asList("GTGGCACGAA", "TGCTAATTGG")));
			barcodeIndexMap.put("UDI_B_C04", new LinkedList<String>(Arrays.asList("AAGCCTTAGA", "TCATAACACG")));
			barcodeIndexMap.put("UDI_B_D04", new LinkedList<String>(Arrays.asList("CGCTAAGGCT", "AACCGGCACA")));
			barcodeIndexMap.put("UDI_B_E04", new LinkedList<String>(Arrays.asList("AATCACGACC", "ACTTCTGGTG")));
			barcodeIndexMap.put("UDI_B_F04", new LinkedList<String>(Arrays.asList("GTAGCTGTCG", "TTAACGCAGA")));
			barcodeIndexMap.put("UDI_B_G04", new LinkedList<String>(Arrays.asList("CACGTAAGGT", "CCTCTAAGCT")));
			barcodeIndexMap.put("UDI_B_H04", new LinkedList<String>(Arrays.asList("TCACTTCATG", "GTGGTCGCAA")));
			barcodeIndexMap.put("UDI_B_A05", new LinkedList<String>(Arrays.asList("GTTGGCGTCT", "CTAGACTTCG")));
			barcodeIndexMap.put("UDI_B_B05", new LinkedList<String>(Arrays.asList("CACACGCCAA", "TATCTTCAGC")));
			barcodeIndexMap.put("UDI_B_C05", new LinkedList<String>(Arrays.asList("ACACTGTGAA", "GTCTAACAGA")));
			barcodeIndexMap.put("UDI_B_D05", new LinkedList<String>(Arrays.asList("CGATTGTTCT", "TGGTTGTACA")));
			barcodeIndexMap.put("UDI_B_E05", new LinkedList<String>(Arrays.asList("TCGGCTACTG", "CACACAATAG")));
			barcodeIndexMap.put("UDI_B_F05", new LinkedList<String>(Arrays.asList("TTGTAAGAGG", "CAGCTGCTTC")));
			barcodeIndexMap.put("UDI_B_G05", new LinkedList<String>(Arrays.asList("CGAGTCCGTT", "ACTACTGCGG")));
			barcodeIndexMap.put("UDI_B_H05", new LinkedList<String>(Arrays.asList("GTGTACTCAA", "AAGCAACCTT")));
			barcodeIndexMap.put("UDI_B_A06", new LinkedList<String>(Arrays.asList("GCGTGACGTT", "TAGAAGAGAG")));
			barcodeIndexMap.put("UDI_B_B06", new LinkedList<String>(Arrays.asList("AGGCGTCTGA", "CACAAGATCC")));
			barcodeIndexMap.put("UDI_B_C06", new LinkedList<String>(Arrays.asList("ACTTACGAGG", "GTTAATCGCT")));
			barcodeIndexMap.put("UDI_B_D06", new LinkedList<String>(Arrays.asList("CAGGTCGTAA", "TTATGCCTTC")));
			barcodeIndexMap.put("UDI_B_E06", new LinkedList<String>(Arrays.asList("TACGCTAGTT", "TTAGTCTGCT")));
			barcodeIndexMap.put("UDI_B_F06", new LinkedList<String>(Arrays.asList("TCTGTCGTGC", "ACTAGTGCTT")));
			barcodeIndexMap.put("UDI_B_G06", new LinkedList<String>(Arrays.asList("GATCTTGGCA", "CGCTGTCTAA")));
			barcodeIndexMap.put("UDI_B_H06", new LinkedList<String>(Arrays.asList("TGGAGAGCCA", "TTGTGCCTAA")));
			barcodeIndexMap.put("UDI_B_A07", new LinkedList<String>(Arrays.asList("ACCAATCTCG", "AGTGCCGGAA")));
			barcodeIndexMap.put("UDI_B_B07", new LinkedList<String>(Arrays.asList("GTCGTGACAC", "AGCCATACAA")));
			barcodeIndexMap.put("UDI_B_C07", new LinkedList<String>(Arrays.asList("TCTCTAGTCG", "AATCGATCCA")));
			barcodeIndexMap.put("UDI_B_D07", new LinkedList<String>(Arrays.asList("ATTACGGTTG", "GGTGATTCCG")));
			barcodeIndexMap.put("UDI_B_E07", new LinkedList<String>(Arrays.asList("CGGTAAGTAA", "TAGATAGCTC")));
			barcodeIndexMap.put("UDI_B_F07", new LinkedList<String>(Arrays.asList("TAACGTCCGG", "CTCTCGAGGT")));
			barcodeIndexMap.put("UDI_B_G07", new LinkedList<String>(Arrays.asList("GAACACAGTT", "GTGAATTCGG")));
			barcodeIndexMap.put("UDI_B_H07", new LinkedList<String>(Arrays.asList("AGGTCCTATA", "GCGTGACGTT")));
			barcodeIndexMap.put("UDI_B_A08", new LinkedList<String>(Arrays.asList("TTGACCTAGC", "GGAACACCAA")));
			barcodeIndexMap.put("UDI_B_B08", new LinkedList<String>(Arrays.asList("GCTTCAATCA", "TTCCACCTGG")));
			barcodeIndexMap.put("UDI_B_C08", new LinkedList<String>(Arrays.asList("TGCGTGCGAA", "ATCGGTATGA")));
			barcodeIndexMap.put("UDI_B_D08", new LinkedList<String>(Arrays.asList("AATGGTACCT", "ACAACCGTCG")));
			barcodeIndexMap.put("UDI_B_E08", new LinkedList<String>(Arrays.asList("TGTATCGCGA", "CGTGTGAGTG")));
			barcodeIndexMap.put("UDI_B_F08", new LinkedList<String>(Arrays.asList("GTAACATTGG", "TCGTGGCCAA")));
			barcodeIndexMap.put("UDI_B_G08", new LinkedList<String>(Arrays.asList("CAACAATTCG", "GCGACCGATT")));
			barcodeIndexMap.put("UDI_B_H08", new LinkedList<String>(Arrays.asList("GCGTGTCATG", "CGATTGTTCT")));
			barcodeIndexMap.put("UDI_B_A09", new LinkedList<String>(Arrays.asList("TAGATCCGAA", "ACTTCGATAG")));
			barcodeIndexMap.put("UDI_B_B09", new LinkedList<String>(Arrays.asList("TCTTAACTGG", "TTCAGGCCGA")));
			barcodeIndexMap.put("UDI_B_C09", new LinkedList<String>(Arrays.asList("GTCACATCCG", "AGAACAGTGA")));
			barcodeIndexMap.put("UDI_B_D09", new LinkedList<String>(Arrays.asList("TGAAGCATCT", "GTTAGATACC")));
			barcodeIndexMap.put("UDI_B_E09", new LinkedList<String>(Arrays.asList("CGGACTACTT", "CCTTAATACG")));
			barcodeIndexMap.put("UDI_B_F09", new LinkedList<String>(Arrays.asList("AACGGAGTCC", "GACACTCCTA")));
			barcodeIndexMap.put("UDI_B_G09", new LinkedList<String>(Arrays.asList("AGGTGTGACC", "GAGTTCGGAG")));
			barcodeIndexMap.put("UDI_B_H09", new LinkedList<String>(Arrays.asList("CCAGAGTTCC", "CGAGAGACAT")));
			barcodeIndexMap.put("UDI_B_A10", new LinkedList<String>(Arrays.asList("CCAGTGATTG", "AAGTGCACCT")));
			barcodeIndexMap.put("UDI_B_B10", new LinkedList<String>(Arrays.asList("GACTGACATA", "ATGCGGCCAA")));
			barcodeIndexMap.put("UDI_B_C10", new LinkedList<String>(Arrays.asList("GCGATCCTTG", "CTCAGACACC")));
			barcodeIndexMap.put("UDI_B_D10", new LinkedList<String>(Arrays.asList("TGTTCCACTT", "AATGGCACGG")));
			barcodeIndexMap.put("UDI_B_E10", new LinkedList<String>(Arrays.asList("ATCCAATAGG", "TCGTCATCTT")));
			barcodeIndexMap.put("UDI_B_F10", new LinkedList<String>(Arrays.asList("AGACCGTTAA", "TGGCAATACA")));
			barcodeIndexMap.put("UDI_B_G10", new LinkedList<String>(Arrays.asList("ACTATTGACC", "GCCGATGGTT")));
			barcodeIndexMap.put("UDI_B_H10", new LinkedList<String>(Arrays.asList("GCCTAATTCC", "AGGTTGCACG")));
			barcodeIndexMap.put("UDI_B_A11", new LinkedList<String>(Arrays.asList("GTAGGTACAA", "CACTCAAGAA")));
			barcodeIndexMap.put("UDI_B_B11", new LinkedList<String>(Arrays.asList("TGCGACTTCG", "TTGTTGCAGA")));
			barcodeIndexMap.put("UDI_B_C11", new LinkedList<String>(Arrays.asList("TTGTCACGTT", "TGTGTAGCGG")));
			barcodeIndexMap.put("UDI_B_D11", new LinkedList<String>(Arrays.asList("CAACGACTGA", "CCTGACAGAG")));
			barcodeIndexMap.put("UDI_B_E11", new LinkedList<String>(Arrays.asList("GATTCGGCTA", "AGACCGTTAA")));
			barcodeIndexMap.put("UDI_B_F11", new LinkedList<String>(Arrays.asList("TGGTGGCTAG", "AAGGTCATCG")));
			barcodeIndexMap.put("UDI_B_G11", new LinkedList<String>(Arrays.asList("AGGCCAGGAT", "ACTCCTGCCT")));
			barcodeIndexMap.put("UDI_B_H11", new LinkedList<String>(Arrays.asList("AACGCCTGTG", "CGAGTCCGTT")));
			barcodeIndexMap.put("UDI_B_A12", new LinkedList<String>(Arrays.asList("CGTGTGAGTG", "GCCGAACCAA")));
			barcodeIndexMap.put("UDI_B_B12", new LinkedList<String>(Arrays.asList("CGTATGTGAA", "AGGTAGTGCG")));
			barcodeIndexMap.put("UDI_B_C12", new LinkedList<String>(Arrays.asList("TACGTCACAA", "CGTGGTATGG")));
			barcodeIndexMap.put("UDI_B_D12", new LinkedList<String>(Arrays.asList("GGAAGATCCG", "TACCGAATTC")));
			barcodeIndexMap.put("UDI_B_E12", new LinkedList<String>(Arrays.asList("CATGTCAGCT", "GTGGAGGACT")));
			barcodeIndexMap.put("UDI_B_F12", new LinkedList<String>(Arrays.asList("ACAGCGTCAC", "CGAATGACTA")));
			barcodeIndexMap.put("UDI_B_G12", new LinkedList<String>(Arrays.asList("TGTTACAAGG", "GCGACCTCAA")));
			barcodeIndexMap.put("UDI_B_H12", new LinkedList<String>(Arrays.asList("CTTATAGAGG", "CATAACGTTG")));
			
			
			
			
		}		
		
	}
	
	
	
	
	
}
