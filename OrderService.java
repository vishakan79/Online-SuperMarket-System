import java.util.*;
public class OrderService {
    private Map<String,Order> orders;
    private InventoryService inventoryService;

    public OrderService( InventoryService inventoryService) {
        this.orders = new HashMap<>();
        this.inventoryService = inventoryService;
    }

    public String placeOrder(Cart cart){
        // before the place order to check the  cart
        for(Map.Entry<String,Integer> item : cart.getItems().entrySet()){
            Product product =inventoryService.getProduct(item.getKey());
            if(product== null || product.getQuantity() < item.getValue()){
                return null;
            }
        }
        // create the order
        String orderId =UUID.randomUUID().toString();
        Order order =new Order(orderId, cart.getUserId(), cart.getTotalAmount());
        orders.put(orderId,order);

        // update the inventoryService
        for(Map.Entry<String,Integer> item : cart.getItems().entrySet()){
            inventoryService.UpdateQuantity(item.getKey(),-item.getValue());
        }
        return orderId;
    }
    public boolean processPayment(String orderId,double amount){
        Order order =orders.get(orderId);
        if(order!=null && amount >= order.getPrize())
        {
            order.setPaid(true);
            return true;
        }
        return false;
    }
    public List<Order> getUserOrder(String userId){
        List<Order> UserOrders = new ArrayList<>();
        for(Order order : orders.values()){
            if(order.getUserId().equals(userId)){
                UserOrders.add(order);
            }
        }
        return UserOrders;
    }
}
