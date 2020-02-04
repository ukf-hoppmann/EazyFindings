/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.mainView;

import java.io.IOException;
import java.net.URL;
import java.util.HashSet;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.controlsfx.control.table.TableFilter;

import de.hoppmann.dataReadIn.CreateTable;
import de.hoppmann.databases.configDB.config.ConfigDB;
import de.hoppmann.databases.configDB.config.User;
import de.hoppmann.gui.controller.browseView.BrowseMainViewController;
import de.hoppmann.gui.controller.filterView.FilterMainViewController;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableData;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TablePosition;
import javafx.scene.control.TableView;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class DataTableTabViewController implements Initializable {
    
	@FXML private TableView<TableData> inputTableView = new TableView<TableData>();
	@FXML private Label varNumberLabel;
	private FilterMainViewController filterMainViewController;
	
	private int curRow = -1; 
	private int curCol = -1;
	
    
    
    
    
    
    
    
    
    
    
    @FXML
    private void remarksButton (ActionEvent event) {
        
    	
    	
    	
    	
        String text = "Automatic classification by:\n"
                + "-> percentDamagin by min 3 totalPredictions\n"
                + "-> ClinVar \"Patho\""
                + "-> Pred45Dec by min 2 total Predictions\n"
                + "-> Pred15Dec by min 2 total Predictions\n"
                + "-> ACMG (When annotated externally)\n"
                + "0 = HOM_REF\n"
                + "2 = missing (mostly HOM_REF)\n"
                + "1 = HET\n"
                + "3 = HOM_ALT\n";
        
        
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information about classification");
        alert.setContentText(text);
        alert.showAndWait();
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    private void filterButtonAction (ActionEvent event) {
        
        try {
            FXMLLoader fXMLLoader = new FXMLLoader(getClass().getResource("/fxml/filterView/FilterMainView.fxml"));
            
            Parent root = fXMLLoader.load();
            Stage stage = new Stage();
            stage.setTitle("Choose filter settings");
            stage.setScene(new Scene(root));
            
            filterMainViewController = fXMLLoader.getController();
            filterMainViewController.init(this);
            
            stage.show();
        } catch (IOException ex) {
            Logger.getLogger(DataTableTabViewController.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    
    
    protected void reInitFilterMainView() {
    	if (filterMainViewController != null) {
    		filterMainViewController.init(this);
    	}
    }
    
    
    
    
    
    
    
    
    
    @FXML
    private void browseButtonAction (ActionEvent event) {
        try {
        	
        	// get current selected line and the gene Names
        	TableData selectedRow = inputTableView.getSelectionModel().getSelectedItem();
        	User user = ConfigDB.getInstance().getUser();
        	InputRepository input = InputRepository.getInstance();
        	if (user.getGeneCol() == null || input.getHeader() == null || input.getHeaderMap().get(user.getGeneCol()) == null || selectedRow == null) {
        		return;
        	}
        	
        	int geneColIndex = input.getHeaderMap().get(user.getGeneCol());
        	Set<String> geneNameSet = new HashSet<String>(selectedRow.getSplitEntry(geneColIndex, ","));


        	
        	
        	// load browser view
        	FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/browseView/BrowseMainView.fxml"));
        	
        	Parent root = fxmlLoader.load();
        	Stage stage = new Stage();
        	stage.setTitle("Browse gene information");
        	stage.setScene(new Scene(root));
        	
        	BrowseMainViewController browseMainViewController = fxmlLoader.getController();
        	browseMainViewController.init(geneNameSet, input, selectedRow);
        	
            stage.show();
            
            
        } catch (IOException ex) {
            Logger.getLogger(DataTableTabViewController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    
    
    
    
    
    
    
    
    public void refreshTable () {
    	InputRepository inputRepo = InputRepository.getInstance();
    	if (inputRepo.getHeader() != null) {
    		CreateTable createTable = new CreateTable(inputTableView);
    		int numberOfVariants = createTable.fillInputTable();
    		varNumberLabel.setText(numberOfVariants + " Variants");
    	}
    }
    
    
    
    
    
//    final KeyCodeCombination keyCodeCopy = new KeyCodeCombination(KeyCode.C, KeyCodeCombination.CONTROL_ANY);
//    tableView.setOnKeyPressed(event -> {
//    	if (keyCodeCopy.match(event)) {
//    		copySelectionToClipboard(tableView);
//    	}
//    });
    
    
    
    
    
    
    
    public void copySelectionToClipboard (TableView<TableData> table) {

    	
    	
    	
    	System.out.println(curRow);
    	System.out.println(curCol);
    	

//    	ObservableList<TablePosition> posList = table.getSelectionModel().getSelectedCells();
//    	System.out.println(posList);
//    	StringBuilder clipboardString = new StringBuilder();
//    	int oldRow = -1;
//
//    	//		Object celle = table.getSelectionModel().selectedItemProperty().get();
//    	//		System.out.println(celle);
//
//
//
//    	for (TablePosition p : posList) {
//    		int row = p.getRow();
//    		int col = p.getRow();
//
//    		Object cell  = table.getColumns().get(col).getCellData(row);
//
//
//    		if (cell == null)
//    			cell = "";
//
//
//    		if (oldRow == row)
//    			clipboardString.append('\t');
//    		else if (oldRow != -1)
//    			clipboardString.append('\n');
//
//    		clipboardString.append(cell);
//
//    		oldRow = row;
//    	}
//
//
//    	final ClipboardContent clipboardContent = new ClipboardContent();
//    	clipboardContent.putString(clipboardString.toString());
//    	Clipboard.getSystemClipboard().setContent(clipboardContent);

    }

    
    
    
    
    
    
    
    
    
    
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    	
    	inputTableView.setOnMouseClicked(new EventHandler<MouseEvent>() {
    		@Override
    		public void handle(MouseEvent event) {
    			if (event.getButton().equals(MouseButton.PRIMARY)) {
    				if (event.getClickCount() == 2) {
    					browseButtonAction(new ActionEvent());
    				}
    			}
    		}
		});
    	
    	
    	inputTableView.getFocusModel().focusedCellProperty().addListener(new ChangeListener<TablePosition>() {
    		@Override
    		public void changed(ObservableValue<? extends TablePosition> observable, TablePosition oldValue,
    				TablePosition newValue) {
    				
//    			System.out.println(newValue.getColumn());
//    			System.out.println(newValue.getRow());
    			
    		}
		});
    	
    	
    	
    	
    }    
    
    
    
    
    
    
    
    

	public TableView<TableData> getInputTableView() {
		return inputTableView;
	}

	public void setInputTableView(TableView<TableData> inputTableView) {
		this.inputTableView = inputTableView;
	}




	/**
	 * @return the varNumberLabel
	 */
	public Label getVarNumberLabel() {
		return varNumberLabel;
	}





	/**
	 * @param varNumberLabel the varNumberLabel to set
	 */
	public void setVarNumberLabel(Label varNumberLabel) {
		this.varNumberLabel = varNumberLabel;
	}


    
	
	
    
    
    
    
    
    
    
    
    
}
