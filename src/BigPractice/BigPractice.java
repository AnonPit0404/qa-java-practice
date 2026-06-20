package BigPractice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BigPractice {

        public static void main(String[] args) {
            checkAge(16);
            System.out.println(multiply(-0, 8));

            Bug bugOne = new Bug("ошибка чтения", "major");
            Bug bugTwo = new Bug("ошибка записи", "minor");
            System.out.println(bugOne.getTitle()+" "+bugOne.getSeverity());
            System.out.println(bugTwo.getTitle()+" "+bugTwo.getSeverity());

            AutoTestCase autoTestCase = new AutoTestCase("error write", "major", "rules one");
            System.out.println(autoTestCase.title + ", " + autoTestCase.status + ", " + autoTestCase.framework);

            List<String> testCases = new ArrayList<>();
            testCases.add("testOne");
            testCases.add("testTwo");
            testCases.add("testThree");
            for(String tC : testCases){
                System.out.println(tC);
            }

            Map<String, String> testsCases= new HashMap<>();
            testsCases.put("oneTest", "open");
            testsCases.put("twoTest", "open");
            testsCases.put("threeTest", "close");
            for(Map.Entry<String, String> entry : testsCases.entrySet()){
                System.out.println(entry.getKey()+" "+entry.getValue());
            }

            parseStatus("200");
            parseStatus("error");



        }

        static void checkAge(int age){
            if(age >= 18){
                System.out.println("доступ разрешен");
            } else{
                System.out.println("доступ заперщен");
            }
        }

        static int multiply( int a, int b){
            int result = (a*b);
            return result;
        }

        static void parseStatus(String num){
            try{
                int number = Integer.parseInt(num);
            } catch(NumberFormatException e){
                System.out.println("this is not number");
            } finally {
                System.out.println("test it's ok");
            }
        }
        }




