package de.hoppmann.gui.controller.panel;

import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.panels.Panel;
import de.hoppmann.databases.dataDB.panels.PanelDB;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ListChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.Callback;

public class PrepareBillingTableViewController implements Initializable {


	//	@FXML private InputTableViewController inputTableViewController;
	@FXML private TextField maxPanelSizeField;
	@FXML private TextField maxMultiplyerField;
	@FXML private TextField searchGeneField;
	@FXML private Label curPanelLabel;
	@FXML private ChoiceBox<String> optimizationRuleChooser;
	@FXML private ListView<String> panelListView;
	@FXML private ListView<String> requiredGenesListView;
	@FXML private RadioButton requiredGeneListRadioB;
	@FXML private ListView<String> findingsGenesListView;
	@FXML private RadioButton findingsGeneListRadioB;
	@FXML private ListView<String> excludeGenesListView;
	@FXML private RadioButton excludeGeneListRadioB;
	@FXML private CheckBox bothRestrictions;

	private PanelDB panelDB = DbConnectionHolder.getInstance().getPanelDB();
	private Panel panel;
	private List<String> optimizationRulePossiblities = Arrays.asList("Panel Size", "Multiplyer");
	private Integer maxPanelSize = 25000;
	private Integer maxMultiplyer = 100;




	@FXML
	private void addGeneButtonAction (ActionEvent event) {

		String curSelection = panelListView.getSelectionModel().getSelectedItem();
		if (curSelection != null) {
			if (requiredGeneListRadioB.isSelected()) {
				fillRequiredGenes(curSelection);
				panelListView.getItems().remove(curSelection);
			} else if (findingsGeneListRadioB.isSelected()) {
				if (panelListView.getSelectionModel().getSelectedItem() != null &&
						!findingsGenesListView.getItems().contains(curSelection)) {
					findingsGenesListView.getItems().add(curSelection);
					panelListView.getItems().remove(curSelection);
				}
			} else if (excludeGeneListRadioB.isSelected()) {
				if (panelListView.getSelectionModel().getSelectedItem() != null &&
						!excludeGenesListView.getItems().contains(curSelection)) {
					excludeGenesListView.getItems().add(curSelection);
					panelListView.getItems().remove(curSelection);
				}
			}
		}

	}




	@FXML
	private void removeGeneButtonAction (ActionEvent event) {

		if (requiredGeneListRadioB.isSelected()) {
			if (requiredGenesListView.getSelectionModel().getSelectedItem() != null) {
				panelListView.getItems().add(requiredGenesListView.getSelectionModel().getSelectedItem());
				requiredGenesListView.getItems().remove(requiredGenesListView.getSelectionModel().getSelectedIndex());
			}
		} else if (findingsGeneListRadioB.isSelected()) {
			if (findingsGenesListView.getSelectionModel().getSelectedItem() != null) {
				panelListView.getItems().add(findingsGenesListView.getSelectionModel().getSelectedItem());
				findingsGenesListView.getItems().remove(findingsGenesListView.getSelectionModel().getSelectedItem());
			}
		} else if (excludeGeneListRadioB.isSelected()) {
			if (excludeGenesListView.getSelectionModel().getSelectedItem() != null) {
				panelListView.getItems().add(excludeGenesListView.getSelectionModel().getSelectedItem());
				excludeGenesListView.getItems().remove(excludeGenesListView.getSelectionModel().getSelectedItem());
			}
		}
		Collections.sort(panelListView.getItems());
	}




	@FXML
	private void closeButtonAction (ActionEvent event) {
		Stage stage = (Stage) maxPanelSizeField.getScene().getWindow();
		stage.close();
	}


	@FXML
	private void createBillingTableButtonAction (ActionEvent event) {

		if (requiredGenesListView.getItems().isEmpty()) {
			panel.setRequiredGenesAsSet(null);
		}
		panelDB.persistPanel(panel);
		Set<String> bestGeneSet = fillPanel();

		if (bestGeneSet != null) {
			try {

				FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/panel/BillingTableView.fxml"));

				Parent root = loader.load();

				Stage stage = new Stage();
				stage.setTitle("Billing Table");
				stage.setScene(new Scene(root));

				BillingTableViewController billingTableViewController = loader.getController();
				billingTableViewController.prepareBillingTable(bestGeneSet);
				stage.show();

			} catch (IOException e) {
			}
		}

	}


