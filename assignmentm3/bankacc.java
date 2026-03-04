package assignmentm3;
class BankAccount {
    int accountNumber;
    double balance;
    void deposit(double amt) {
        balance += amt;
    }
    void withdraw(double amt) {
        if(balance >= amt) {
            balance -= amt;
            System.out.println("Withdrawn:"+amt);
        }else{
            System.out.println("Insufficient balance!");
        }
    }
}
public class bankacc {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        acc.deposit(15000);
        acc.withdraw(6000);
        System.out.println("Balance: " + acc.balance);
    }
}


