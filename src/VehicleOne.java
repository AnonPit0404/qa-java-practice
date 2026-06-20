public class VehicleOne {

    public static class Vehicle {
        String brand;

        Vehicle(String brand) {
            this.brand = brand;
        }

        public void move() {
            System.out.println(brand + " is moving");
        }
    }
        public static class Car extends Vehicle{
int doors;
Car(String brands, int doors){
    super(brands);
    this.doors=doors;
}
public void honk(){
    System.out.println(brand + " says: beep!");
}
    }

    public static void main(String[] args) {
        Car car = new Car("bmw", 3);
        car.move();
        car.honk();
        System.out.println(car.doors);
    }




        }


