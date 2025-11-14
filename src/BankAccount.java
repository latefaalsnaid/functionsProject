public  class BankAccount extends Person {
    String accountNumber;
    double balance;

    public BankAccount(String AccountNumber, String name, int age, int nationalid) {
        super(name, age, nationalid);
        accountNumber = AccountNumber;
        balance = 0.0;
    }

    public void deposite(double amount) {
        balance = balance + amount;
    }

    public void withdraw(double amount) {
        if (balance >= amount) {
            balance = balance - amount;
        }
        else{
            System.out.println("the amount not enough");
        }
    }

    public double getBalance() {
        return (balance);
    }

    @Override
    public void displayInfo() {
        System.out.println(balance +"  "+ accountNumber);
    }

    public double withdrow(double amount, double fee) {
        double discount = amount + (balance * fee);
        double totalBalance = balance - discount;
        return totalBalance;

    }
}
