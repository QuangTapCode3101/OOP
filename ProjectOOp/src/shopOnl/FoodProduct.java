package shopOnl;

public class FoodProduct extends Product {
    private String expiryDate;

    public FoodProduct(String id, String name, double price, String expiryDate) {
        super(id, name, price);
        this.expiryDate = expiryDate;
    }

    @Override
    public String toString() {
        return "[Thực phẩm] " + name + " - " + price + "đ (HSD: " + expiryDate + ")";
    }
}