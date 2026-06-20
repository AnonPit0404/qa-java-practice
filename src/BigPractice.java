

public class BigPractice {

    public static void main(String[] args) {
      checkAge(16);
        System.out.println(multiply(-0, 8));
    }

        static void checkAge(int age){
            if(age >= 18){
                System.out.println("доступ разрешен");
            } else{
                System.out.println("доступ заперщен");
            }
        }

        static int multiply( int a, int b){
        int result = (a*b);
        return result;
        }


    }

