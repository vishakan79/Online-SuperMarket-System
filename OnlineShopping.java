import java.util.*;
public class OnlineShopping {
    private Map<String,User> users;
    private Map<String,Cart> carts;
    private InventoryService inventoryService;
    private OrderService orderService;
    private Scanner scanner;
    private User currentUser ;

    public OnlineShopping(){
        this.users = new HashMap<>();
        this.carts = new HashMap<>();
        this.inventoryService = new InventoryService();
        this.orderService =new OrderService(inventoryService);
        this.scanner = new Scanner(System.in);
        this.currentUser=null;
    }
    public void start(){
        while(true){
            if(currentUser == null){
                showLoginMenu();
            }else if(currentUser.getRole().equals("seller")){
                showSellerMenu();
            }else{
                showBuyerMenu();
            }
        }
    }
    public void showLoginMenu(){
        System.out.println("\n=== Welcome  to Online Shopping ===");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit");
        System.out.println("choose an option :");

        System.out.println("Enter your choice :");
        int choice = scanner.nextInt();
        switch (choice){
            case 1:
                login();
                break;
            case 2:
                register();
                break;
            case 3:
                System.out.println("Thankyou for using Online Shopping");
                System.exit(0);
            default:
                System.out.println("Invaild option!");
        }
    }
    public void showSellerMenu(){
        System.out.println("\n=== Seller  Menu ===");
        System.out.println("1.ADD Item");
        System.out.println("2. Update Item");
        System.out.println("3. View Inventory");
        System.out.println("4 .Logout");
        System.out.println("Choose the option :");
        System.out.println("Enter the choice :");
        int choice = scanner.nextInt();
        switch(choice){
            case 1:
                addItem();
                break;
            case 2:
                updateitem();
                break;
            case 3:
                viewInventory();
                break;
            case 4:
                logout();
                break;
            default:
                System.out.println("Invalid Option !");
        }

    }
    public void showBuyerMenu(){
        System.out.println("\n=== Buyer Menu ===");
        System.out.println("1. view products");
        System.out.println("2. ADD the Cart");
        System.out.println("3. View the cart");
        System.out.println("4. CheckOut");
        System.out.println("5 . ViewOrders");
        System.out.println("6. Logout");
        System.out.println("Choose the Option :");

        int  choice  =scanner.nextInt();
        scanner.nextLine();
        switch(choice){
            case 1:
                viewInventory();
                break;
            case 2:
                addCart();
                break;
            case 3:
                viewCart();
                break;
            case 4:
                checkOut();
                break;
            case 5:
                viewOrders();
                break;
            case 6:
                logout();
                break;
            default:
                System.out.println("Invaild Option");
        }
    }
    public void addItem(){
        System.out.println("Enter the productId :");
        String Productid =scanner.next();
        System.out.println("Enter the ProductName :");
        String productName = scanner.next();
        System.out.println("Enter the ProductPrize :");
        double prize = scanner.nextDouble();
        System.out.println("Enter the Quantity :");
        int quantity = scanner.nextInt();
        Product product =new Product(Productid,productName,quantity,prize,currentUser.getUserName());
        if(inventoryService.addItem(product)){
            System.out.println("Product Added the Succesfully");
        }else {
            System.out.println("Product Already Exist!");
        }
    }
    public void updateitem(){
        System.out.println("Enter the ProductId :");
        String productid = scanner.next();
        System.out.println("Enter the ProductPrize");
        double prize = scanner.nextDouble();
        System.out.println("Enter the Quantity :");
        int quantity = scanner.nextInt();
        if(inventoryService.UpdateItem(productid,prize,quantity)){
            System.out.println("Product Update successfully");
        }else {
            System.out.println("Product Not Found");
        }
    }
    public void register(){
        System.out.println("Enter the UserName :");
        String Username = scanner.next();
        if(users.containsKey(Username)){
            System.out.println("Already the register go to Login first");
            return ;
        }
        System.out.println("Enter the Password :");
        String password = scanner.next();
        if(!User.vaildPassword(password)){
            System.out.println("Invalid password! Password must be at least 8 characters long and contain at least one number, one uppercase letter, one lowercase letter, and one special character.");
            return;
        }
        System.out.println("Enter the role : (buyer || seller )");
        String role =scanner.next().toLowerCase();
        if(!role.equals("buyer") && !role.equals("seller")){
            System.out.println("Invalid role!");
            return;
        }
        User user =new User(Username,password,role);
        users.put(Username,user);
        System.out.println("Registration Successfully !");
    }
    public void login(){
        System.out.println("Enter the Username :");
        String Username = scanner.next();
        System.out.println("Enter the Password :");
        String PassWord = scanner.next();
        User user =users.get(Username);
        if(user!=null && user.validatePassword(PassWord)){
            currentUser =user;
            currentUser.setInLogged(true);
            System.out.println("Login Successfull !");
        }else {
            System.out.println("Invalid Username or Password");
        }
    }
    public void logout(){
        if(currentUser!=null){
            currentUser.setInLogged(false);
            System.out.println("Logout successfull");
            currentUser =null;
        }
    }
    public void viewInventory(){
        List<Product> products = inventoryService.ListInventory();
        if(products.isEmpty()){
            System.out.println("No Avaiable Product :");
            return ;
        }
        System.out.println("\n Avaiable Products  :");
        for(Product product : products){
            System.out.println(product);
        }
    }
    public void addCart(){
        System.out.println("Enter the ProductId :");
        String productId = scanner.next();
        System.out.println("Enter the Quqntity of Product :");
        int Quantity = scanner.nextInt();
        Product product = inventoryService.getProduct(productId);
        if(product==null){
            System.out.println("The Product Not Found !");
            return;
        }
        Cart cart =carts.computeIfAbsent(currentUser.getUserName(), k->new Cart(k));
        if(cart.AddItem(product, Quantity)){
            System.out.println("product addes to cart");
        }else {
            System.out.println("Insufficient stock!");
        }
    }
    public void viewCart(){
        Cart cart =carts.get(currentUser.getUserName());
        if(cart == null || cart.getItems().isEmpty()){
            System.out.println("Cart is Empty!");
            return;
        }
        System.out.println("\nYour Cart");
        for(Map.Entry<String ,Integer> item: cart.getItems().entrySet() ){
            Product product = inventoryService.getProduct(item.getKey());
            System.out.printf("%s - Quantity: %d - Total: $%.2f%n",
                    product.getProductName() ,item.getValue(),product.getAmount() * item.getValue());
            System.out.printf("Total Amount: $%.2f%n", cart.getTotalAmount());
        }
    }
    public void checkOut(){
        Cart cart =carts.get(currentUser.getUserName());
        if(cart!=null && cart.getItems().isEmpty()){
            System.out.println("Cart is empty!");
            return;
        }
        System.out.printf("Total Amount: $%.2f%n", cart.getTotalAmount());
        System.out.println("Enter the payment Amount :");
        double payment  = scanner.nextDouble();
        scanner.nextLine();
        String orderId = orderService.placeOrder(cart);
        if(orderId!=null && orderService.processPayment(orderId,payment)){
            System.out.println("Order payment Succesfull!");
            System.out.println("OrderId :"+orderId);
            cart.ClearItem();
        }else {
            System.out.println("Order failed! Please check your cart and payment amount.");
        }
    }
    public void viewOrders(){
        List<Order> orders =orderService.getUserOrder(currentUser.getUserName());
        if(orders.isEmpty()){
            System.out.println("No Order found!");
            return;
        }
        System.out.println("\nYour Order :");
        for(Order order : orders){
            System.out.printf("Order ID: %s - Total: $%.2f - Status: %s%n",
                    order.getOrderId(), order.getPrize(), order.isPaid() ? "Paid" : "Pending");
        }
    }

    public static void main(String[] args) {
        OnlineShopping onlineShopping = new OnlineShopping();
        onlineShopping.start();
    }
}
