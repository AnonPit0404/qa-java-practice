package independent_study;

public class ArrayPractice {

    public static void main(String[] args) {
        int[] numbers = {1,2,3,4,5};
        int max = numbers[0];
        for(int i=0; i<numbers.length; i++){
            if(max<numbers[i]){
                max=numbers[i];
            }
        }
        System.out.println(max);
    }
}

