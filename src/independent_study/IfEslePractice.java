package independent_study;

public class IfEslePractice {
    public static void main(String[] args) {
        int temperature = 20;
        if (temperature > 30) {
            System.out.println("Жарко");
        } else if (temperature < 30 && temperature > 15) {
            System.out.println("Комфортно");
        } else if(temperature < 15) {
            System.out.println("Холодно");
        }
    }
}