import java.io.File;
import java.util.Comparator;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.MariaDbConfigurations;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import de.hoppmann.handleOutput.SampleSheet.PrepareDragonSampleSheet;

public class CreateSampleSheetTest {
    
    @BeforeAll
    public static void setup() {
        MariaDbConfigurations.prepareConfigurations("hibernate/hibernateConfigDBMariaDbDiagnostic.cfg.xml");

    }


    @Test
    public void testCreateSampleSheet() {

        String path = "/Users/hoppmann/Documents/data/tmp/SampleSheet_template.csv";
        File templateFile = new File(path);
        assert(templateFile.exists());

        PrepareDragonSampleSheet prep = new PrepareDragonSampleSheet();
        String sampleSheet = prep.prepareSampleSheet(templateFile, "Run1");
        System.out.println(sampleSheet);
        assert(sampleSheet != null);

        // Save the sampleSheet to a file
        try {
            File outputFile = new File("/Users/hoppmann/Documents/data/tmp/SampleSheet_Run1.csv");
            java.nio.file.Files.write(outputFile.toPath(), sampleSheet.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            assert(outputFile.exists());
        } catch (Exception e) {
            e.printStackTrace();
            assert(false);
        }

    }


    @Test
    public void misc() {
        
        List<String> runNumberList = DbConnectionHolder.getInstance().getSeqManagerDB().getRunNumberList();
        System.out.println("Run number list:");
        System.out.println(runNumberList);
        runNumberList.sort(Comparator.naturalOrder());
        System.out.println("Sorted number list:");
        System.out.println(runNumberList);
    }


}
