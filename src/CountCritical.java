public class CountCritical {
    public static void countCritical(int[] severity){
int count = 0;
for(int i=0; i<severity.length; i++){
    if(severity[i]==1){
        count++;
    }
}
        System.out.println(count);
    }

    public static void main(String[] args) {
        int[] severity = {1,2,1,3,2,1,3,1};
        countCritical(severity);
    }
}
