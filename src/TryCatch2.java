import java.util.ArrayList;
import java.util.List;

public class TryCatch2 {
    public static void main(String[] args) {
        List<String> nums = new ArrayList<>();
        nums.add("10");
        nums.add("25");
        nums.add("abc");
        nums.add("40");

        for(String n:nums){

            try{
                Integer.parseInt(n);
                    System.out.println(n);
                }
            catch(NumberFormatException e){
                System.out.println("Не число " + n);
            }
            finally {
                System.out.println("Тест пройден");
            }
        }

    }
}
