package LessonsPractice;

public class Throw {
    static void checkAge(int num){
        if(num<0){
            throw new IllegalArgumentException("возраст отрицательный");
        }
    }

    public static void main(String[] args) {
        checkAge(-5);
    }
}
