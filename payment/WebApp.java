package payment;

public class WebApp extends Platform {
    public WebApp(Payment payment) {
        super(payment);
    }

    @Override
    public void pay(double amount) {
        System.out.print("WebApp: ");
        payment.makePayment(amount);
    }
}

