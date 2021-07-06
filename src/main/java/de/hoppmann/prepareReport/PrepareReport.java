package de.hoppmann.prepareReport;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import com.google.common.io.Files;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.ooxml.JRDocxExporter;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.view.JasperViewer;

public class PrepareReport {
	
	private PatientInfo patInfo;
	private Map<String, Object> parameters = new HashMap<String, Object>();
	private Map<String, Object> subParams = new HashMap<>();
	private List<ReportDataItemBean> geneItems = new LinkedList<>();
	
	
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
		
		
		
		String receiverHeader = "<b>MVZ des Universitätsklinikums Freiburg</b><br></br>"
				+ "Robert-Koch-Str. 3, 79106 Freiburg<br></br><br></br>";
		
		String receiver = "<style size='11'>Herr<br></br>"
				+ "Anselm Hoppmann<br></br>"
				+ "Fachbioinformatiker<br></br>"
				+ "Uferst. 67<br></br>"
				+ "<b>D-79115 Freiburg</b></style>";
		
		
		String patFullName = "MUSTERMANN, Max";
		String dob = "12.06.2025";
		String ourRef = "1221-1";
		String indication = "Corona / Covid-19";
		String sex = "Männlich";
		String probe = "EDTA-Blut";
		String probeDate = "29.06.2034";
		
		
		String disease = "Kleinwuchs";
		String introductionText = "Sehr geehrte Kollegin, sehr geehrter Kollege,\r\n"
				+ "wir bedanken uns für die Zusendung einer Probe des o.g. Patienten / der o.g. Patientin "
				+ "zur molekulargenetischen diagnostischen Untersuchung bei klinischem erheblichem <b>"+ disease + "</b>.<br></br>";

		String examination = "<b>Multi-Gen-Panel-Analyse</b> mittels Next Generation Sequencing (NGS)";
		String result = "Nachweis zweier Varianten im NPR2-Gen, die mit dem Vorliegen einer akromesomelen Dysplasie Typ Maroteaux vereinbar sind.";
		
		
		
		String subReport = "C:\\Users\\Anselm\\Documents\\GitHub\\EazyReport\\EazyReport\\Gene_SubReport_A4.jrxml";

		
		
		
		
		
		parameters.put("Sender", senderHeader + sender);
		parameters.put("Receiver", receiverHeader + receiver);
		parameters.put("PatFullName", patFullName);
		parameters.put("PatDOB", dob);
		parameters.put("ReferenceId", ourRef);
		parameters.put("Indication", indication);
		parameters.put("Sex", sex);
		parameters.put("Probe", probe);
		parameters.put("ProbeDate", probeDate);
		parameters.put("Introduction", introductionText);
		parameters.put("Examination", examination);
		parameters.put("Result", result);
//		parameters.put("GeneText", gene1 + "\n\n" + gene2);
//		parameters.put("Subreport", subReport);
//		parameters.put("{REPORT_CONNECTION}", subReport);

		
		
		String gene1 = "<b>NPR2</b>\n"
				+ "Dunkel war’s, der Mond schien helle,\r\n"
				+ "schneebedeckt die grüne Flur,\r\n"
				+ "als ein Wagen blitzesschnelle,\r\n"
				+ "langsam um die Ecke fuhr.";
		
		
		String gene2 = "<b>NPR2</b><br></br>"
				+ "Drinnen saßen stehend Leute\r\n"
				+ "schweigend ins Gespräch vertieft\r\n"
				+ "als ein totgeschossener Hase\r\n"
				+ "auf der Sandbank Schlittschuh lief";
		
		geneItems.add(new ReportDataItemBean(gene1));
		geneItems.add(new ReportDataItemBean(gene2));
		
	}
	
	
	
	
	private File chooseOutFile ( ) {
		FileChooser chooser = new FileChooser();
		chooser.setTitle("Select output file");
		String lastSavedReport = DbConnectionHolder.getInstance().getConfigDB().getUser().getLastSavedReportPath();
		
		if (lastSavedReport != null)
			chooser.setInitialDirectory(new File(lastSavedReport));

		chooser.getExtensionFilters().addAll(
				new FileChooser.ExtensionFilter("Word", "*.docx"),
				new FileChooser.ExtensionFilter("PDF", "*.pdf")
				);
		File outFile = chooser.showSaveDialog(new Stage());
		return outFile;
	}
	
	
	
	
	
	private JasperReport prepareSubreport () throws Exception {
		
//		String template = "C:\\Users\\Anselm\\Documents\\GitHub\\EazyReport\\EazyReport\\Gene_SubReport_A4.jrxml";
		String template = "C:\\Users\\hoppmann\\Documents\\GitHub\\EazyReport\\EazyReport\\Gene_SubReport_A4.jrxml";
		File templateFile = new File(template);
		InputStream input = new FileInputStream(templateFile);
		JasperDesign jDesign = JRXmlLoader.load(input);
		
		JasperReport jSubReport = JasperCompileManager.compileReport(jDesign);
//		JasperPrint jPrint = JasperFillManager.fillReport(jSubReport, subParams, new JREmptyDataSource());
		
		return jSubReport;
		
	}
	
	
	
	
	
	
	private void createReport () throws Exception {
		
//		String template = "C:\\Users\\Anselm\\Documents\\GitHub\\EazyReport\\EazyReport\\EazyFindings_Positiv_Report_A4.jrxml";
//		String template = "C:\\Users\\hoppmann\\Documents\\GitHub\\EazyReport\\EazyFindings_Positiv_Report_A4.jrxml";
		String template = "C:\\Users\\hoppmann\\Documents\\GitHub\\EazyReport\\EazyReport\\EazyFindings_Positiv_Report_A4.jrxml";
		File templateFile = new File(template);
		
		InputStream input = new FileInputStream(templateFile);
		
//		File outFile = chooseOutFile();
		File outFile = new File("C:\\data\\JasperReport\\test.docx");
		outFile = new File("C:\\data\\JasperReport\\test.pdf");
//		outFile = null;
		
		
		
		
//		List<ReportDataItemBean> items = new LinkedList<>();
//		items.add(new ReportDataItemBean("Gen 1"));
//		items.add(new ReportDataItemBean("Gen 2"));
		JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(geneItems);
		
		
		
		
		
		JasperDesign jDesign = JRXmlLoader.load(input);
		JasperReport jReport = JasperCompileManager.compileReport(jDesign);
		JasperPrint jPrint = JasperFillManager.fillReport(jReport, parameters, 
				
				// hier muss die Datenquelle hin
				dataSource
				/*new JREmptyDataSource()*/);
		
		if (outFile != null) {
			DbConnectionHolder.getInstance().getConfigDB().getUser().setLastSavedReportPath(outFile.getParent());
			DbConnectionHolder.getInstance().getConfigDB().persistReportOutPath();
			if (Files.getFileExtension(outFile.getAbsolutePath()).equalsIgnoreCase("pdf")) {
				OutputStream outputStream = new FileOutputStream(outFile);
				JasperExportManager.exportReportToPdfStream(jPrint, outputStream);
			} else if (Files.getFileExtension(outFile.getAbsolutePath()).equalsIgnoreCase("docx")) {
				JRDocxExporter exporter = new JRDocxExporter();
				exporter.setExporterInput(new SimpleExporterInput(jPrint));
				exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outFile));
				exporter.exportReport();	
			}
		} else {
			JasperViewer.viewReport(jPrint);
		}
		
	}
	
	
	

}
