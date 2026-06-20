package LessonsPractice;

public class TryCatch {

    public static void main(String[] args) {
        int[] nums= {1,3,5};
parsNumber("abc");
try{
    System.out.println( nums[5]);
    }
catch(ArrayIndexOutOfBoundsException  e){
    System.out.println("Индекс массива не найден");
}
catch(ArithmeticException e){
    System.out.println("деление на ноль");
}
finally {
    System.out.println("finally отработал");
}
}
static void  parsNumber(String text){

        try{
            System.out.println(Integer.parseInt(text));
        }
        catch (NumberFormatException e){
            System.out.println("число не строка");
        }
}
}
