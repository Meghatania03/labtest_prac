package payment;

public class CreditCardPayment extends Payment {
    @Override
    public void makePayment(double amount) {
        System.out.println("Paid $" + amount + " using Credit Card.");
    }

    public void getTransaction(){
        System.out.println("Transaction successful");

    public void getPaymentDate(){
        System.out.println("Payment date is 25th of every month.");

    }
}

