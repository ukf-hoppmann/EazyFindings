package de.hoppmann.gui.controller.seqManager;

public class CheckVlaues {
	
	
	static protected String removeWhiteSpace (String string) {
		string = checkNull(string);
		string = string.replaceAll("\\s+", "");
		return string;
	}
	
	static protected String replaceNewLine (String string) {
		string = checkNull(string);
		string = string.replaceAll("\n", "<br>");
		return string;
	}
	
	static protected String addNewLine (String string) {
		string = checkNull(string);
		string = string.replaceAll("<br>", "\n");
		return string;
	}

	static protected String checkNull (String string){
		if (string == null) {
			return "";
		} else {
			return string;
		}
	}

	

}
