package independent_study;

public class InterfacePractice {

    public static void main(String[] args) {
        Product product = new Product("phone", 1000);
        product.describe();
        System.out.println(product.describe());
    }
}



    interface Describable{
        String describe();
    }

    class Product implements Describable {
        private String name;
        private int price;

        Product(String name, int price){
            this.name=name;
            this.price=price;
    }
        public String describe() {
            return ("name: " + name + ", price: " + price);
        }



    }

