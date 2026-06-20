package independent_study;

public class InheritancePractice {
    public static void main(String[] args) {
        Dog dog = new Dog("rex");
        dog.eat();
        dog.bark();
    }

    public static class Animal {
        String name;

        Animal(String name) {
            this.name = name;
        }

        public void eat() {
            System.out.println(name + " is eating");
        }
    }

    public static class Dog extends Animal {
        Dog(String name) {
            super(name);
        }

        public void bark() {
            System.out.println(name + " says: woof!");
        }
    }
}
