package payment;

public abstract class Platform {
    protected Payment payment;

    public Platform(Payment payment) {
        this.payment = payment;
    }

    public abstract void pay(double amount);
}
