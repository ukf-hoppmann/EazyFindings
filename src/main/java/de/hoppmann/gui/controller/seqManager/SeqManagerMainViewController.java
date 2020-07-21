package de.hoppmann.gui.controller.seqManager;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;

public class SeqManagerMainViewController implements Initializable {

	
	@FXML private PatInfoViewController patInfoViewController;
	@FXML private RunInfoViewController runInfoViewController;
	@FXML private FilterInfoViewController filterInfoViewController;
	@FXML private GeneInfoViewController geneInfoViewController;
	
	@FXML protected CheckBox seqBox = new CheckBox();
    @FXML protected CheckBox filterBox = new CheckBox();
    @FXML protected CheckBox checksBox = new CheckBox();
    @FXML protected CheckBox reportsBox = new CheckBox();
    @FXML protected CheckBox validationBox = new CheckBox();
    @FXML protected CheckBox solvedBox = new CheckBox();
    @FXML protected CheckBox urgentBox = new CheckBox();
    
    @FXML private TextField searchField;
	
    protected String selectedTable;
//    protected IChosenView chosenView ;
	
	@FXML
	private void refreshButtonAction (ActionEvent event) {
		
		patInfoViewController.refreshTable();
		
	}
	
//	@FXML
//	private void newButtonAction (ActionEvent event) {
//		if (chosenView != null) {
//			chosenView.newEntry();
//			refreshButtonAction(new ActionEvent());
//		}
//	}
//	
//	@FXML
//	private void editButtonAction (ActionEvent event) {
//
//		if (chosenView != null) {
//			chosenView.editEntry();
//			refreshButtonAction(new ActionEvent());
//		}
//	}
//	
//	@FXML
//	protected void removeButtonAction (ActionEvent event) {
//		
//		if (chosenView != null) {
//			chosenView.removeEntry();
//            refreshButtonAction(new ActionEvent());
//        }
//
//	}
	
	
	
	
	
	private void prepareCheckBox (CheckBox box) {
		box.selectedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
					patInfoViewController.refreshTable();
			}
		});
	}
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
	
		prepareCheckBox(seqBox);
		prepareCheckBox(filterBox);
		prepareCheckBox(checksBox);
		prepareCheckBox(reportsBox);
		prepareCheckBox(validationBox);
		prepareCheckBox(solvedBox);
		prepareCheckBox(urgentBox);
		
		searchField.textProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				if (newValue != null) {
					patInfoViewController.fillTablesBySearchText(newValue);
				}
			}
		});
		
		
	}
	
	public void init() {
		patInfoViewController.inject(this);
		runInfoViewController.inject(this);
		patInfoViewController.refreshTable();
	}

	public PatInfoViewController getPatInfoViewController() {
		return patInfoViewController;
	}

	public RunInfoViewController getRunInfoViewController() {
		return runInfoViewController;
	}

	public FilterInfoViewController getFilterInfoViewController() {
		return filterInfoViewController;
	}

	public GeneInfoViewController getGeneInfoViewController() {
		return geneInfoViewController;
	}
	
	
	
	
}
