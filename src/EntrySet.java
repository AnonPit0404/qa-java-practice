import java.util.*;

public class EntrySet {
    public static void main(String[] args) {
    Map<String, Integer> browsers=new HashMap<>();
    browsers.put("Safari", 5);
    browsers.put("Chrome", 5);
    browsers.put("Edge", 10);
    for(Map.Entry<String, Integer> e: browsers.entrySet()){
        System.out.println(e.getKey()+" " + e.getValue());
        }
    }
}
