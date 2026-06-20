package LessonsPractice;



class Variables {
    String name;
    int age;
    boolean working;

public void iWorking(){
    if(working){
        System.out.println("in work");
    }else{
        System.out.println("don't work");
    }

}
public void iAge(){
    if(age >30){
        System.out.println("опытный");
    }else{
        System.out.println("jun");
    }
}

}
class Main {
    public static void main(String[] args) {
        Variables person1 = new Variables();
        person1.name = "pit";
        person1.age = 35;
        person1.working = false;
        System.out.println(person1.name + "\n" + person1.age + "\n");
        person1.iWorking();
        person1.iAge();
    }
}
