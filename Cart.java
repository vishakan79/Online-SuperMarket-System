import java.util.*;
public class Cart {
    private String UserId;
    private Map<String,Integer> items;
    private double totalAmount ;

    public Cart(String userId) {
        UserId = userId;
        this.items = new HashMap<>();
        this.totalAmount = 0.00;
    }

    public String getUserId() {
        return UserId;
    }

    public void setUserId(String userId) {
        UserId = userId;
    }

    public Map<String, Integer> getItems() {
        return items;
    }
    public boolean AddItem(Product product,int amount){
        if(product.getQuantity() >= amount){
            items.put(product.getProductId(),items.getOrDefault(product.getProductId(),0)+amount);
            totalAmount +=product.getAmount() * amount;
            return true;
        }
        return false;
    }
    public boolean RemoveItem(Product product, int amount){
        if(items.containsKey(product.getProductId())) {
            int currentQuantity = items.get(product.getProductId());
            if (currentQuantity >= amount) {
                if (product.getQuantity() == amount) {
                    items.remove(product.getProductId());
                } else {
                    items.put(product.getProductId(), currentQuantity - amount);
                }
                totalAmount -= product.getAmount() * amount;
                return true;
            }
        }
        return false;
    }
    public void ClearItem(){
        items.clear();
        totalAmount =0.00;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
