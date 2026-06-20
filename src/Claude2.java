public class Claude2 {

    interface Swimmable{
        public void swim();
    }
    interface Flyable{
        public void fly();
    }

    static class Dog implements Swimmable{
        public void swim(){
            System.out.println("dog swimming");
        }
    }
    static class Duck implements Swimmable, Flyable{
        public void swim(){
            System.out.println("duck swimming");
        }
        public void fly(){
            System.out.println("duck flying");
        }
    }

    public static void main(String[] args) {
        Swimmable dog1=new Dog();
        Duck duck1=new Duck();
        dog1.swim();
        duck1.swim();
        duck1.fly();
    }
}
