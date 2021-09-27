package de.hoppmann.gui.controller.browseView;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Arrays;
import java.util.List;

import org.apache.tools.ant.DirectoryScanner;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.config.User;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;


/*
 * This class is to handle the IGV connection. 
 * Containing: 
 * Check if IGV is running else start
 * Jump to position in IGV
 * 
 */

public class OpenInIGV {

	private String chr; 
	private String pos;
	private String patId;
	private File bamFile = null;
	
	private PrintWriter igvOut = null;
	private BufferedReader igvIn = null;
	private Socket socket = null;
	@SuppressWarnings("unused")
	private String response = "";
	private ProcessBuilder pb = null;
	@SuppressWarnings("unused")
	private Process process = null;
	
	
	private User user = DbConnectionHolder.getInstance().getConfigDB().getUser();
	
	
	public OpenInIGV (String chr, String pos, String patId) {
		this.chr = chr;
		this.pos = pos;
		this.patId = patId;
		
		if (!checkIfBamFileExists()) {
			noBamError();
			return;
		}
		loadVariant();
	}
	
	
	
	
	private void noBamError () {
		Alert alert = new Alert(AlertType.WARNING);
		alert.setHeaderText(null);
		alert.setContentText("No bam-file containing directory chosen, or chosen directory is not"
				+ " set correctly. Please confirm directory in the settings.");
		alert.showAndWait();
	}
	
	
	private boolean checkIfBamFileExists () {
		boolean bamExists = false;
		File bamPath = new File(user.getBamFileDirectory());
		if (user.getBamFileDirectory() != null && bamPath.isDirectory()) {
			DirectoryScanner scanner = new DirectoryScanner();
			scanner.setIncludes(new String[] {patId + ".bam"});
			scanner.setBasedir(bamPath);
			scanner.setCaseSensitive(true);
			scanner.scan();
			List<String> files = Arrays.asList(scanner.getIncludedFiles());
			files.forEach(data -> System.out.println(data));
			if (files.size() == 1)
				bamFile = new File(bamPath + File.separator + files.get(0));
			if (bamFile != null)
				bamExists = true;
		} else {
			noBamError();
			
		}
		return bamExists;
	}
	
	
	
	
	private void loadVariant() {
		
		if (!testIgvConnection())
				connectToIgv(false);

		if (!testIgvConnection()) {
			startIgv();
			connectToIgv(true);
			if (!testIgvConnection())
				generalAlert();
		}
		
		
		if (testIgvConnection()) {
			jumpToPostion();
		} else {
			Alert alert = new Alert(AlertType.WARNING);
			alert.setHeaderText(null);
			alert.setContentText("Connection to IGV was not possible.");
			alert.showAndWait();
		}
		
	}
	
	
	
	private void startIgv () {
		String igvStarter = user.getIgvStarter();
		File igvPath = new File(user.getIgvPath());
		
		pb = new ProcessBuilder("cmd", "/c", igvStarter);
		pb.directory(igvPath);
		try {
			process = pb.start();
			Thread.sleep(8000);
		} catch (IOException | InterruptedException e) {
			e.printStackTrace();
			Alert alert = new Alert(AlertType.ERROR);
			alert.setHeaderText(null);
			alert.setContentText("An error occured starting IGV. Check your IGV settings.");
			alert.showAndWait();
		}
	}
	
	
	
	
	private boolean connectToIgv(boolean retry){
		int numberOfTrys;
		if (retry)
			numberOfTrys = 0;
		else 
			numberOfTrys = 9;
		boolean isConnected = false;
		while (socket == null && numberOfTrys < 10) {
			try {
				socket = new Socket("127.0.0.1", user.getIgvPort());
				igvOut = new PrintWriter(socket.getOutputStream(), true);
				igvIn = new BufferedReader(new InputStreamReader(socket.getInputStream()));

				isConnected = true;
			} catch (IOException e) {
				System.out.println("Trying to connect: " + numberOfTrys);
			}
			numberOfTrys++;
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		return isConnected;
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
	
	
	private void generalAlert() {
		Alert alert = new Alert(AlertType.WARNING);
		alert.setHeaderText(null);
		alert.setContentText("An unknown error occured with IGV.");
		alert.showAndWait();
	}
	
	
	
	private void jumpToPostion() {
		
		
		try {
			File refFile = null;
			if(user.getIgvRefFilePath() != null)
				refFile = new File(user.getIgvRefFilePath());
			if (refFile != null && refFile.exists())
				igvOut.println("genome " + new File(user.getIgvRefFilePath()));
			else
				igvOut.println("genome hg19");
			response = igvIn.readLine();
		} catch (Exception e) {
			e.printStackTrace();
			generalAlert();
			
		}
		
		
		try {
			igvOut.println("load " + bamFile);
			response = igvIn.readLine();
		} catch (IOException e) {
			e.printStackTrace();
			generalAlert();
		}
		
		
		
		
		try {
			igvOut.println("goto chr" + chr + ":" + pos);
			response = igvIn.readLine();
		} catch (Exception e) {
			e.printStackTrace();
			generalAlert();
			
		}
	}
	
	
}
