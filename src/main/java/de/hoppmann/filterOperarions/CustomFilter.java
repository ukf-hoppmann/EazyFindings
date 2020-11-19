/**
 * 
 */
package de.hoppmann.filterOperarions;

import de.hoppmann.gui.modelsAndData.FilterSettings;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;

/**
 * @author hoppmann
 *
 */
public class CustomFilter {


	private FilterSettings settings = FilterSettings.getInstance();
	private InputRepository input = InputRepository.getInstance();



	
	

	
	protected void apply() {

		customFilter1();
		customFilter2();
		customFilter3();
		customFilter4();

	}



	private void filterByType (String filterType, String colName, String filterValue) {


		switch (filterType) {

		case  "greater":

			applyNuericFilter(filterType, colName, filterValue);
			break;


		case "greater equal":
			applyNuericFilter(filterType, colName, filterValue);
			break;



		case "less":
			applyNuericFilter(filterType, colName, filterValue);
			break;



		case "less equal":
			applyNuericFilter(filterType, colName, filterValue);
			break;



		case "contains":
			applyStringFilter(filterType, colName, filterValue);
			break;



		case "matches":
			applyStringFilter(filterType, colName, filterValue);
			break;
			
			
		case "contains not":
			applyStringFilter(filterType, colName, filterValue);
			break;
			
			
		case "matches not":
			applyStringFilter(filterType, colName, filterValue);
			break;
		}

	}








	private Double stringToDouble (String numericString) {

		Double stringValue = null;

		try {
			stringValue = Double.valueOf(numericString);
		} catch (Exception e) {
			
		}
		

		return stringValue;
	}





	
	private String getGtValue(InputRepositoryData curRow, String colName) {

		String patId = colName.split(" ")[1];
		String gtValue = null;
		if (colName.contains("gtDepth")) {
			gtValue = curRow.getPatIdVariantsMap().get(patId).getGtDepth().toString();
		} else if (colName.contains("gtType")) {
			gtValue = curRow.getPatIdVariantsMap().get(patId).getGtType().toString();
		}
		return gtValue;
		
	}



	private void applyStringFilter (String filterType, String colName, String filterValue) {

		for (InputRepositoryData curRow : input.getRowDataList()) {
			String colEntry = "";
			if (colName.contains("gtDepth") || colName.contains("gtType")) {
				colEntry = getGtValue(curRow, colName);
			} else {
				colEntry = curRow.get(colName); 
			}


			switch (filterType) {
			case "contains":
				filterContains(colEntry, filterValue, curRow);
				break;

			case "matches":
				filterMatches(colEntry, filterValue, curRow);
				break;
				
			case "contains not":
				filterContainsNot(colEntry, filterValue, curRow);
				break;
				
			case "matches not":
				filterMatchesNot(colEntry, filterValue, curRow);
				break;
				
			}
		}
	}



	
	
	
	private void filterContainsNot (String colEntry, String filterValue, InputRepositoryData curRow) {
		if (colEntry.toLowerCase().contains(filterValue.toLowerCase())) {
			curRow.setKeep(false);
		}
	}


	
	
	
	
	private void filterMatchesNot (String colEntry, String filterValue, InputRepositoryData curRow) {
		if (colEntry.equalsIgnoreCase(filterValue)) {
			curRow.setKeep(false);
		}
	}

	
	
	
	


	private void filterContains (String colEntry, String filterValue, InputRepositoryData curRow) {

		if (!colEntry.toLowerCase().contains(filterValue.toLowerCase())) {
			curRow.setKeep(false);
		}

	}





	private void filterMatches (String colEntry, String filterValue, InputRepositoryData curRow) {

		if (!colEntry.equalsIgnoreCase(filterValue)) {
			curRow.setKeep(false);
		}

	}










	private void applyNuericFilter(String filterType, String colName, String filterValue) {


		Double filterValueAsDouble = stringToDouble(filterValue);

		if (filterValueAsDouble == null || colName == null) {
			return;
		}

		for (InputRepositoryData curRow : input.getRowDataList()) {

			String colEntry = "";
			if (colName.contains("gtDepth") || colName.contains("gtType")) {
				colEntry = getGtValue(curRow, colName);
			} else {
				colEntry = curRow.get(colName); 
			}

			Double colValueAsDouble = stringToDouble(colEntry);

			if (colValueAsDouble == null) {
				continue;
			}


			// check for different numerical filter and apply correct one
			switch (filterType) {

			case  "greater":

				filterGreater(colValueAsDouble, filterValueAsDouble, curRow);
				break;


			case "greater equal":
				filterGreaterEqual(colValueAsDouble, filterValueAsDouble, curRow);
				break;



			case "less":
				filterLess(colValueAsDouble, filterValueAsDouble, curRow);
				break;



			case "less equal":
				filterLessEqual(colValueAsDouble, filterValueAsDouble, curRow);
				break;

			}
		}

	}









	private void filterLess (Double colValueAsDouble , Double filterValueAsDouble, InputRepositoryData curRow) {


		if (!(colValueAsDouble < filterValueAsDouble)) {
			curRow.setKeep(false);
		}
	}




	private void filterLessEqual (Double colValueAsDouble , Double filterValueAsDouble, InputRepositoryData curRow) {

		if (!(colValueAsDouble <= filterValueAsDouble)) {
			curRow.setKeep(false);
		}
	}





	private void filterGreater (Double colValueAsDouble , Double filterValueAsDouble, InputRepositoryData curRow) {

		if (!(colValueAsDouble > filterValueAsDouble)) {
			curRow.setKeep(false);
		}
	}




	private void filterGreaterEqual (Double colValueAsDouble , Double filterValueAsDouble, InputRepositoryData curRow) {

		if (!(colValueAsDouble >= filterValueAsDouble)) {
			curRow.setKeep(false);
		}
	}





















	public void customFilter1() {

		if (settings.getFilterType1() == null || settings.getCustomCol1() == null || settings.getFilterValue1() == null) {
			return;
		}

		String filterType = settings.getFilterType1();
		filterByType(filterType, settings.getCustomCol1(), settings.getFilterValue1());

	}





	public void customFilter2 () {

		if (settings.getFilterType2() == null || settings.getCustomCol2() == null || settings.getFilterValue2() == null) {
			return;
		}

		String filterType = settings.getFilterType2();
		filterByType(filterType, settings.getCustomCol2(), settings.getFilterValue2());

	}




	public void customFilter3 () {

		if (settings.getFilterType3() == null || settings.getCustomCol3() == null || settings.getFilterValue3() == null) {
			return;
		}

		String filterType = settings.getFilterType3();
		filterByType(filterType, settings.getCustomCol3(), settings.getFilterValue3());

	}





	public void customFilter4 () {

		if (settings.getFilterType4() == null || settings.getCustomCol4() == null || settings.getFilterValue4() == null) {
			return;
		}

		String filterType = settings.getFilterType4();
		filterByType(filterType, settings.getCustomCol4(), settings.getFilterValue4());

	}















}
