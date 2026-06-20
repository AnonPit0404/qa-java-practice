package independent_study;

import java.util.HashMap;
import java.util.Map;

public class MapPractice {

    public static void main(String[] args) {


        Map<String, String> students = new HashMap<>();

        students.put("Anton", "Jun");
        students.put("Ivan", "middle");
        students.put("Natalia", "jun");

        System.out.println(students.get("Anton"));
        System.out.println(students.containsKey("Anton"));

for(Map.Entry<String, String> entry: students.entrySet()){
    System.out.println(entry.getKey() + " - "+ entry.getValue());
}
    }
}
