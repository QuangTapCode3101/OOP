package shopOnl;

public class ElectronicProduct extends Product {
    private String imei;
    private int warrantyMonths;

    public ElectronicProduct(String id, String name, double price, String imei, int warrantyMonths) {
        super(id, name, price);
        this.imei = imei;
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String toString() {
        return "[Điện tử] " + name + " - " + price + "đ (IMEI: " + imei + ", BH: " + warrantyMonths + " tháng)";
    }
}