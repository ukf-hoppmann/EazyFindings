package de.hoppmann.gui.controller.panel;

import java.net.URL;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.geneInfoDB.GeneInfoDB;
import de.hoppmann.databases.geneInfoDB.HPO;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ListView;
import javafx.scene.control.Slider;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class HpoPanelViewController implements Initializable {

	@FXML private ListView<String> hpoTermsListView;
	@FXML protected ListView<String> panelTermsListView;
	@FXML private Slider overlapSlider;
	@FXML private TextField searchField;
	private List<String> hpoTermList;
	private TextArea genePanelArea;
//	private NewPanelViewController newPanelViewController;


	@FXML
	private void addToPanelTermsListButtonAction() {
		String selectedItem = hpoTermsListView.getSelectionModel().getSelectedItem();
		if (selectedItem != null && !panelTermsListView.getItems().contains(selectedItem)) {
			panelTermsListView.getItems().add(selectedItem);
		}
		Collections.sort(panelTermsListView.getItems());
	}




	@FXML
	private void removeFromPanelTermsListButtonAction() {
		String selectedItem = panelTermsListView.getSelectionModel().getSelectedItem();
		if (selectedItem != null) {
			panelTermsListView.getItems().remove(selectedItem);
		}
		Collections.sort(panelTermsListView.getItems());
	}


	
	
	@FXML
	private void addToPanelButtonAction () {
		Map<String, Integer> geneMap = new HashMap<>();
		GeneInfoDB geneInfoDb = DbConnectionHolder.getInstance().getGeneInfoDB();
		for (String curTerm : panelTermsListView.getItems()) {
			List<HPO> hpoInfoList = geneInfoDb.getHpoInfoByHpoTerm(curTerm);
			for (HPO curHpoInfo : hpoInfoList) {
				String curGene = curHpoInfo.getGeneName();
				if (!geneMap.containsKey(curGene)) {
					geneMap.put(curGene, 1);
				} else {
					Integer i = geneMap.get(curGene);
					geneMap.put(curGene, ++i);
				}
			}
		}
		int overlap = (int) overlapSlider.getValue();
		
		List<String> geneOutList = new LinkedList<>();
		for (String curGene : geneMap.keySet()) {
			if (geneMap.get(curGene) >= overlap)
				geneOutList.add(curGene);
		}
		
		geneOutList.addAll(Arrays.asList(genePanelArea.getText().split("\n")));
		geneOutList = geneOutList.stream().distinct().collect(Collectors.toList());
		Collections.sort(geneOutList);
		genePanelArea.setText(String.join("\n", geneOutList));
	}

	


	@FXML
	private void replacePanelButtonAction () {
		Map<String, Integer> geneMap = new HashMap<>();
		GeneInfoDB geneInfoDb = DbConnectionHolder.getInstance().getGeneInfoDB();
		for (String curTerm : panelTermsListView.getItems()) {
			List<HPO> hpoInfoList = geneInfoDb.getHpoInfoByHpoTerm(curTerm);
			for (HPO curHpoInfo : hpoInfoList) {
				String curGene = curHpoInfo.getGeneName();
				if (!geneMap.containsKey(curGene)) {
					geneMap.put(curGene, 1);
				} else {
					Integer i = geneMap.get(curGene);
					geneMap.put(curGene, ++i);
				}
			}
		}
		int overlap = (int) overlapSlider.getValue();
		
		List<String> geneOutList = new LinkedList<>();
		for (String curGene : geneMap.keySet()) {
			if (geneMap.get(curGene) >= overlap)
				geneOutList.add(curGene);
		}
		
		geneOutList = geneOutList.stream().distinct().collect(Collectors.toList());
		Collections.sort(geneOutList);
		genePanelArea.setText(String.join("\n", geneOutList));
	}

	
	private void searchInputByFieldEntry (String searchString) {
		if (searchString == null || searchString == "") {
			hpoTermsListView.getItems().addAll(hpoTermList);
			return;
		}
		
		List<String> reducedList = new LinkedList<>();
		for (String curEntry : hpoTermList) {
			if (curEntry.toLowerCase().contains(searchString.toLowerCase()))
				reducedList.add(curEntry);
		}
		hpoTermsListView.getItems().clear();
		hpoTermsListView.getItems().addAll(reducedList);
	}


	protected void init(TextArea genePanelArea) {
		this.genePanelArea = genePanelArea;
	}
	

	@Override
	public void initialize(URL location, ResourceBundle resources) {

		hpoTermList = DbConnectionHolder.getInstance().getGeneInfoDB().getHpoTermList();
		Collections.sort(hpoTermList);
		hpoTermsListView.getItems().addAll(hpoTermList);
		
		searchField.textProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				searchInputByFieldEntry(newValue);
			}
		});


	}

}
