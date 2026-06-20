public class Product {

    private String name;
    private double price;

    Product (String name, double price){
        this.name=name;
        this.price=price;
    }

    public String getName(){
        return name;
    }
    public double getPrice(){
        return price;
    }

    public void setPrice(double price){
if(price<0) {
    System.out.println("Error");
}else{
        this.price = price;
    }
}

    public static void main(String[] args) {
        Product polo=new Product("Adidas", 1000);
           polo.setPrice(1500);
        System.out.println(polo.getName());
        System.out.println(polo.getPrice());
        }
    }


