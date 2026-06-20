public class Claude1 {
    static class Person{
        private String name;
        private int age;

        public void setName(String name){
           this.name=name;

            }


        public void setAge(int age) {
            if (age < 0) {
                System.out.println("error");
            } else {
                this.age = age;
            }
        }
        public String getName(){
            return name;
        }
        public int getAge(){
            return age;
        }
    }

    public static void main(String[] args) {
        Person person1 = new Person();
            person1.setName("Anton");
            person1.setAge(-5);
        System.out.println(person1.getName());
        System.out.println(person1.getAge());

    }
}