	private Set<String> fillPanel () {

		Alert alert = new Alert(AlertType.ERROR);
		alert.setTitle("ERROR");
		alert.setHeaderText(null);
		if (!checkIfChosenEntriesInPanel()) {
			alert.setContentText("Not all required genes were found in panel. Remove false entry to continue.");
			alert.showAndWait();
			return null;
		}

		try {
			maxPanelSize = Integer.valueOf(maxPanelSizeField.getText());
			maxMultiplyer = Integer.valueOf(maxMultiplyerField.getText());
		} catch (NumberFormatException e) {
			alert.setContentText("The chosen threshold is not valid.");
			alert.showAndWait();
			return null;
		}

		CreateBestPanel bestPanel = new CreateBestPanel();
		Set<String> bestGeneSet = bestPanel.create(panel, findingsGenesListView.getItems(), excludeGenesListView.getItems(), maxPanelSize, maxMultiplyer ,optimizationRuleChooser.getValue(), bothRestrictions.isSelected());

		return bestGeneSet;


	}










	private void fillPanelGenes (String reduction) {


		List<String> panelGenes = new LinkedList<String>();
		if (reduction != "") {
			panelGenes = panel.getGeneNamesAsSet().stream().filter(Pattern.compile(reduction.toUpperCase()).asPredicate()).collect(Collectors.toList());
		} else {
			panelGenes.addAll(panel.getGeneNamesAsSet());
		}


		Collections.sort(panelGenes);

		panelListView.getItems().clear();
		panelListView.getItems().addAll(panelGenes);


	}



	private void fillRequiredGenes(String curSelection) {

		if (curSelection == null) {
			requiredGenesListView.getItems().addAll(panel.getRequiredGenesAsSet());
		} else {
			if (!requiredGenesListView.getItems().contains(curSelection)) {
				requiredGenesListView.getItems().add(curSelection);
			}
		}

		Collections.sort(requiredGenesListView.getItems());

	}




	private boolean checkIfChosenEntriesInPanel () {

		String goodEntriesTextColor = "-fx-text-fill: black;";
		String falseEntriesTextColor = "-fx-text-fill: red";

		Set<String> fullPanelSet = new HashSet<String>(panelListView.getItems());
		Set<String> falseEntries = new HashSet<String>(requiredGenesListView.getItems());
		falseEntries.removeAll(fullPanelSet);

		requiredGenesListView.setCellFactory(new Callback<ListView<String>, ListCell<String>>() {
			@Override
			public ListCell<String> call(ListView<String> param) {
				return new ListCell<String>(){
					@Override
					protected void updateItem(String item, boolean empty) {
						super.updateItem(item, empty);

						if (falseEntries.contains(item)) {
							setStyle(falseEntriesTextColor);
							setText(item);
						} else {
							setStyle(goodEntriesTextColor);
							setText(item);
						}
					}
				};
			}
		});

		if (falseEntries.size() > 0) {
			return false;
		} else {
			return true;
		}

	}











	public void init(Panel panel) {
		if (panel == null) {
			return;
		}
		this.panel = panel;
		fillPanelGenes("");
		fillRequiredGenes(null);
		maxPanelSizeField.setText(maxPanelSize.toString());
		maxMultiplyerField.setText(maxMultiplyer.toString());
		checkIfChosenEntriesInPanel();
		curPanelLabel.setText(panel.getPanelName());



	}


	@Override
	public void initialize(URL location, ResourceBundle resources) {


		optimizationRuleChooser.getItems().addAll(optimizationRulePossiblities);
		optimizationRuleChooser.getSelectionModel().select("Multiplyer");
		optimizationRuleChooser.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				if (newValue.equals("Multiplyer")) {
					bothRestrictions.setVisible(true);
				} else {
					bothRestrictions.setVisible(false);
				}				
			}
		});


		bothRestrictions.setSelected(false);



		searchGeneField.textProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				fillPanelGenes(newValue);
			}
		});



		requiredGenesListView.focusedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				if (newValue) {
					requiredGeneListRadioB.setSelected(true);
				}
			}
		});



		findingsGenesListView.focusedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				if (newValue) {
					findingsGeneListRadioB.setSelected(true);
				}
			}
		});

		
		excludeGenesListView.focusedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				if (newValue) {
					excludeGeneListRadioB.setSelected(true);
				}
			}
		});

		requiredGenesListView.getItems().addListener(new ListChangeListener<String>(){
			@Override
			public void onChanged(Change<? extends String> c) {
				while (c.next()) {
					if (c.wasAdded() || c.wasRemoved()) {
						panel.setRequiredGenesAsSet(new HashSet<String>(requiredGenesListView.getItems()));
					}
				}

			}
		});
	}




}
