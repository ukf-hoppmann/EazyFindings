package de.hoppmann.prepareReport;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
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
		
		String senderHeader = "<b>Medizinisches Versorgunszenztum</b>";
		String sender = "<b>Ekkehard</b><br></br>There";
//		sender = "<b>HALLO";
		String receiver = "HALLO";
		
		
		
		parameters.put("Sender", sender);
		parameters.put("Receiver", receiver);
		parameters.put("SenderHeader", senderHeader);
		
		
		
	}
	
	
	
	
	
	private void createReport () throws Exception {
		
		String template = "C:\\Users\\Anselm\\Documents\\GitHub\\EazyReport\\EazyFindings_Positiv_Report_A4.jrxml";
		File templateFile = new File(template);
		InputStream input = new FileInputStream(templateFile);
		
		JasperDesign jDesign = JRXmlLoader.load(input);
		JasperReport jReport = JasperCompileManager.compileReport(jDesign);
		JasperPrint jPrint = JasperFillManager.fillReport(jReport, parameters, new JREmptyDataSource());
		
		JasperViewer.viewReport(jPrint);
//		OutputStream outputStream = new FileOutputStream(new File("C:\\Users\\Anselm\\Documents\\GitHub\\EazyReport\\test.pdf"));
//		JasperExportManager.exportReportToPdfStream(jPrint, outputStream);
		
		
	}
	
	
	

}
