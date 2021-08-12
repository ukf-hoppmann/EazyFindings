package de.hoppmann.gui.controller.laboratory.primer;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TreeTableView;
import javafx.stage.Stage;

public class PrimerTabViewController implements Initializable {

	@FXML TreeTableView<String> tableView;
	@FXML ComboBox<String> geneCBox;
	
	
	
	
	@FXML
	private void newPrimerButton (ActionEvent event) {
		try {
		FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/laboratory/primer/PrimerEntryMask.fxml"));
		Parent root = fxmlLoader.load();
		
		Stage stage = new Stage();
		stage.setTitle("Enter new Primer");
		stage.setScene(new Scene(root));
		
		PrimerEntryMaskController primerEntryMaskController = fxmlLoader.getController();
		primerEntryMaskController.init();
		
		stage.showAndWait();
		
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	
	@FXML
	private void editPrimerButton(ActionEvent event) {
		
		try {
			FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/laboratory/primer/PrimerEntryMask.fxml"));
			Parent root = fxmlLoader.load();
			
			Stage stage = new Stage();
			stage.setTitle("Enter new Primer");
			stage.setScene(new Scene(root));
			
			PrimerEntryMaskController primerEntryMaskController = fxmlLoader.getController();
			primerEntryMaskController.init();
			
			stage.showAndWait();
			
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
	
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		
	}
}
