package de.hoppmann.gui.controller.browseView;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.gui.modelsAndData.browseViewData.ClinvarData;
import de.hoppmann.gui.modelsAndData.browseViewData.ExtractClinvarDataFromApi;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextInputDialog;

public class ClinvarViewController implements Initializable {

	
	
	
	@FXML private TableView<ClinvarData> clinvarTable;
	@FXML private TableColumn<ClinvarData, String> variantCol;
	@FXML private TableColumn<ClinvarData, String> clinvarSignificanceCol;
	@FXML private TableColumn<ClinvarData, String> lastEvalCol;
	@FXML private TableColumn<ClinvarData, String> assTraitsCol;
	@FXML private TableColumn<ClinvarData, String> molConsequenceCol;
	
	
	
	
	
	
	
	
	
	private String addNewLine(String string) {
		if (string != null)
			return string.replaceAll(";", "\n");
		else
			return "";
	}
	
	
	
	
	public Boolean apiKeyWarningBox() {
		
		TextInputDialog dialog = new TextInputDialog(DbConnectionHolder.getInstance().getConfigDB().getUser().getClinvarApiKey());
		dialog.setTitle("Error using the ClinvarApi-Key");
		dialog.setHeaderText("Your clinvar api key seems to be incorrect. Please update a valid api key.");
		dialog.setContentText("Insert new valid api-Key:");
		Optional<String> apiKey = dialog.showAndWait();
		
		if (apiKey.isPresent()) {
			System.out.println("HIHI");
			DbConnectionHolder.getInstance().getConfigDB().getUser().setClinvarApiKey(apiKey.get());
			DbConnectionHolder.getInstance().getConfigDB().persist();
			return true;
		}
		return false;
	}
	

	
	
	public void init(String chr, String start, String end) {
			
		ExtractClinvarDataFromApi clinvarApi = new ExtractClinvarDataFromApi(chr, start, end);
		try {
			var success = clinvarApi.fetch();
			if (success) {
				clinvarTable.setItems(FXCollections.observableList(clinvarApi.getClinvarDataList()));
			} else {
				Boolean hasNewApiKey = apiKeyWarningBox();
				if (hasNewApiKey) {
					success = clinvarApi.fetch();
					if (success) {
						clinvarTable.setItems(FXCollections.observableList(clinvarApi.getClinvarDataList()));
					}
				}
				
			}
			
			
		} catch (IOException | InterruptedException | URISyntaxException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		
		
		variantCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(addNewLine(param.getValue().getVariant())));
		clinvarSignificanceCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(addNewLine(param.getValue().getClinvarSignificance()))) ;
		lastEvalCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(addNewLine(param.getValue().getLastEvaluated())));
		assTraitsCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(addNewLine(param.getValue().getTraitNames())));
		molConsequenceCol.setCellValueFactory(param -> new ReadOnlyStringWrapper(addNewLine(param.getValue().getMolecularConsequence())));
		
		
	}
	
}
