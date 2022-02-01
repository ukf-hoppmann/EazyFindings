/**
 * 
 */
package de.hoppmann.filterOperarions;

import de.hoppmann.gui.modelsAndData.FilterSettings;
import de.hoppmann.gui.modelsAndData.FilterSettings.CustomFilterData;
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

		for (CustomFilterData curFilter : settings.getCustomFilterList()) {
			filterByType(curFilter.getColumnName(), curFilter.getFilterType(), curFilter.getFilterValue());
		}

	}



	private void filterByType (String columnName, String filterType, String filterValue) {


		switch (filterType) {

		case  "greater":

			applyNuericFilter(filterType, columnName, filterValue);
			break;


		case "greater equal":
			applyNuericFilter(filterType, columnName, filterValue);
			break;



		case "less":
			applyNuericFilter(filterType, columnName, filterValue);
			break;



		case "less equal":
			applyNuericFilter(filterType, columnName, filterValue);
			break;



		case "contains":
			applyStringFilter(filterType, columnName, filterValue);
			break;



		case "matches":
			applyStringFilter(filterType, columnName, filterValue);
			break;


		case "contains not":
			applyStringFilter(filterType, columnName, filterValue);
			break;


		case "matches not":
			applyStringFilter(filterType, columnName, filterValue);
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


}
