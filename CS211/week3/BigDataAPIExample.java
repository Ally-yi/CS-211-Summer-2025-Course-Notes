package CS211.week3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class BigDataAPIExample{
    // 拼接 URL
    private static final String firstPartURL = "https://v6.exchangerate-api.com/v6/";
    private static final String key = "32ac7308af8ef914b41bce54"; // 替换为你自己的 key
    private static final String thirdPartURL = "/latest/USD";
    private static final String theURL = firstPartURL + key + thirdPartURL;

    public static void main(String[] args) throws Exception {
        try {

            // 发起请求
            URL url = new URL(theURL);
            //从网址 url 打开连接，并读取返回的数据内容（通常是网页或 API 返回的 JSON），把它装进 BufferedReader 里，方便逐行读取。
            BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()));

            // 解析 JSON
            JSONParser jsonParser = new JSONParser();
            JSONObject myObject = (JSONObject) jsonParser.parse(br);

            // 读取 conversion_rates 部分
            JSONObject rates = (JSONObject) myObject.get("conversion_rates");

            // 提取几个示例汇率
            double eurRate = ((Number) rates.get("EUR")).doubleValue();
            double cnyRate = ((Number) rates.get("CNY")).doubleValue();
            double jpyRate = ((Number) rates.get("JPY")).doubleValue();

            System.out.println("Exchange Rates (Base: USD):");
            System.out.println("EUR: " + eurRate);
            System.out.println("CNY: " + cnyRate);
            System.out.println("JPY: " + jpyRate);

        } catch (Exception ex) {
            ex.printStackTrace();
            System.out.println("something wrong");
        }
    }
}