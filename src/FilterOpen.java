public class FilterOpen {
    public static void filterOpen(String[] status){

        for(int i=0; i<status.length; i++){
            if(status[i].equals("open")){
                System.out.println(status[i]);
            }
        }

    }

    public static void main(String[] args) {
String[] status = {"open", "closed", "open"};
        filterOpen(status);
    }
}
