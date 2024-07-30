package de.hoppmann.gui.modelsAndData.browseViewData;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import de.hoppmann.databases.DbConnectionHolder;

public class ExtractClinvarDataFromApi {
	
	
	
	
	private String chr;
	private String start;
	private String end;
	
//	private String apiKey = "e95251b0811ba6443344bf4b46680cc21207";
	private String apiKey;
	private String baseUrl = "https://eutils.ncbi.nlm.nih.gov/entrez/eutils/";
	private String database = "clinvar";
	private String returnMode = "json";
	
	private List<ClinvarData> clinvarDataList = new LinkedList<>();
	private List<String> idList = new LinkedList<String>();
	private String error;
	
	
	public ExtractClinvarDataFromApi(String chr, String start, String end) {
		this.chr = chr;
		this.start = start;
		this.end = end;
//		System.out.println(apiKey);
	}
	
	
	public Boolean fetch() throws IOException, InterruptedException, URISyntaxException {
		apiKey = DbConnectionHolder.getInstance().getConfigDB().getUser().getClinvarApiKey();
		Boolean success = loadIds();
		if (success) {
			JsonObject clinvarData = loadClinvarSummary(idList);
			parseData(clinvarData);
		}
		return success;
	}
	
	
	
	
	
	
	private Boolean parseData (JsonObject clinvarData) {
		
		if (!clinvarData.has("result")) {return false;}
		
		for (var entry : clinvarData.get("result").getAsJsonObject().entrySet()) {
			if (entry.getKey().startsWith("uids")) {continue;}
			ClinvarData parsedData = new ClinvarData();
			
			var curData = entry.getValue().getAsJsonObject();
			
			parsedData.setVariant(curData.get("title").getAsString());
			parsedData.setClinvarSignificance(curData.get("germline_classification").getAsJsonObject().get("description").getAsString());
			
			
			var traitSet = curData.get("germline_classification").getAsJsonObject().get("trait_set").getAsJsonArray();
			for (var trait : traitSet) {
				var traitName = trait.getAsJsonObject().get("trait_name").getAsString();
				parsedData.addToTraitNames(traitName);
				
				
			}
			var lastEval = curData.get("germline_classification").getAsJsonObject().get("last_evaluated").getAsString();
			parsedData.setLastEvaluated(lastEval);
			
			var molConsequenceList = curData.get("molecular_consequence_list").getAsJsonArray();
			for (var consequence : molConsequenceList) {
				parsedData.addToMolecularConsequence(consequence.getAsString());
			}
			
			clinvarDataList.add(parsedData);
		}
		return true;
		
	}
	


	
	
	
	
	private JsonObject loadClinvarSummary(List<String> idList) throws URISyntaxException, IOException, InterruptedException {
		var summaryAddition = "esummary.fcgi";
		var summaryUrl = baseUrl + "/" + summaryAddition + "?db=" + database;
		summaryUrl += "&id=" + String.join(",", idList);
		summaryUrl += "&api_key=" + apiKey;
		summaryUrl  += "&retmode=" + returnMode;
//		System.out.println(summaryUrl);
		
		HttpRequest request = HttpRequest.newBuilder()
				.uri(new URI(summaryUrl))
				.GET()
				.build();
		HttpClient client = HttpClient.newBuilder().build();
		HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
		var resJson = new Gson().fromJson(response.body(), JsonObject.class);
		
		return resJson;
	}






	private Boolean loadIds() throws IOException, InterruptedException, URISyntaxException {
		String searchAddition = "esearch.fcgi";
		String searchTerm = chr + "[chr]" + "+AND+"	+ start + ":" + end + "[chrpos37]";
		
		String url = baseUrl + "/" + searchAddition + "?db=" + database;
		url += "&term=" + searchTerm;
		url += "&api_key=" + apiKey;
		url += "&retmode=" + returnMode;
		
		HttpRequest request = null;
		request = HttpRequest.newBuilder()
				.uri(new URI(url))
				.GET()
				.build();
		
//		System.out.println(url);
		HttpClient client = HttpClient.newBuilder().build();
		HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
		
		JsonObject resJson = new Gson().fromJson(response.body(), JsonObject.class);
		if (resJson.has("error")) {
			
			error = resJson.get("error").getAsString();
			return false;
		}
		
		var idListResult = resJson.get("esearchresult").getAsJsonObject().get("idlist").getAsJsonArray().asList();
		idList = idListResult.stream().map(e -> e.getAsString()).collect(Collectors.toList());
		
		return true;
	}







	public List<ClinvarData> getClinvarDataList() {
		return clinvarDataList;
	}


	public String getError() {
		return error;
	}

	
	
	
	
	
}

