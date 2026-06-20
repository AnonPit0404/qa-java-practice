public class Car {
    String brand;
    int horsepower;
    String color;

    Car(String newBrand, int newHorsepower, String newColor) {
        brand = newBrand;
        horsepower = newHorsepower;
        color = newColor;
    }
    void checkHorsepower() {
        if (horsepower > 150) {
            System.out.println("This is super sportcar!");
        } else {
            System.out.println("This is city car)");
        }
    }
    public static void main(String[] args) {
        Car bmw = new Car("BMW", 200, "Black");
        Car audi = new Car("Audi", 130, "белая");
        System.out.println("первая машина: " + bmw.brand + ", мощностью: " + bmw.horsepower + ", цветом: " + bmw.color + "!");
        bmw.checkHorsepower();
        System.out.println("вторая машина " + audi.brand + ", мощностью: " + audi.horsepower + ", цветом: " + audi.color + "!");
        audi.checkHorsepower();
    }
}