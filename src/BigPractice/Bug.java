package BigPractice;

public class Bug {

    private String title;
    private String severity;

    public Bug(String title, String severity){
        this.title=title;
        this.severity=severity;
    }

    public String getTitle() {
        return title;
    }
    public String getSeverity() {
        return severity;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public void setSeverity(String severity){
        this.severity=severity;
    }
}
