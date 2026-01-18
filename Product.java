public class Product {
    private String ProductId;
    private String ProductName;
    private int quantity;
    private double price;
    private String SellerId;

    public Product(String productId, String productName, int quantity, double price, String sellerId) {
        ProductId = productId;
        ProductName = productName;
        this.quantity = quantity;
        this.price = price;
        SellerId = sellerId;
    }

    public String getProductId() {
        return ProductId;
    }

    public void setProductId(String productId) {
        ProductId = productId;
    }

    public String getProductName() {
        return ProductName;
    }

    public void setProductName(String productName) {
        ProductName = productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getAmount() {
        return price;
    }

    public void setAmount(double amount) {
        this.price = amount;
    }

    public String getSellerId() {
        return SellerId;
    }

    public void setSellerId(String sellerId) {
        SellerId = sellerId;
    }

    public boolean UpdateQuantity(int amount){
        if(this.quantity + amount >=0){
            this.quantity+=amount;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Product{" +
                "ProductId='" + ProductId + '\'' +
                ", ProductName='" + ProductName + '\'' +
                ", quantity=" + quantity +
                ", price=" + price +
                ", SellerId='" + SellerId + '\'' +
                '}';
    }
}
