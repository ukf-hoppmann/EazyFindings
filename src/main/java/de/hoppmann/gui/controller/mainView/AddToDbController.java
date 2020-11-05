package de.hoppmann.gui.controller.mainView;

import java.util.LinkedList;
import java.util.List;

import de.hoppmann.gui.modelsAndData.InputRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddToDbController {
	
	@FXML Button cancelButton;
	@FXML TableView<Object> tableView;
	@FXML TableColumn<List<TextField>, String> patIdInputCol;
	@FXML TableColumn<List<ComboBox<String>>, String> patIdDbCol;
	@FXML TableColumn<List<ComboBox<String>>, String> runNumberCol;
	
	private List<AddToDbTableData> tableDataList = new LinkedList<AddToDbController.AddToDbTableData>();
	
	private List<TextField> patIdInputList = new LinkedList<TextField>();
	private List<ComboBox<String>> patIdDbList = new LinkedList<ComboBox<String>>();
	private List<ComboBox<String>> runNumberList = new LinkedList<ComboBox<String>>();
	
	
	
	
	
	@FXML
	private void cancelButtonAction (ActionEvent event) {
		Stage stage = (Stage) cancelButton.getScene().getWindow();
    	stage.close();
	}
	
	
	
	private void prepareTable () {
		
		for (String patId : InputRepository.getInstance().getPatIds()) {

			AddToDbTableData tableData = new AddToDbTableData();
			
			
			
			
		}
		
		
		
		
	}
	
	
	
	
	
	public void init () {
		prepareTable();
	}
	
	
	
	
	
	
	
	private class AddToDbTableData {
		
		private TextField patIdInInputField;
		private ComboBox<String> patIdinDbCBox;
		private ComboBox<String> runNumberCBox;
		
		protected void newPatIdInInput (String patId) {
			patIdInInputField = new TextField(patId);
		}

		protected void newPatIdInDb (String patId, List<String> allPatIds) {
			patIdinDbCBox = new ComboBox<String>();
			patIdinDbCBox.getItems().addAll(allPatIds);
			if (allPatIds.contains(patId)) {
				patIdinDbCBox.getSelectionModel().select(patId);
			}
			
		}
		
		
		protected void newRunNumberCBox (List<String> possibleRunNubers) {
			
		}
		
		
		public TextField getPatIdInInputField() {
			return patIdInInputField;
		}

		public void setPatIdInInputField(TextField patIdInInputField) {
			this.patIdInInputField = patIdInInputField;
		}

		public ComboBox<String> getPatIdinDbCBox() {
			return patIdinDbCBox;
		}

		public void setPatIdinDbCBox(ComboBox<String> patIdinDbCBox) {
			this.patIdinDbCBox = patIdinDbCBox;
		}

		public ComboBox<String> getRunNumberCBox() {
			return runNumberCBox;
		}

		public void setRunNumberCBox(ComboBox<String> runNumberCBox) {
			this.runNumberCBox = runNumberCBox;
		}
	}

		
	
	
	
	
}
