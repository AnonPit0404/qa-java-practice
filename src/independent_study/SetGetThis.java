package independent_study;

public class SetGetThis {
    private String name;
    private int price;

    public String getName(){
        return name;
    }
    public int getPrice(){
        return price;
    }

    public void setName(String name){
        this.name=name;
    }
    public void setPrice(int price){
        this.price=price;
    }

    public static void main(String[] args) {
        SetGetThis polo = new SetGetThis();
        polo.setName("Adidas");
        polo.setPrice(5000);
        System.out.println(polo.getName());
        System.out.println(polo.getPrice());
    }

}
