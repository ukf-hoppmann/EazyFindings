package de.hoppmann.gui.controller.seqManager;

import java.net.URL;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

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
    @FXML protected ComboBox<String> runNumberFilterBox;
    
    @FXML private TextField searchField;
	
    protected String selectedTable;
//    protected IChosenView chosenView ;
	
	@FXML
	private void refreshButtonAction (ActionEvent event) {
		
		patInfoViewController.refreshTable();
		runNumberFilterBox.setValue(null);
		searchField.setText(null);
		
	}
	
	
	
	
	
	
	private void prepareCheckBox (CheckBox box) {
		box.selectedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
					patInfoViewController.refreshTable();
			}
		});
	}
	
	
	
	private void prepareRunNumberFilterBox () {
		runNumberFilterBox.getItems().addAll(DbConnectionHolder.getInstance().getSeqManagerDB().getRunNumberList());
	}
	
	
	private void searchFieldAction() {
		if (searchField.getText() != null) {
			patInfoViewController.fillTablesBySearchText(searchField.getText());
			runNumberFilterBox.setValue(null);
		}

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
		prepareRunNumberFilterBox();
		
		
		searchField.focusedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean gainedFocus) {
				if (!gainedFocus) {
					searchFieldAction();
				}
			}
		});
		
		searchField.setOnKeyPressed(new EventHandler<KeyEvent>() {
			@Override
			public void handle(KeyEvent event) {
				if (event.getCode().equals(KeyCode.ENTER)) {
					searchFieldAction();
				}
			}
		});
		
		
		runNumberFilterBox.focusedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				if (oldValue && DbConnectionHolder.getInstance().getSeqManagerDB().getRunNumberList().contains(runNumberFilterBox.getValue())) {
					patInfoViewController.fillTableByRunNumber(runNumberFilterBox.getValue());
					searchField.setText(null);
				}
				
			}
		});
		runNumberFilterBox.setEditable(false);
		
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
