interface Payment {
    void pay(double amount);
}
class CreditCardPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Оплата картой: $" + amount);
    }
}
class PayPalPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Оплата PayPal: $" + amount);
    }
}