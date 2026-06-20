import java.util.ArrayList;
import java.util.List;

public class ListNames{
    public static void main(String [] args){
        List<String> names = new ArrayList<>();
        names.add("Anna");
        names.add("Boris");
        names.add("Oleg");
        names.remove(1);
        for(int i=0; i<names.size(); i++){
            System.out.println(names.get(i));
        }
        System.out.println(names.contains("Boris"));
    }
}