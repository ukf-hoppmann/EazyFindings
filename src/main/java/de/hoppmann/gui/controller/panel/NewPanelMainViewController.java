package de.hoppmann.gui.controller.panel;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.layout.AnchorPane;

public class NewPanelMainViewController implements Initializable {
	
	@FXML private AnchorPane hpoPanelView;
	@FXML private NewPanelViewController newPanelViewController;
	@FXML private HpoPanelViewController hpoPanelViewController;
//	private PanelTabViewController panelTabViewController;
	
	protected void init(PanelViewController panelTabViewController) {
//		this.panelTabViewController = panelTabViewController;
		newPanelViewController.init(panelTabViewController, hpoPanelViewController);
		hpoPanelViewController.init(newPanelViewController.geneTextArea);
		
	}
	
	
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		
	}

}
