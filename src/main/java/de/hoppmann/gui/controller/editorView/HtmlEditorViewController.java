/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.editorView;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.web.HTMLEditor;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class HtmlEditorViewController implements Initializable {
    
    @FXML HTMLEditor htmlEditor = new HTMLEditor();
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        String string = "<h3>Untersuchte Gene</h3>\n" +
"<table style=\"width: 100%\" border=\"1\">\n" +
"	<tbody>\n" +
"		<tr>\n" +
"			<td><small><small>Gen</small></small></td>\n" +
"			<td><small><small>OMIM Gen</small></small></td>\n" +
"			<td><small><small>Vererbung</small></small></td>\n" +
"			<td><small><small>NCBI RefSeq</small></small></td>\n" +
"			<td><small><small>kodierender Bereich (kb)</small></small></td>\n" +
"			<td><small><small>Muliplikator</small></small></td>\n" +
"			<td><small><small>Erkrankung</small></small></td>\n" +
"			<td><small><small>OMIM Erkrankung</small></small></td>\n" +
"		</tr>\n" +
"		<tr>\n" +
"			<td><small><small>COL1A1</small></small></td>\n" +
"			<td><small><small>120150</small></small></td>\n" +
"			<td><small><small>AD</small></small></td>\n" +
"			<td><small><small>NM_000088.3</small></small></td>\n" +
"			<td><small><small>4.344</small></small></td>\n" +
"			<td><small><small>17</small></small></td>\n" +
"			<td><small><small>Bone mineral density variation QTL, osteoporosis<br>Caffey disease<br>Ehlers-Danlos syndrome, arthrochalasia type, 1<br>Osteogenesis imperfecta, type I<br>Osteogenesis imperfecta, type II<br>Osteogenesis imperfecta, type III<br>Osteogenesis imperfecta, type IV</small></small></td>\n" +
"			<td><small><small>166710<br>114000<br>130060<br>166200<br>166210<br>259420<br>166220</small></small></td>\n" +
"		</tr>\n" +
"		<tr>\n" +
"			<td><small><small>SHROOM3</small></small></td>\n" +
"			<td><small><small>604570</small></small></td>\n" +
"			<td><small><small></small></small></td>\n" +
"			<td><small><small>NM_020859.3</small></small></td>\n" +
"			<td><small><small>5.98</small></small></td>\n" +
"			<td><small><small>23</small></small></td>\n" +
"			<td><small><small></small></small></td>\n" +
"			<td><small><small></small></small></td>\n" +
"		</tr>\n" +
"		</tr>\n" +
"			<td><small><small><b>&sum;</b></small></small></td>\n" +
"			<td><small><small><b></b></small></small></td>\n" +
"			<td><small><small><b></b></small></small></td>\n" +
"			<td><small><small><b></b></small></small></td>\n" +
"			<td><small><small><b>10.324</b></small></small></td>\n" +
"			<td><small><small><b>40</b></small></small></td>\n" +
"			<td><small><small><b></b></small></small></td>\n" +
"			<td><small><small><b></b></small></small></td>\n" +
"	</tbody>";
        
        htmlEditor.setHtmlText(string);
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        // TODO
    }    
    
}
