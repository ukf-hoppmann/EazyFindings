package de.hoppmann.generalOprations;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * 
 * @author hoppmann
 *
 *	This class contains the most often used checks for different types of values
 *
 *	String 	-> replace new lines with <br>
 *			-> remove white spaces
 *			-> replace <br> with new lines
 *			-> if string == null return "" else return string
 *	
 *	Boolean	-> if bool == null return false else return bool
 *	
 *	Double 	-> convert string to double, if not possible return null
 *			-> convert double to string, if double null return ""
 *
 *	Integer	-> convert string to int, if not possible return null
 *			-> convert int to string, if int == null return ""
 *
 *	Date	-> convert string to date 
 *	
 */
public class CheckValues {
	
	
	static public LocalDate stringToDate (String string) {
		string = checkNull(string);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		return LocalDate.parse(string, formatter);
	}
	
	static public String removeWhiteSpace (String string) {
		string = checkNull(string);
		string = string.replaceAll("\\s+", "");
		return string;
	}
	
	static public String replaceNewLine (String string) {
		string = checkNull(string);
		string = string.replaceAll("\n", "<br>");
		return string;
	}
	
	static public String addNewLine (String string) {
		string = checkNull(string);
		string = string.replaceAll("<br>", "\n");
		return string;
	}

	static public String checkNull (String s){
		return s == null ? "" : s;
	}

	static public Boolean checkNull (Boolean b) {
		return b == null ? false : b;
	}
	
	static public Double stringToDouble (String string) {
		try {
			return Double.valueOf(string);
		} catch (Exception e) {
			return null;
		}
	}
	
	static public Integer stringToInt (String string) {
		try {
			return Integer.valueOf(string);
		} catch (Exception e) {
			return null;
		}
	}
	
	static public String intToString (Integer i) {
		return i == null ? "" : Integer.toString(i);
	}

	
	static public String doubleToString (Double d) {
		return d == null ? "" : Double.toString(d);
	}
	
	
	static public String doubleToString (Double d, int digits) {
		String s = d == null ? "" : String.format(Locale.US, "%."+digits+"f", d);
		
		return s;
	}
	

}
