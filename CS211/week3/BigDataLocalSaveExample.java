package CS211.week3;

import java.io.FileReader;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class BigDataLocalSaveExample {
    public static void main(String[] args) {
        try {
            // 读取本地文件
            JSONParser parser = new JSONParser();
            FileReader reader = new FileReader("src/CS211/week3/bitcoin_price.json"); // 相对路径(从src开始写）

            JSONObject jsonObject = (JSONObject) parser.parse(reader);

            // 解析 bpi
            JSONObject bpi = (JSONObject) jsonObject.get("bpi");

            JSONObject usd = (JSONObject) bpi.get("USD");
            double usdRate = ((Number) usd.get("rate_float")).doubleValue();
            //String a=(String) usd.get("description");

            JSONObject gbp = (JSONObject) bpi.get("GBP");
            double gbpRate = ((Number) gbp.get("rate_float")).doubleValue();

            JSONObject eur = (JSONObject) bpi.get("EUR");
            double eurRate = ((Number) eur.get("rate_float")).doubleValue();

            System.out.println("Bitcoin Price Index from local file:");
            System.out.println("USD: " + usdRate);
            System.out.println("GBP: " + gbpRate);
            System.out.println("EUR: " + eurRate);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}