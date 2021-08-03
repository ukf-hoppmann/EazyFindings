package de.hoppmann.testing;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Optional;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.config.User;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.TilePane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;


public class TestClass {

	
	ProcessBuilder pb = null;
	Process p = null;
	Socket socket = null;
	PrintWriter out = null;
	BufferedReader in = null;
	String response = "";
	
	
	public TestClass() throws Exception{
		connect();
//		createTestEnvironment();
//		test();
		
	}
	
	
	
	private void exitRequest() throws Exception{
		out.println("exit");
		response = in.readLine();
		System.out.println(response);
	}
	
	
	
	
	private Button createJumpButton() {
		TextInputDialog dialog = new TextInputDialog("chr1:1133098");
        dialog.setHeaderText("enter your name");
		Button b = new Button("JumpTo");
		EventHandler<ActionEvent> event = new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent event) {
				Optional<String> result = dialog.showAndWait();
				try {
					jumpTo(dialog.getEditor().getText());
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		};
		b.setOnAction(event);
		return b;
	}
	
	
	
	
	private Button createExitButton() {
		Button b = new Button("Exit");
		EventHandler<ActionEvent> event = new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent event) {
				try {
					exitRequest();
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		};
		b.setOnAction(event);
		return b;
	}
	
	
	
	
	private Button createTryConnectionButton() {
		Button b = new Button("Try Connection");
		EventHandler<ActionEvent> event = new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent event) {
				try {
					tryConnection();
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		};
		b.setOnAction(event);
		return b;
	}
	
	
	
	private void createTestEnvironment () throws Exception{
		Stage stage = new Stage();
        stage.setTitle("creating textInput dialog");
  
        TilePane pane = new TilePane();
        
        
        
        Button jumpButton = createJumpButton();
        Button exitButton = createExitButton();
        Button tryButton = createTryConnectionButton();
        
        
        pane.getChildren().addAll(jumpButton, exitButton, tryButton);
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
        
        

    	// chr1:1133098
    	// chr1:12326932
        
	}
	
	
	
	private void connect() throws Exception {
		int numberOfTrys = 0;
		boolean wasStarted = false;
		while (socket == null && numberOfTrys < 10) {
			try {
				socket = new Socket("127.0.0.1", 60151);
			} catch (Exception e) {
				if (!wasStarted) {
					try {
						startIGV();
						wasStarted = true;
					} catch (InterruptedException e1) {
						e1.printStackTrace();
					}
				}
				System.out.println(numberOfTrys);
				numberOfTrys++;
				Thread.sleep(5000);
			}
			
		}
		out = new PrintWriter(socket.getOutputStream(), true);
		in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		System.out.println("SOCKET :" + socket);
	}
	
	
	
	private boolean tryConnection() {
		
		
		try {
			out.println("echo");
			response = in.readLine();
			System.out.println(response);
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println("FALSE");
			return false;
		}
		
		
	}
	
	
	
	private void jumpTo (String var) throws Exception{
		User user = DbConnectionHolder.getInstance().getConfigDB().getUser();
		if (!tryConnection())
			connect();
		
		FileChooser chooser = new FileChooser();
		chooser.setTitle("Select BAM-file");
		chooser.getExtensionFilters().addAll(
				new FileChooser.ExtensionFilter("BAM", "*.bam")
				);
		String lastBamPath = user.getLastUsedBamPath(); 
		if ( lastBamPath != null && new File(lastBamPath).exists()) 
			chooser.setInitialDirectory(new File(lastBamPath));
	
		File bamFile = chooser.showOpenDialog(new Stage());
		
		if (bamFile != null) {
			DbConnectionHolder.getInstance().getConfigDB().persistBamPath(bamFile.getAbsoluteFile().getParent());
		}
		
		
		out.println("load " + bamFile);
		response = in.readLine();
		System.out.println(response);
		
		out.println("genome hg19");
		response = in.readLine();
		System.out.println(response);
		
			
		out.println("goto " + var);
		response = in.readLine();
		System.out.println(response);
	}
	
	
	
	

		private void startIGV () throws InterruptedException  {
			String igv = "igv-launcher.bat";
			File igvPath = new File("./IGV");
			System.out.println(igvPath.exists());
			
			pb = new ProcessBuilder("cmd", "/c", igv);
			pb.directory(igvPath);
			try {
				p = pb.start();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	
	
	
	
	
	
	
	
	
	
	
	
	
}
