public class Cat {
    int catAge = 3;
    int humanAge = catAge * 7;
    String name ;
    String name2 = "onachki";
    String colour ;

public static void main(String[] args) {
    Cat bars = new Cat();
    Cat karl = new Cat();
    System.out.println("Твоему коту " + bars.humanAge + " в пересчете на человесекие" + "\n" + bars.name);
    System.out.println("\n cat number two зовут " + karl.name2 + "\n and he " + karl.colour);
}
}



