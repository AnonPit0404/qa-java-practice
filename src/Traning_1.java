public class Traning_1{
    private String nameStudent;
    private int ageStudent;

    public Traning_1(String sName, int sAge){
        nameStudent = sName;
        ageStudent = sAge;
    }
      public void setNameStudent(String newSName,int newSAge){
          nameStudent = newSName;
          ageStudent = newSAge;
        }
public static void main (String[] args){
Traning_1 studentNumberOne = new Traning_1("Vasek", 47);
System.out.println(studentNumberOne.nameStudent+"\n"+studentNumberOne.ageStudent);
studentNumberOne.setNameStudent("ILoveMaryaIvanovnaAnasha",123);
   System.out.println(studentNumberOne.nameStudent + "\n" + studentNumberOne.ageStudent);
    }
}