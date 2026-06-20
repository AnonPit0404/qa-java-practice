package independent_study;

public class ForWhilePractice {

    public static void main(String[] args) {
        for(int i=1; i<=10; i++){
            if(i%2 == 0) {
                System.out.println(i);
            }
        }
        int a = 0;
        while(a<5){
            System.out.println("Yes 5 > " + a);
            a++;
        }

    }
}
