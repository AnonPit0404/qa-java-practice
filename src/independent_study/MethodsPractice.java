package independent_study;

public class MethodsPractice {



    public static int max(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static boolean isEven(int n) {
        if (n % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

public static int minNumbers(int x, int y, int z){
        int min = x;
        if(min>y){
            min = y;
        }
        if(min>z){
                min=z;
        }
        return min;
    }


    public static void main(String[] args) {
        int result = max(10, 5);
        System.out.println(result);
        boolean even = isEven(4);
        System.out.println(even);
        int numbers=minNumbers(10,5,3);
        System.out.println(numbers);
    }
}


