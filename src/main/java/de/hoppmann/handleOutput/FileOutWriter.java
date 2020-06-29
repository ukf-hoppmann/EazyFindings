package de.hoppmann.handleOutput;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.LinkedList;
import java.util.List;

import org.omg.PortableInterceptor.INACTIVE;

import de.hoppmann.dataReadIn.HeaderNamings;
import de.hoppmann.databases.dataDB.config.ConfigDB;
import de.hoppmann.databases.dataDB.config.User;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableDataNew;

public class FileOutWriter {

	
	
	
	
	
	
	
	
	public void exportToFile(File fileOut, Boolean saveFullList) throws Exception {
	
		
		InputRepository findings = InputRepository.getInstance();
		User user = ConfigDB.getInstance().getUser();

		
		if (fileOut != null ) {
			BufferedWriter writer = new BufferedWriter(new FileWriter(fileOut));

			// add additional columns
			List<String> outHeader = new LinkedList<String>();
			outHeader.add(HeaderNamings.STORE_COL);
			outHeader.add(HeaderNamings.NOTES_COL);
			outHeader.add(HeaderNamings.NUMBER_OF_EVIDENCE_COL);
			outHeader.add(HeaderNamings.EVIDENCE_COL);
			outHeader.addAll(findings.getHeader());

			writer.write(String.join(user.getInputFileDelimiter(), outHeader));
			writer.newLine();


			for (TableDataNew curRow : findings.getRowData()) {
				if (saveFullList) {
					addToFile(curRow, writer, user);
				} else {
					if (curRow.getIsSelected()) {
						addToFile(curRow, writer, user);
					}
				}
			}

			writer.close();


			// remember folder
			ConfigDB.getInstance().getUser().setLastSavedFilePath(fileOut.getAbsoluteFile().getParent());
			ConfigDB.getInstance().persistFileOutPath();

		}


	}
	
	
	
	private void addToFile (TableDataNew curRow, BufferedWriter writer, User user) throws Exception {
		
		List<String> outLine = new LinkedList<String>();
		outLine.add(curRow.getIsSelected().toString());
		outLine.add(curRow.getNotes());
		outLine.add(curRow.getNumberOfEvidences());
		outLine.add(curRow.getEvidences());

		for (String curEntry : InputRepository.getInstance().getAllVarList()) {
			outLine.add(curRow.get(curEntry));
		}
		
		writer.write(String.join(user.getInputFileDelimiter(), outLine));
		writer.newLine();
		
	}
	
	
	
	
	
	
	
	
	
	
}
