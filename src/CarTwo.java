public class CarTwo {

    private String brand;
    private int speed;
    CarTwo(String brand, int speed){
        this.brand=brand;
        this.speed=speed;
    }

    public String getBrand(){
        return brand;
    }
    public int getSpeed(){
        return speed;
    }

    public void setSpeed(int speed) {
        if(speed<0) {
            System.out.println("Error");
        }else {
            this.speed = speed;
        }
    }

    public static void main(String[] args) {
        CarTwo carBlack = new CarTwo("Audi", 100);
        carBlack.setSpeed(120);
        System.out.println(carBlack.getBrand());
        System.out.println(carBlack.getSpeed());
    }
}
