import java.util.ArrayList;
import java.util.List;

public class ListAuto {

    public static void main(String[] args) {

        List<String> cars = new ArrayList<>();
        cars.add("vaz");
        cars.add("ford");
        for(String car:cars){
            System.out.println(car);
        }
    }
}
