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

	
	
	public TestClass(String chr, String start, String end) throws IOException, InterruptedException, URISyntaxException {
		
		this.chr = chr;
		this.start = start;
		this.end = end;
		apiTest();
		
		
		
	
	}
	
	
	
	public void printMethod() {
		System.out.println("HI THere");
	}
	
	
	
	private void apiTest() throws IOException, InterruptedException, URISyntaxException {
		
		String searchAddition = "esearch.fcgi";

		String searchTerm = chr + "[chr]" + "+AND+" 
					+ start + ":" + end + "[chrpos37]";
		
		
		String url = baseUrl + "/" + searchAddition + "?db=" + database;
		url += "&term=" + searchTerm;
		url += "&api_key=" + apiKey;
		url += "&retmode=" + returnMode;
		
//		System.out.println(url);
		
		HttpRequest request = null;
			request = HttpRequest.newBuilder()
					.uri(new URI(url))
					.GET()
					.build();
//			System.out.println(request);
			
			HttpClient client = HttpClient.newBuilder().build();
			HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
			
			JsonObject resJson = new Gson().fromJson(response.body(), JsonObject.class);
			
			var idList = resJson.get("esearchresult").getAsJsonObject().get("idlist").getAsJsonArray().asList();
			List<String> idStringList = idList.stream().map(e -> e.getAsString()).collect(Collectors.toList());
			
			var summaryAddition = "esummary.fcgi";
			var summaryUrl = baseUrl + "/" + summaryAddition + "?db=" + database;
			summaryUrl += "&id=" + String.join(",", idStringList);
			summaryUrl += "&api_key=" + apiKey;
			summaryUrl  += "&retmode=" + returnMode;
			
			System.out.println(summaryUrl);
			
			
			request = HttpRequest.newBuilder()
					.uri(new URI(summaryUrl))
					.GET()
					.build();
			client = HttpClient.newBuilder().build();
			response = client.send(request, BodyHandlers.ofString());
			resJson = new Gson().fromJson(response.body(), JsonObject.class);
			
			
//			System.out.println(resJson.get("result").getAsJsonObject().entrySet());
			
			for (var entry : resJson.get("result").getAsJsonObject().entrySet()) {
				if (entry.getKey().startsWith("uids")) {continue;}
				
				var blub = entry.getValue().getAsJsonObject().get("title").getAsString();
				System.out.println(blub);
				break;
			}
			
			
//			for (var uid : resJson.get("result").getAsJsonObject().get("uids").getAsJsonArray()) {
//				
//				System.out.println(uid.getAsString());
//				System.out.println(resJson.get("result").getAsJsonObject().get(uid.getAsString()).getAsJsonObject());
//				
//			}
			
			
	}
	
	
	
		
	
	
	private void extractData() {
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	private void someTest() {
		
	
		
//		System.out.println(Screen.getScreens());
//		System.out.println(Screen.getPrimary());
//		System.out.println(Screen.getScreens().contains(Screen.getPrimary()));

		
		
//		MariaDbConfigurations.prepareConfigurations("hibernate/hibernateConfigDBMariaDbDiagnostic.cfg.xml");
//		MariaDbConfigurations.prepareConfigurations("hibernate/hibernateConfigSqlServerDiagnostic.cfg.xml");
		
		
//		String gene = "HPS1%";
//		List<String> geneList = new LinkedList<>();
//		geneList.add(gene);
//		VariantDB varDB = DbConnectionHolder.getInstance().getVariantsDB();
//		
//		System.out.println(varDB.getPatientByGeneList(geneList));
		
		
		
		
		
		
//		String JDBC_DRIVER = "org.mariadb.jdbc.Driver";
//		String DB_URL = "jdbc:mariadb://localhost:3306/";
//		String USER = "root";
//		String PASS = "6enetiX";
//		
//		Connection con = null;
//		
//		try {
//			Class.forName(JDBC_DRIVER);
//			con = DriverManager.getConnection(DB_URL, USER, PASS);
//			DatabaseMetaData metaData = con.getMetaData();
//			Statement st = con.createStatement();
//			String query = "SHOW DATABASES LIKE \'eazy%\'";
//			ResultSet res = st.executeQuery(query);
//			
//			while (res.next()) {
//				System.out.println(res.getString(1));
//			}
//			
//		} catch (ClassNotFoundException | SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		
//		
	}
	
	
	
	
	
	
	
	
}
