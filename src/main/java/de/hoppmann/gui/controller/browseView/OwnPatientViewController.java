package de.hoppmann.gui.controller.browseView;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.databases.dataDB.variants.Variant;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class OwnPatientViewController implements Initializable {
	
	
	 @FXML private TableView<Variant> tableView;
	 @FXML private TableColumn<Variant, String> patIdCol;
	 @FXML private TableColumn<Variant, String> phenotypeCol;
	 
	 
	 
	 
	 public void init (InputRepositoryData curRow) {
		 
		 
	 }
	 
	 
	 @Override
	public void initialize(URL location, ResourceBundle resources) {
		
	}
	 
	 
}
