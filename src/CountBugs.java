public class CountBugs {
    public static void countBugs(String[] statuses){
        int count=0;
        for(int i=0; i<statuses.length; i++){
            if(statuses[i].equals("open")){
                count++;
            }
        }
        System.out.println(count);
    }

    public static void main(String[] args) {
String[] statuses = {"open", "open", "closed", "open", "blocked", "closed"};
countBugs(statuses);
    }
}
