package shopOnl;


import java.util.ArrayList;
import java.util.List;

public class Order {
    private String customerName;
    private List<Product> items = new ArrayList<>();
    private PaymentMethod payment;

    public Order(String customerName, PaymentMethod payment) {
        this.customerName = customerName;
        this.payment = payment;
    }

    public void addProduct(Product p) {
        items.add(p);
    }

    public double getTotalAmount() {
        double total = 0;
        for (Product p : items) {
            total += p.getPrice();
        }
        return total;
    }

    public void showOrderDetails() {
        System.out.println("=== Đơn hàng của " + customerName + " ===");
        for (Product p : items) {
            System.out.println(" - " + p);
        }
        System.out.println("Tổng tiền: " + getTotalAmount() + "đ\n");
    }

    public void checkout() {
        double total = getTotalAmount();
        payment.pay(total, customerName);
    }
}
