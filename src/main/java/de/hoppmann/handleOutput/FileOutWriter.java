package de.hoppmann.handleOutput;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.LinkedList;
import java.util.List;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.config.User;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;

public class FileOutWriter {









	public void exportToFile(File fileOut, Boolean saveFullList) throws Exception {


		InputRepository findings = InputRepository.getInstance();
		User user = DbConnectionHolder.getInstance().getConfigDB().getUser();


		if (fileOut != null ) {
			BufferedWriter writer = new BufferedWriter(new FileWriter(fileOut));

			// add additional columns
			List<String> outHeader = new LinkedList<String>();

			writer.write(String.join(user.getInputFileDelimiter(), outHeader));
			writer.newLine();


			for (InputRepositoryData curRow : findings.getRowDataList()) {
				if (saveFullList) {
					addToFile(curRow, writer, user);
				} else {
					if (curRow.getSelected()) {
						addToFile(curRow, writer, user);
					}
				}
			}

			writer.close();


			// remember folder
			DbConnectionHolder.getInstance().getConfigDB().getUser().setLastSavedFilePath(fileOut.getAbsoluteFile().getParent());
			DbConnectionHolder.getInstance().getConfigDB().persistFileOutPath();

		}


	}



	private void addToFile (InputRepositoryData curRow, BufferedWriter writer, User user) throws Exception {

		List<String> outLine = new LinkedList<String>();
		outLine.add(curRow.getSelected().toString());
		outLine.add(curRow.getAnnotation().getAnnotationNotes().getNotes());
		outLine.add(curRow.getEvidences());

		for (String curEntry : InputRepository.getInstance().getAllVarList()) {
			outLine.add(curRow.get(curEntry));
		}

		writer.write(String.join(user.getInputFileDelimiter(), outLine));
		writer.newLine();

	}
	
	
	
	
	
//	public void exportShown (File fileOut) {
//		
//		InputRepository findings = InputRepository.getInstance();
//		User user = DbConnectionHolder.getInstance().getConfigDB().getUser();
//
//
//		if (fileOut != null ) {
//			BufferedWriter writer = new BufferedWriter(new FileWriter(fileOut));
//
//			// add additional columns
//			List<String> outHeader = new LinkedList<String>();
//
//			writer.write(String.join(user.getInputFileDelimiter(), outHeader));
//			writer.newLine();
//
////			for (InputRepositoryData curRow : findings.getRowDataList()) {
////				if (saveFullList) {
////					addToFile(curRow, writer, user);
////				} else {
////					if (curRow.getSelected()) {
////						addToFile(curRow, writer, user);
////					}
////				}
////			}
//
//			writer.close();
//
//
//			// remember folder
//			DbConnectionHolder.getInstance().getConfigDB().getUser().setLastSavedFilePath(fileOut.getAbsoluteFile().getParent());
//			DbConnectionHolder.getInstance().getConfigDB().persistFileOutPath();
//		
//		
//		
//		
//		
//	}










}
