public class Student {
    private String name;
    private int grade;

    Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        if (grade <1 || grade > 10) {
            System.out.println("error");

        }else{
            this.grade = grade;
        }
    }

    public static void main(String[] args) {
        Student ivan = new Student("Ivan", 8);
        ivan.setGrade(7);
        System.out.println(ivan.getName());
        System.out.println(ivan.getGrade());
    }
}

