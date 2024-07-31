package de.hoppmann.testing;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandler;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class TestClass {

	private String chr;
	private String start;
	private String end;
	
	private String apiKey = "e95251b0811ba6443344bf4b46680cc21207";
	private String baseUrl = "https://eutils.ncbi.nlm.nih.gov/entrez/eutils/";
	private String database = "clinvar";
	private String returnMode = "json";

	
	
	
	
	public native void helloRust();
	
	
	
	
	
	public TestClass() throws IOException, InterruptedException, URISyntaxException {
		
		
		
	
	}
	
	
	
	
	
	
	
	
}
