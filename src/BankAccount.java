
public class BankAccount {

    double balance;
    String owner_name;

    void deposit(int amount) {
        balance = balance + amount;
    }

    double withdraw(int amount) {

        if (balance == 0 || balance < amount) {
            return -1.0;
        } else {
            balance = balance - amount;
            return balance;
        }
    }


    public static void main(String[] args) {

        BankAccount b = new BankAccount();
         b.deposit(500);

          double  res = b.withdraw(1000);

             if(res == -1) {
                 System.out.print("ur balance is less than u withdraw try with less amount");
             }
             else {
                 System.out.print("ur withdrawal is successfull ur current balance is" + res);
             }
    }
}











