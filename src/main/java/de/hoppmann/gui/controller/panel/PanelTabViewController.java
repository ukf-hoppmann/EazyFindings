package de.hoppmann.gui.controller.panel;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;

public class PanelTabViewController implements Initializable{

	@FXML PanelViewController panelViewController;
	@FXML HpoPanelViewController hpoPanelViewController;
	
	
	
	
	
	
	
	
	
	
	


	@Override
	public void initialize(URL location, ResourceBundle resources) {
		panelViewController.init(hpoPanelViewController);
		// TODO Auto-generated method stub
	}
	
	public PanelViewController getPanelViewController() {
		return panelViewController;
	}

	public void setPanelViewController(PanelViewController panelViewController) {
		this.panelViewController = panelViewController;
	}

	public HpoPanelViewController getHpoPanelViewController() {
		return hpoPanelViewController;
	}

	public void setHpoPanelViewController(HpoPanelViewController hpoPanelViewController) {
		this.hpoPanelViewController = hpoPanelViewController;
	}

}
