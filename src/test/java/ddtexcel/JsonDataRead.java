package ddtexcel;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileReader;
import java.io.IOException;

public class JsonDataRead {
    public static void main(String[] args) throws IOException, ParseException {
        JSONParser jp = new JSONParser();
        FileReader fr =new FileReader("./src/test/resources/common.json");
        Object javob= jp.parse(fr);
        JSONObject jsob= (JSONObject)javob;
        String bw = (String) jsob.get("browser");
        String url = (String) jsob.get("url");
        String un = (String) jsob.get("username");
        String pw = (String) jsob.get("password");
        System.out.println("bw:"+bw+" url:"+url+" un:"+un+" pw:"+pw);

    }
}
