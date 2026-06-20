public class Google1 {
    public static void main(String[] args) {


        int[] weigth = {5, 12, 28, 7, 40};
        for (int i = 0; i<weigth.length; i++ ){
            if(weigth[i]>25){
                System.out.println("слишком тяжело");
            }else{
                System.out.println("okey");
            }
        }
    }
}