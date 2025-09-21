package payment;

public class Main {
    public static void main(String[] args) {
        // WebApp using Credit Card
        Platform webApp1 = new WebApp(new CreditCardPayment());
        webApp1.pay(100.0);

        // WebApp using PayPal
        Platform webApp2 = new WebApp(new PayPalPayment());
        webApp2.pay(200.0);

        // WhatsApp using Mobile Banking
        Platform whatsApp1 = new WhatsApp(new MobileBankingPayment());
        whatsApp1.pay(150.0);

        // WhatsApp using Credit Card
        Platform whatsApp2 = new WhatsApp(new CreditCardPayment());
        whatsApp2.pay(300.0);
    }
}

