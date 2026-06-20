public class DeepSeek1 {
    static class Student{
        private String name;
        private int score;

        public Student(String name, int score){
            this.name=name;
            setScore(score);
        }

        public void setName(String name){
            this.name=name;
        }
        public void setScore(int score){
            if(score>=0 && score <=100){
                this.score=score;
            }else{
                System.out.println("error");
            }
        }

public String getName(){
            return name;
}
public int getScore(){

            return score;
}
    }

    public static void main(String[] args) {
        Student student1=new Student("Anna", 50);
        System.out.println(student1.getName());
        System.out.println(student1.getScore());
    }
}
