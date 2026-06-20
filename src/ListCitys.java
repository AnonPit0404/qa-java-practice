import java.util.ArrayList;
import java.util.List;

public class ListCitys {

    public static void main(String[] args) {

        List<String> citys = new ArrayList<>();
        citys.add("Moscow");
        citys.add("Hanoi");
        citys.add("London");
        citys.add("Baltim");

        for (String city : citys) {
            System.out.println(city);
        }

        System.out.println(citys.get(1));
        System.out.println(citys.size());
        System.out.println(citys.indexOf("London"));

        citys.remove("Hanoi");
        citys.remove(2);
        System.out.println(citys.contains("Baltim"));
        for (String city : citys) {
            System.out.println(city);
        }
        printAll(citys);
        printAll(getCitys());
    }

    static void printAll(List<String> items) {
        for (String item : items) {
            System.out.println(item);
        }
    }

         static List<String> getCitys() {
             List<String> getCitys = new ArrayList<>();
             getCitys.add("Hanoi");
             getCitys.add("Hochimin");
             return getCitys;


         }
     }



