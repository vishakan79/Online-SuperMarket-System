import java.util.HashMap;
import java.util.Map;

public class Order{
    private String OrderId;
    private String UserId;
    private Map<String,Integer> items;
    private double Prize;
    private boolean paid;

    public Order(String orderId, String userId,double Prize) {
        this.OrderId = orderId;
        this.UserId = userId;
        this.items = new HashMap<>();
        this.Prize =Prize;
        this.paid = false;
    }

    public String getOrderId() {
        return OrderId;
    }

    public String getUserId() {
        return UserId;
    }

    public Map<String, Integer> getItems() {
        return items;
    }

    public double getPrize() {
        return Prize;
    }

    public boolean isPaid() {
        return paid;
    }
    public void setPaid(boolean paid){
        this.paid =paid;
    }
}
