package payment;

public class WhatsApp extends Platform {
    public WhatsApp(Payment payment) {
        super(payment);
    }

    @Override
    public void pay(double amount) {
        System.out.print("WhatsApp: ");
        payment.makePayment(amount);
    }
}
