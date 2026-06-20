import java.util.ArrayList;
import java.util.List;

public class Claude6 {

    public static void main(String[] args) {

        List<String> bugs = new ArrayList<>();

        bugs.add("minor");
        bugs.add("minor");
        bugs.add("major");

        for(String b:bugs){
            System.out.println(b);
        }
    }
}
