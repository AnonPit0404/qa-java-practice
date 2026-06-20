package independent_study;

import javax.sound.sampled.Line;
import java.util.ArrayList;
import java.util.List;

public class ListPractice {

    public static void main(String[] args) {


        List<String> names = new ArrayList<>();
        names.add("Anton");
        names.add("Natalia");
        names.add("Marya");

        for (String name : names) {
            System.out.println(name);
        }
    }
}
