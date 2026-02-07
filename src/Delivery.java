
interface Delivery {
    void deliver(Order order);
}
class CourierDelivery implements Delivery {
    @Override
    public void deliver(Order order) {
        System.out.println("Доставка курьером");
    }
}
class PickupDelivery implements Delivery {
    @Override
    public void deliver(Order order) {
        System.out.println("Самовывоз из магазина");
    }
}