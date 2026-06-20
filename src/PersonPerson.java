public class PersonPerson {
    public static class Person{
        String name;
        Person(String name){
            this.name=name;
        }
        public void introduce(){
            System.out.println("Hi, I am " + name);
        }
    }

    public static class Employee extends Person{
        String company;
        Employee(String name, String company){
            super(name);
            this.company=company;
        }
        public void work(){
            System.out.println(name + " is working at " + company);
        }
    }

    public static void main(String[] args) {
        Employee person = new Employee("Anton", "Yandex");
        person.introduce();
        person.work();
    }
}
