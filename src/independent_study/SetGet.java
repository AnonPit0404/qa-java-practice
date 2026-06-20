package independent_study;

public class SetGet {

    private String owner;
    private double balance;

    SetGet(String owner, double balance){
        this.owner=owner;
        this.balance=balance;
    }

    public String getOwner(){
        return owner;
    }
    public double getBalance(){
        return balance;
    }

    public void deposit(double amount) {
        if (amount<=0){
            System.out.println("error");
        }else{
            this.balance=balance + amount;
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println("error");
        } else {
            balance = balance - amount;
        }
    }
        public String getInfo(){
        return ("Owner: " +getOwner() + ", Balance: "+getBalance());

        }

    public static void main(String[] args) {
        SetGet check=new SetGet("Иван", 500);
        check.deposit(100);
        check.withdraw(200);

            System.out.println(check.getInfo());

    }
    }

