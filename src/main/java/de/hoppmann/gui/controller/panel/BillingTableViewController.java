/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.panel;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Set;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.gui.controller.mainView.InputTableViewController;
import de.hoppmann.handleOutput.CreateBillingTables;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */

public class BillingTableViewController implements Initializable {
	@FXML private AnchorPane inputTableView;
	@FXML private InputTableViewController inputTableViewController;;
	@FXML private Button closeButton;
	@FXML private TextField panelSizeTextField;
	@FXML private TextField sumMultiplyerTextField;
	@FXML private Label panelSizeLable;
	@FXML private Label sumMultiplyerLabel;




	@FXML
	private void closeButtonAction (ActionEvent event) {
		Stage stage = (Stage) closeButton.getScene().getWindow();
		stage.close();
	}


	@FXML
	private void exportButtonAction () {
		CreateBillingTables.exportBillingTable(inputTableViewController, null, panelSizeTextField, sumMultiplyerTextField);
	}
	

	public void prepareBillingTable (Set<String> geneSet) {

		panelSizeTextField.setEditable(false);
		sumMultiplyerTextField.setEditable(false);
		CreateBillingTables.createBillingTable(inputTableViewController, geneSet, panelSizeTextField, sumMultiplyerTextField);

	}



	public void prepareFilemakerTable (List<String> headerList) {
		panelSizeTextField.setVisible(false);
		panelSizeLable.setVisible(false);
		sumMultiplyerLabel.setVisible(false);
		sumMultiplyerTextField.setVisible(false);

		List<String> columnSortOrder = DbConnectionHolder.getInstance().getConfigDB().getUser().getFileMakerExportListColAsList();

		inputTableViewController.fillFileMakerTable(columnSortOrder);

	}





	/**
	 * Initializes the controller class.
	 */
	@Override
	public void initialize(URL url, ResourceBundle rb) {



	}    

}
