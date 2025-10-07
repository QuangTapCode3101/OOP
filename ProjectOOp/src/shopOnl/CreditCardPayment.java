package shopOnl;

public class CreditCardPayment implements PaymentMethod {
    @Override
    public void pay(double amount, String customerName) {
        System.out.println("Khách hàng: " + customerName + ". Tổng tiền: " + amount + "đ. Thanh toán bằng thẻ tín dụng thành công.");
    }
}