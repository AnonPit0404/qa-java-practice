package LessonsPractice;

public class JustFor {

    public void iNums(){
        int[] nums= {1,2,3,4,5,6,7,8,9,10};
        for(int i=0; i< nums.length; i++){
            System.out.println(nums[i]);
        }

    }
}
class Main2{
    public static void main(String[] args) {
JustFor numbers=new JustFor();
numbers.iNums();
    }

}