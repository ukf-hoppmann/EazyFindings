/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.mainView;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.dataReadIn.CreateTable;
import de.hoppmann.databases.configDB.config.ConfigDB;
import de.hoppmann.databases.configDB.config.User;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableData;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class StoredFindingsTabViewController implements Initializable {

	@FXML private TableView<TableData> findingsTable = new TableView<TableData>();
	@FXML private Label varNumberLabel;
	
	
	

	
	
	@FXML
	private void fileMakerButtonAction(ActionEvent event) {

//		InputRepository findings = InputRepository.getInstance();
//		User user = ConfigDB.getInstance().getUser();
//
//		if (findings.getRowData() == null) {
//			return;
//		}
//		
//		
//		for (TableData curRow : findings.getRowData()) {
//			if (curRow.isSelected()) {
//				
//				
//				
//				
//			}
//		}
//		
		
		
		
		
		
		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("TO BE IMPLEMENTED");
		alert.setHeaderText(null);
		alert.setContentText("TO BE IMPLEMENTED");
		alert.showAndWait();
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	@FXML
	private void exportButtonAction(ActionEvent event) {
		
		InputRepository findings = InputRepository.getInstance();
		
		User user = ConfigDB.getInstance().getUser();
		
		FileChooser chooser = new FileChooser();
		if (user.getLastSavedFilePath() != null && new File(user.getLastSavedFilePath()).exists()) {
			chooser.setInitialDirectory(new File(user.getLastSavedFilePath()));
		}
		chooser.setTitle("Save filtered file");
		
		
		File fileOut = chooser.showSaveDialog(new Stage());
		
		if (fileOut != null && fileOut.exists()) {
			try {

				BufferedWriter writer = new BufferedWriter(new FileWriter(fileOut));


				writer.write(String.join(user.getInputFileDelimiter(), findings.getHeader()));
				writer.newLine();
				

				for (TableData curRow : findings.getRowData()) {
					if (curRow.isSelected()) {
						writer.write(String.join(user.getInputFileDelimiter(), curRow.getInputLine()));
						writer.newLine();
					}
				}

				writer.close();


				// remember folder
				ConfigDB.getInstance().getUser().setLastSavedFilePath(fileOut.getAbsoluteFile().getParent());
				ConfigDB.getInstance().persistFileOutPath();

			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	protected void init() {
		
		if (InputRepository.getInstance().getHeader() != null) {
			CreateTable createTable = new CreateTable(findingsTable);
			int numberOfVariants = createTable.fillFindingsTable();
			varNumberLabel.setText(numberOfVariants + " Variants");
		}
		
		
	}
	
	
	
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
	// TODO
    }    
    
}
