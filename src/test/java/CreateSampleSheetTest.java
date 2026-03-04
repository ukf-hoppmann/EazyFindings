import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.MariaDbConfigurations;
import de.hoppmann.handleOutput.SampleSheet.PrepareDragonSampleSheet;

public class CreateSampleSheetTest {
    
    @BeforeAll
    public static void setup() {
        MariaDbConfigurations.prepareConfigurations("hibernate/hibernateConfigDBMariaDbDiagnostic.cfg.xml");

    }


    @Test
    public void testCreateSampleSheet() {

        String path = "/Users/hoppmann/Documents/data/tmp/SampleSheet.template";
        File templateFile = new File(path);
        assert(templateFile.exists());

        PrepareDragonSampleSheet prep = new PrepareDragonSampleSheet();
        String sampleSheet = prep.prepareSampleSheet(templateFile, "1");
        System.out.println(sampleSheet);
        assert(sampleSheet != null);



    }


}
