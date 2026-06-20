package independent_study;

import java.util.HashMap;
import java.util.Map;

public class TryCatchPractice {
    public static void main(String[] args) {


        Map<String, Integer> peoples = new HashMap<>();

        peoples.put("Anton", 35);
        peoples.put("Natalia", 33);

        peoples.get("Marya");
        try {
            System.out.println(peoples.get("Marya").toString().length());
        } catch (NullPointerException e){
            System.out.println("Пользовательне найден");
        }
        finally {
            System.out.println("Тест завершен");
        }
    }
}
