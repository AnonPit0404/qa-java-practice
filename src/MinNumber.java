public class MinNumber {

    public static int minNumber(int[] num){
        int min = num[0];
        for(int i=0; i<num.length; i++){
            if(min>num[i]){
                min=num[i];
            }
        }
        return min;
    }

    public static void main(String[] args) {
        int[] num={3,4,7,2,1};
        System.out.println(minNumber(num));
    }
}
