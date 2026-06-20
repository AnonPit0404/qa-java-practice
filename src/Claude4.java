import java.util.HashMap;
import java.util.Map;

public class Claude4 {

    public static void main(String[] args) {

        Map<String, Integer> browsers = new HashMap<>();
        browsers.put("Safari", 3);
        browsers.put("Chrome", 5);
        browsers.put("Edge", 10);

        for(Map.Entry<String, Integer> entry : browsers.entrySet()){
            System.out.println(entry.getKey()+" "+entry.getValue());
        }

    }
}
