/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package de.hoppmann.dataReadIn;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedList;

import de.hoppmann.databases.configDB.config.ConfigDB;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableData;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

/**
 *
 * @author hoppmann
 * 
 *         Reading the input file and storing it in the corresponding bean
 */

public class OpenFile {

	
	
	
	
	
	
	public OpenFile(File fileIn) {
	
		readInFile(fileIn);
		
	}

	
	
	
	
	
	
	
	
	
	
	private void readInFile (File fileIn) {
		String line;

		try {

			InputRepository inputRepo = InputRepository.getInstance();
			inputRepo.getHeader().clear();
			inputRepo.getRowData().clear();
			
			BufferedReader br = new BufferedReader(new FileReader(fileIn));
			boolean isHeader = true;
			
			
			while ((line = br.readLine()) != null) {
				
				String delim = "\t";
				if (ConfigDB.getInstance().getUser().getInputFileDelimiter() != null) {
					delim = ConfigDB.getInstance().getUser().getInputFileDelimiter();
				}
				
				
				if (isHeader) {
					inputRepo.getHeader().addAll(new LinkedList<String>(Arrays.asList(line.split(delim))));
					isHeader = false;
				} else {
					inputRepo.getRowData().add(new TableData(new LinkedList<String>(Arrays.asList(line.split((delim))))));
				}
				
				
			}

			br.close();
			
		} catch (FileNotFoundException e) {
			Alert alert = new Alert(AlertType.WARNING);
			alert.setTitle("File not found");
			alert.setHeaderText(null);
			alert.setContentText("File " + fileIn.toString() + " not found!");
			alert.showAndWait();

		} catch (IOException e) {

			Alert alert = new Alert(AlertType.WARNING);
			alert.setTitle("ERROR");
			alert.setHeaderText(null);
			alert.setContentText("An error occured when opening the file " + fileIn.toString());
			alert.showAndWait();

		}


	}
		

}
