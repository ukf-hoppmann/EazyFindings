package de.hoppmann.testing;

import java.util.List;

import org.junit.jupiter.api.Test;

import de.hoppmann.gui.modelsAndData.browseViewData.ClinvarData;
import de.hoppmann.gui.modelsAndData.browseViewData.ExtractClinvarDataFromApi;

class TestClassTest {

	@Test
	void test() {
		
		
//		String chr = "1";
//		String start = "94463488";
//		String end = "94463488";
		
		String chr = "1";
		String start = "94473806";
		String end = "94473807";

		
		try {
			
			
			ExtractClinvarDataFromApi clinvarDataApi = new ExtractClinvarDataFromApi(chr, start, end);
			Boolean success= clinvarDataApi.fetch();
			
			if (success) {
				List<ClinvarData> data = clinvarDataApi.getClinvarDataList(); 
				data.stream().forEach(e -> {
					System.out.println(e.getVariant());
					System.out.println(e.getClinvarSignificance());
					System.out.println(e.getTraitNames());
					System.out.println(e.getMolecularConsequence());
					System.out.println(e.getLastEvaluated());
					System.out.println("###########");
				});
			} else {
				System.out.println(clinvarDataApi.getError());
			}
			
			
			
		} catch ( Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	
	






}




//Gson gson = new GsonBuilder().setPrettyPrinting().create();
//JsonElement je = JsonParser.parseString(response.body());
//String prettyJson = gson.toJson(je);

