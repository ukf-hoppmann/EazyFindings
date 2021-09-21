package de.hoppmann.generalOprations;

public class CheckValues {
	
	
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
	

}
