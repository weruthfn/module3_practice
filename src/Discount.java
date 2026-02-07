public interface Discount {
    double apply(double price);
}
class TenPercentDiscount implements Discount {
    @Override
    public double apply(double price) {
        return price * 0.9;
    }
}
class FixedDiscount implements Discount {
    @Override
    public double apply(double price) {
        return Math.max(0, price - 500);
    }
}