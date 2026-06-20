public class Google2 {
    public static void main(String[] args) {
        Car2 car1 = new Car2("audi", 100);
        Bicycle bicycle1 = new Bicycle(true);
      car1.move();
        System.out.println(car1.brand +" "+ car1.speed);
        System.out.println(bicycle1.hasBell);

    }
}
    class Transport{
        int speed;
        String brand;
        Transport(String brand, int speed){
            this.brand=brand;
            this.speed=speed;
        }
        Transport(){
        }
        public void move(){
            System.out.println("Транспорт едет");
        }
    }

    class Car2 extends Transport{
        int doorsCount;
        Car2(String brand, int speed){
           super(brand, speed);
        }
    }
    class Bicycle extends Transport{
        boolean hasBell;
        Bicycle(boolean hasBell){
            this.hasBell=hasBell;
        }
    }



