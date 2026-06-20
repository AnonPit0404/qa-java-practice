package independent_study;

public class EncapsulationPractice {
    private String name;
    private int price;

    public String getName() {
        return name;
    }
    public int getPrice(){
        return price;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setPrice(int price){
        if (price < 0) {
            System.out.println("Ошибка");
        }else {
            this.price = price;
        }
    }

    public static void main(String[] args) {
        EncapsulationPractice boots = new EncapsulationPractice();
        boots.setName("nike");
        boots.setPrice(500);
        System.out.println(boots.getName());
        System.out.println(boots.getPrice());
    }
}
