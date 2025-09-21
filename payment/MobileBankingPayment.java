package payment;

public class MobileBankingPayment extends Payment {
    @Override
    public void makePayment(double amount) {
        System.out.println("Paid $" + amount + " using Mobile Banking.");
    }
}

