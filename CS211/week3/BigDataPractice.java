package CS211.week3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.JSONArray;

public class BigDataPractice {
    private static final String theURL ="https://earthquake.usgs.gov/earthquakes/feed/v1.0/summary/all_hour.geojson";

    public static void main(String[] args) throws Exception{
        try{
            URL url = new URL(theURL);
            BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()));

            JSONParser jsonParser = new JSONParser();
            JSONObject myObject = (JSONObject) jsonParser.parse(br);

            JSONArray features = (JSONArray)myObject.get("features");
            System.out.println("Total EQs: "+features.size());

//features 是一个 JSONArray，代表 JSON 数据里 "features" 这个数组，里面每个元素就是一个地震记录（JSON 对象）。
//for (Object obj : features) 意思是：依次从 features 里取出每一个元素，赋值给 obj。这样就能遍历 features 中的所有地震记录。
//JSONObject feature = (JSONObject) obj;
//是把 obj（它本质是 Object 类型）强制转换为 JSONObject，因为我们知道每个元素本质是一个 JSON 对象，里面包含地震的具体信息。

            int i=1;
            for(Object obj: features){
                JSONObject feature=(JSONObject) obj;
                JSONObject properties=(JSONObject) feature.get("properties");

                String place=(String) properties.get("place");
                Number mag=(Number) properties.get("mag");
                String detail=(String) properties.get("detail");

                System.out.println(i+". "+place+", "+mag+", "+detail);
                i++;
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            System.out.println("something wrong");
        }
    }
}
