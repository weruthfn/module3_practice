public class Main {
    public static void main(String[] args) {
        Product phone = new Product("Телефон", 30000);
        Product phoneCase = new Product("Чехол", 1000);  // Изменили имя переменной

        Order order = new Order();
        order.addProduct(phone);
        order.addProduct(phoneCase);  // Используем новое имя

        order.setPayment(new CreditCardPayment());
        order.setDelivery(new CourierDelivery());

        Discount discount = new TenPercentDiscount();
        double total = discount.apply(order.getTotal());
        System.out.println("Итого со скидкой: $" + total);

        order.process();

        Notification notification = new EmailNotification();
        notification.send("Ваш заказ оформлен!");
    }
}