package BigPractice;

public class AutoTestCase extends TestCase{

    String framework;

    AutoTestCase(String title, String status, String framework){
        super(title,status);
        this.framework=framework;
    }
}
