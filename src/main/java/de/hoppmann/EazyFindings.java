/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Optional;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.config.ConfigDB;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ChoiceDialog;
import javafx.stage.Stage;

/**
 *
 * @author hoppmann
 */
public class EazyFindings extends Application {





	private File redirectToLog() throws FileNotFoundException {

		String logDirName = "logs";

		File logDir = new File(logDirName);
		if (!logDir.exists()){
			logDir.mkdir();
		}



		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
		Date date = new Date();
		String errorOut = logDir + File.separator + dateFormat.format(date) + "_ERROR.txt";

		PrintStream errorStream = new PrintStream(errorOut);
		System.setErr(errorStream);

		return logDir;
	}






	private void startIGV () throws InterruptedException  {
		String igv = "igv.bat";
		File igvPath = new File("C:\\Program Files\\IGV_2.10.2\\");
		
		ProcessBuilder pb = new ProcessBuilder("cmd", "/c", igv);
		pb.directory(igvPath);
		try {
			Process p = pb.start();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Thread.sleep(5000);
	}
	
	

	private void jumpTo (Socket socket, String var) throws Exception {
		int numberOfTrys = 0;
		while (socket == null && numberOfTrys < 10) {
			System.out.println(socket);
			System.out.println(numberOfTrys);
			try {
				socket = new Socket("127.0.0.1", 60151);
			} catch (Exception e) {
				startIGV();
				numberOfTrys++;
			}
		
		}
		
		System.out.println("SOCKET :" + socket);
		if (socket == null)
			Platform.exit();
		
//		System.out.println("Just HeRe");
		
		PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
		BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		
//		System.out.println("HERE");
		
		out.println("load E:\\NeuerOrdner\\Run93\\1134_1.bam,E:\\NeuerOrdner\\Run93\\1134_1.tdf");
		String response = in.readLine();
		System.out.println(response);
		
		out.println("genome hg19");
		response = in.readLine();
		System.out.println(response);
		
		out.println("goto chr1:1133098");
		response = in.readLine();
		System.out.println(response);
	}
	
	

	@Override
	public void start(Stage stage) throws Exception {

		Socket socket = null;

		jumpTo(socket, "chr1:1133098");
		socket = null;
		jumpTo(socket, "chr1:12326932");
		socket = null;
		
//		out.println("goto chr1:12326932");
//		response = in.readLine();
//		System.out.println(response);
		
		
		
		while (socket != null) {
//			System.out.println(socket);
//			System.out.println(socket.isClosed());
//			System.out.println(socket.getPort());
//			System.out.println(new Socket("127.0.0.1", 60151));
			Thread.sleep(2000);
		}
		
		System.out.println("DONE");
		Platform.exit();
		
		
//		out.println("snapshotDirectory E:\\Neuer Ordner\\Run93");
//		response = in.readLine();
//		System.out.println(response);
//		
//		out.println("snapshot");
//		response = in.readLine();
//		System.out.println(response);
		
		
		
		

		
//		redirectToLog();
		

//		ConfigDB config = DbConnectionHolder.getInstance().getConfigDB();
//		config.getData(config.getNameList().get(0));
////		System.out.println(config.getUser().getUserName());
//
//		new PrepareReport(new PatientInfo());
//		Platform.exit();


//		String databaseDir = "databases";
//		File file = new File(databaseDir);
//		if (!file.exists()) {
//			file.mkdir();
//		}
//
//
//		stage.setOnCloseRequest(event -> {
//
//			DbConnectionHolder.getInstance().closeSession();
//			Platform.exit();
//		});
//
//		
//
//		ConfigDB config = DbConnectionHolder.getInstance().getConfigDB();
//
//
//		ObservableList<String> choices = FXCollections.observableArrayList(config.getNameList());
//		ChoiceDialog<String> dialog = new ChoiceDialog<String>();
//		dialog.getItems().addAll(choices);
//		if (config.getNameList().iterator().hasNext())
//			dialog.setSelectedItem(config.getNameList().iterator().next());
//		dialog.setTitle("Choose User");
//		dialog.setHeaderText(null);
//		dialog.setContentText("Choose User:");
//
//		Optional<String> result = dialog.showAndWait();
//
//		if (result.isPresent()) {
//			config.getData(dialog.getSelectedItem());
//		}
//
//
//
//
//
//		FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/mainView/MainView.fxml")); 
//		Parent root = fxmlLoader.load();
//
//		Scene scene = new Scene(root);
//		stage.setTitle("EazyFindings");
//		stage.setScene(scene);
//
//		stage.show();

	}







	/**
	 * @param args the command line arguments
	 */
	public static void main(String[] args) {
		launch(args);
	}

}
