import java.util.ArrayList;
import java.util.List;

// Inheritance: Customer extends User
public class Customer extends User {
    // Encapsulation: Private fields
    private String customerId;
    private List<Order> orderHistory;
    private String subscriptionType;
    private boolean isActive;
    
    public Customer(String userId, String name, String email, String phoneNumber, 
                   String address, String customerId, String subscriptionType) {
        super(userId, name, email, phoneNumber, address);
        this.customerId = customerId;
        this.orderHistory = new ArrayList<>();
        this.subscriptionType = subscriptionType;
        this.isActive = true;
    }
    
    // Encapsulation: Getters and Setters
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    
    public List<Order> getOrderHistory() { return new ArrayList<>(orderHistory); }
    
    public String getSubscriptionType() { return subscriptionType; }
    public void setSubscriptionType(String subscriptionType) { this.subscriptionType = subscriptionType; }
    
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { this.isActive = active; }
    
    // Polymorphism: Override abstract method from User
    @Override
    public void displayUserInfo() {
        System.out.println("=== Customer Information ===");
        System.out.println("Customer ID: " + customerId);
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Phone: " + getPhoneNumber());
        System.out.println("Address: " + getAddress());
        System.out.println("Subscription: " + subscriptionType);
        System.out.println("Status: " + (isActive ? "Active" : "Inactive"));
        System.out.println("Total Orders: " + orderHistory.size());
    }
    
    // Customer-specific methods
    public void placeOrder(Order order) {
        if (isActive) {
            orderHistory.add(order);
            System.out.println("Order placed successfully! Order ID: " + order.getOrderId());
        } else {
            System.out.println("Cannot place order. Customer account is inactive.");
        }
    }
    
    public void viewOrderHistory() {
        System.out.println("\n=== Order History for " + getName() + " ===");
        if (orderHistory.isEmpty()) {
            System.out.println("No orders found.");
        } else {
            for (Order order : orderHistory) {
                order.displayOrderDetails();
                System.out.println("-------------------");
            }
        }
    }
    
    public double calculateTotalSpent() {
        return orderHistory.stream().mapToDouble(Order::getTotalAmount).sum();
    }
}