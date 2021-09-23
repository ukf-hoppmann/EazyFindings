package de.hoppmann.generalOprations;

import java.util.function.UnaryOperator;
import java.util.regex.Pattern;

import javafx.scene.control.TextFormatter;

public class PrepareFieldChecks {

	
	public static TextFormatter<String> createDoubleFormatter() {
		Pattern doublePattern = Pattern.compile("\\d*|\\d+\\.\\d*");
		return new TextFormatter<String>((UnaryOperator<TextFormatter.Change>) change -> {
		    return doublePattern.matcher(change.getControlNewText()).matches() ? change : null;
		});
	}
	
	
	public static  TextFormatter<String> createIntFormatter () {
		Pattern intPattern = Pattern.compile("\\d*");
		return new TextFormatter<String>((UnaryOperator<TextFormatter.Change>) change -> {
		    return intPattern.matcher(change.getControlNewText()).matches() ? change : null;
		});
		
	}

	
	
}
