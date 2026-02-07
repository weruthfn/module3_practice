import java.util.ArrayList;
import java.util.List;
public class Order {
    private List<Product> products = new ArrayList<>();
    private Payment payment;
    private Delivery delivery;
    public void addProduct(Product product) {
        products.add(product);
    }
    public double getTotal() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }
    public void setPayment(Payment payment) {
        this.payment = payment;
    }
    public void setDelivery(Delivery delivery) {
        this.delivery = delivery;
    }
    public void process() {
        if (payment != null) {
            payment.pay(getTotal());
        }
        if (delivery != null) {
            delivery.deliver(this);
        }
    }
}