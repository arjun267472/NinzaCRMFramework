package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropFileUtility {
    public String toReadPropFile(String key) throws IOException {
        FileInputStream fil = new FileInputStream("./src/test/resources/commondata.properties.txt");
        Properties prop = new Properties();
        prop.load(fil);
        String value = prop.getProperty(key);
        return value;
    }
}
