/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.mainView;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.gui.controller.laboratory.LaboratoryTabViewController;
import de.hoppmann.gui.controller.panel.PanelTabViewController;
import de.hoppmann.gui.controller.seqManager.SeqManagerMainViewController;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.Alert.AlertType;

/**	
 * FXML Controller class
 *
 * @author hoppmann
 * 
 * 
 * 
 * 
 */
public class MainViewController implements Initializable {


//	@FXML private Button closeButton;
	@FXML private Label userLable;
	@FXML protected DataTableTabViewController dataTableTabViewController;
	@FXML private PanelTabViewController panelTabViewController;
	@FXML private ReportSnipletsMainViewController reportSnipletsMainViewController;
	@FXML private SeqManagerMainViewController seqManagerMainViewController;
	@FXML private LaboratoryTabViewController laboratoryTabViewController;
	@FXML private TabPane tabPane;
	@FXML private Tab findingsTab;
	@FXML private Tab dataTab;
	@FXML private Tab panelTab;
	@FXML private Tab snipletTab;
	@FXML private Tab seqManagerTab;
	@FXML private Tab laboratoryTab;
	@FXML protected Label openedFileLable;

	private MenuItemActions menuItemActions;



	
//	@FXML void chooseEazyData() {
//		if (DbConnectionHolder.getInstance().getCurrentDb() != "EazyData") {
//			DbConnectionHolder.getInstance().setCurrentDb("EazyData");
//		}
//	}
//	
//	@FXML void chooseEazyScience () {
//		if (DbConnectionHolder.getInstance().getCurrentDb() != "EazyScience") {
//			DbConnectionHolder.getInstance().setCurrentDb("EazyScience");
//		}
//	}
	
	@FXML
	private void exportItemAction () {
		menuItemActions.fileExportItem();
	}


	@FXML
	private void closeItemAction () {
		menuItemActions.fileCloseProgramItem();
	}

	@FXML
	private void clearInputItemAction () {
		menuItemActions.fileClearInputItem();
	}

	@FXML
	private void openFileItemAction () {
		menuItemActions.fileOpenFromFileItem();
	}


	@FXML
	private void loadFromDbItemAction () {
		menuItemActions.fileOpenFromDbItem();
	}

	@FXML
	private void addToDbItemAction () {
		menuItemActions.fileAddToDbItem();
	}

	@FXML
	private void remarksItemAction () {
		menuItemActions.settingsRemarksItem();
	}

	@FXML
	private void settingsItemAction () {
		menuItemActions.settingSettingsItem();
	}


	@FXML
	protected void saveItemAction () {
		menuItemActions.fileSaveItem();
		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Data saved!");
		alert.setHeaderText(null);
		alert.setContentText("The data has been saved.");
		alert.show();
	}
	
	@FXML
	private void sampleSheetItemAction() {
		menuItemActions.fileCreateSampleSheetItem();
	}

	@FXML
	private void sampleSheetDragonItemAction() {
		menuItemActions.fileCreateDragonSampleSheet();
	}
	
	@FXML
	private void checkExpiredPrimerAction() {
		menuItemActions.fileCheckExpiredPrimerItem();
	}
	
	
	public Label getUserLable() {
		return userLable;
	}

	public void setUserLable(Label userLable) {
		this.userLable = userLable;
	}

	public Label getOpenedFileLable() {
		return openedFileLable;
	}


	public void setOpenedFileLable(Label openedFileLable) {
		this.openedFileLable = openedFileLable;
	}


	public DataTableTabViewController getDataTableTabViewController() {
		return dataTableTabViewController;
	}


	/**
	 * Initializes the controller class.
	 */
	@Override
	public void initialize(URL url, ResourceBundle rb) {

		menuItemActions = new MenuItemActions(this);
		dataTableTabViewController.init(this);


		userLable.setText(DbConnectionHolder.getInstance().getConfigDB().getUser().getUserName());

		tabPane.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Tab>() {
			@Override
			public void changed(ObservableValue<? extends Tab> observable, Tab oldValue, Tab newValue) {
				if (newValue != null) {
					if (newValue == dataTab) {
						dataTableTabViewController.refreshTable();
					} else if (newValue == panelTab) {
						panelTabViewController.getPanelViewController().fillDiseaseBox();
					} else if (newValue == snipletTab) {
						reportSnipletsMainViewController.init();
					} else if (newValue == seqManagerTab) {
						seqManagerMainViewController.init();
					} else if (newValue == laboratoryTab) {
						laboratoryTabViewController.init();
					}
				}
			}
		});
		
		

	}











}
