package de.hoppmann.prepareReport;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

import javax.swing.filechooser.FileNameExtensionFilter;

import org.jfree.io.FileUtilities;

import com.google.common.io.Files;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.config.User;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.ooxml.JRDocxExporter;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.view.JasperViewer;

public class PrepareReport {
	
	private PatientInfo patInfo;
	Map<String, Object> parameters = new HashMap<String, Object>();
	
	
	public PrepareReport (PatientInfo patInfo) {
		this.patInfo = patInfo;
		
		try {
			collectData();
			createReport();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	
	
	
	private void collectData () {
		
//		String sender = patInfo.getCorrespondingPhysician();
		
//		sender = "<span style=\"color: red;\">This is red colored text</span> <br>";
		
//		String receiver = patInfo.getRefDocName() + "\n" + patInfo.getRefDocAddress() + "\n" + patInfo.getRefgDocCity();
		
		String senderHeader = "<b>Medizinisches Versorgunszenztum</b><br></br>"
				+ "Strahlentherapie<br></br>Humangenetik<br></br>Transfusionsmedizin<br></br><br></br>";
		String sender = "<style size='11'><b>Humangenetik</b></style><br></br>"
				+ "<b>PD Dr. Ekkehart Lausch</b><br></br>"
				+ "Sektionsleiter Pädiatrische Genetik<br></br>"
				+ "Robert-Koch-Str.3, D-79106 Freiburg<br></br>"
				+ "Tel:	+49(0)761 270-94440<br></br>"
				+ "Fax:	+49 (0)761 270-94030<br></br>"
				+ "E-Mail	ekkehart.lausch@uniklinik-freiburg.de";
		
		
		
		String receiver = "Herr<br></br>"
				+ "Anselm Hoppmann<br></br>"
				+ "Fachbioinformatiker<br></br>"
				+ "Uferst. 67<br></br>"
				+ "<b>D-79115 Freiburg</b>";
		
		
		String receiverHeader = "<b>MVZ des Universitätsklinikums Freiburg</b><br></br>"
				+ "Robert-Koch-Str. 3, 79106 Freiburg";
		
		
		parameters.put("Sender", senderHeader + sender);
		parameters.put("Receiver", receiver);
		parameters.put("ReceiverHeader", receiverHeader);
//		parameters.put("SenderHeader", senderHeader);
		
		
		
	}
	
	
	
	
	private File chooseOutFile ( ) {
		FileChooser chooser = new FileChooser();
		chooser.setTitle("Select output file");
		String lastSavedReport = DbConnectionHolder.getInstance().getConfigDB().getUser().getLastSavedReportPath();
		
		if (lastSavedReport != null)
			chooser.setInitialDirectory(new File(lastSavedReport));

		chooser.getExtensionFilters().addAll(
				new FileChooser.ExtensionFilter("PDF", "*.pdf"),
				new FileChooser.ExtensionFilter("Word", "*.docx")
				);
		
		File outFile = chooser.showSaveDialog(new Stage());
		return outFile;
	}
	
	
	
	
	
	
	private void createReport () throws Exception {
		
		String template = "C:\\Users\\Anselm\\Documents\\GitHub\\EazyReport\\EazyFindings_Positiv_Report_A4.jrxml";
		File templateFile = new File(template);
		InputStream input = new FileInputStream(templateFile);
		
		File outFile = chooseOutFile();
		
		System.out.println(outFile.getAbsolutePath());
		
		
//		JasperDesign jDesign = JRXmlLoader.load(input);
//		JasperReport jReport = JasperCompileManager.compileReport(jDesign);
//		JasperPrint jPrint = JasperFillManager.fillReport(jReport, parameters, new JREmptyDataSource());
//		
//		if (outFile != null) {
//			DbConnectionHolder.getInstance().getConfigDB().getUser().setLastSavedReportPath(outFile.getParent());
//			DbConnectionHolder.getInstance().getConfigDB().persistReportOutPath();
//			System.out.println(DbConnectionHolder.getInstance().getConfigDB().getUser().getLastSavedReportPath());
//			
//			if (Files.getFileExtension(outFile.getAbsolutePath()).equalsIgnoreCase(".pdf")) {
//				System.out.println(outFile.getAbsolutePath());
//			}
//			
////			OutputStream outputStream = new FileOutputStream(outFile);
////			JasperExportManager.exportReportToPdfStream(jPrint, outputStream);
////			
////			JRDocxExporter exporter = new JRDocxExporter();
////			exporter.setExporterInput(new SimpleExporterInput(jPrint));
////			exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outFile));
////			exporter.exportReport();
//		} else {
////			JasperViewer.viewReport(jPrint);
//		}
		
	}
	
	
	

}
