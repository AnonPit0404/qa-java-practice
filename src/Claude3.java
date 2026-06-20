import java.util.ArrayList;
import java.util.List;

public class Claude3 {
    interface Chargeable{
        public void charge();
    }

    static class Phone implements Chargeable{
        @Override
        public void charge() {
            System.out.println("зарядка");
        }
    }
    static class Laptop implements Chargeable{
        @Override
        public void charge() {
            System.out.println("зарядка");
        }
    }

    public static void main(String[] args) {
        List<Chargeable> names=new ArrayList<>();
        names.add(new Phone());
        names.add(new Laptop());
        for(int i=0; i<names.size(); i++){
            names.get(i).charge();

        }
    }
}
