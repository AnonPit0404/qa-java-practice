import static java.awt.SystemColor.text;

public class Claude5 {

   static String text = "abc";




    public static void main(String[] args) {
        try{
            int num=Integer.parseInt(text);
            System.out.println(num+1);
        }
        catch(NumberFormatException e){
            System.out.println("No number"+ e.getMessage());
        }
    }

}
