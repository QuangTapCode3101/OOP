package shopOnl;


public class Main {
    public static void main(String[] args) {
        // Tạo danh sách sản phẩm
        Product p1 = new ElectronicProduct("E01", "iPhone 15", 25000000, "123456789", 12);
        Product p2 = new FoodProduct("F01", "Bánh quy", 50000, "10/12/2025");
        Product p3 = new ElectronicProduct("E02", "Tai nghe AirPods", 4500000, "987654321", 6);

        // Đơn hàng 1: Thanh toán tiền mặt
        Order order1 = new Order("Nguyễn Văn A", new CashPayment());
        order1.addProduct(p1);
        order1.addProduct(p2);
        order1.showOrderDetails();
        order1.checkout();

        // Đơn hàng 2: Thanh toán bằng thẻ tín dụng
        Order order2 = new Order("Nguyễn Văn B", new CreditCardPayment());
        order2.addProduct(p3);
        order2.showOrderDetails();
        order2.checkout();

        // Đơn hàng 3: Thanh toán qua ví Momo
        Order order3 = new Order("Lê Thị C", new MomoPayment());
        order3.addProduct(p2);
        order3.addProduct(p3);
        order3.showOrderDetails();
        order3.checkout();
    }
}
