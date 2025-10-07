package shopOnl;

public class MomoPayment implements PaymentMethod {
    @Override
    public void pay(double amount, String customerName) {
        System.out.println("Khách hàng: " + customerName + ". Tổng tiền: " + amount + "đ. Thanh toán qua ví Momo thành công.");
    }
}