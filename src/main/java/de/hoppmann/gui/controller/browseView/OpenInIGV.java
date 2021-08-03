package de.hoppmann.gui.controller.browseView;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Arrays;
import java.util.List;

import org.apache.tools.ant.DirectoryScanner;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.config.User;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class OpenInIGV {

	private String chr; 
	private String pos;
	private String patId;
	
	private PrintWriter igvOut = null;
	private BufferedReader igvIn = null;
	private Socket socket = null;
	private String response = "";
	private ProcessBuilder pb = null;
	private Process p = null;
	
	User user = DbConnectionHolder.getInstance().getConfigDB().getUser();
	
	
	public OpenInIGV (String chr, String pos, String patId) {
		this.chr = chr;
		this.pos = pos;
		this.patId = patId;
		jumpToPostion();
	}
	
	
	
	private void startIgv () {
		String igvStarter = user.getIgvStarter();
		File igvPath = new File(user.getIgvPath());
		
		pb = new ProcessBuilder("cmd", "/c", igvStarter);
		pb.directory(igvPath);
		try {
			p = pb.start();
		} catch (IOException e) {
			e.printStackTrace();
			Alert alert = new Alert(AlertType.ERROR);
			alert.setHeaderText(null);
			alert.setContentText("An error occured starting IGV. Check your IGV settings.");
			alert.showAndWait();
		}
	}
	
	
	private void connectToIgv() {
		int numberOFTrys = 0;
		while (socket == null && numberOFTrys < 10) {
			try {
				socket = new Socket("127.0.0.1", user.getIgvPort());
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	
	
	
	private boolean testIgvConnection() {
		try {
			igvOut.println("echo");
			response = igvIn.readLine();
			return true;
		} catch (Exception e) {
			return false;
		}
	}
	
	
	
	
	private void jumpToPostion() {
		File bamPath = new File(user.getLastUsedBamPath());
		if (user.getLastUsedBamPath() != null && bamPath.isDirectory()) {
			DirectoryScanner scanner = new DirectoryScanner();
			System.out.println(patId);
			scanner.setIncludes(new String[] {patId + "*.bam"});
			scanner.setBasedir(bamPath);
			scanner.setCaseSensitive(false);
			scanner.scan();
			List<String> files = Arrays.asList(scanner.getIncludedFiles());
			System.out.println(files.size());
		}
		
	
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
