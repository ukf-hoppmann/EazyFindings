package de.hoppmann.gui.controller.browseView;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.gui.modelsAndData.browseViewData.ClinvarData;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class ClinvarViewController implements Initializable {

	
	
	
	@FXML private TableView<ClinvarData> clinvarTable;
	@FXML private TableColumn<ClinvarData, String> variantCol;
	
	
	
	
	
	
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		
		
		variantCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(param.getValue().getVariant()));
		
		
		
	}
	
}
