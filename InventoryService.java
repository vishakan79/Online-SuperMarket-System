import java.util.*;
public class InventoryService {
    private Map<String ,Product> products;

    public InventoryService() {
        this.products = new HashMap<>();
    }
    public boolean addItem(Product product){
        if(!products.containsKey(product.getProductId())){
            products.put(product.getProductId(),product);
            return true;
        }
        return false;
    }
    public boolean UpdateItem(String productid,double Prize,int quanity){
        if(products.containsKey(productid)){
            Product product =products.get(productid);
            product.setAmount(Prize);
            product.setQuantity(quanity);
            return true;
        }
        return false;
    }
    public List<Product> ListInventory(){
        return  new ArrayList<>(products.values());
    }
    public Product getProduct(String ProductId){
        return products.get(ProductId);
    }
    public boolean UpdateQuantity(String ProductId,int amount){
        if(products.containsKey(ProductId)){
            Product product = products.get(ProductId);
            product.setQuantity(amount);
            return true;
        }
        return false;
    }
}
