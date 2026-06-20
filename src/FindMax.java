public class FindMax {
    public static void findMax(int[] numbers){
        int max = numbers[0];
        for(int i = 0; i<numbers.length; i++){
            if(max<numbers[i]){
                max=numbers[i];
            }
        }
        System.out.println(max);
    }

    public static void main(String[] args) {
        int[] numbers = {1,4,2,4,56,3,1,23,645};
        findMax(numbers);
    }
}
