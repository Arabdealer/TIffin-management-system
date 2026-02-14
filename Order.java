import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Class demonstrating Encapsulation
public class Order {
    // Encapsulation: Private fields
    private String orderId;
    private String customerId;
    private String providerId;
    private TiffinPlan selectedPlan;
    private LocalDateTime orderDateTime;
    private LocalDateTime startDate;
    private String deliveryAddress;
    private OrderStatus status;
    private double totalAmount;
    private String specialInstructions;
    
    // Enum for order status
    public enum OrderStatus {
        PENDING, CONFIRMED, IN_PROGRESS, DELIVERED, CANCELLED, COMPLETED
    }
    
    public Order(String orderId, String customerId, String providerId, TiffinPlan selectedPlan,
                LocalDateTime startDate, String deliveryAddress, String specialInstructions) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.providerId = providerId;
        this.selectedPlan = selectedPlan;
        this.orderDateTime = LocalDateTime.now();
        this.startDate = startDate;
        this.deliveryAddress = deliveryAddress;
        this.status = OrderStatus.PENDING;
        this.totalAmount = selectedPlan.calculateTotalCost();
        this.specialInstructions = specialInstructions;
    }
    
    // Encapsulation: Getters and Setters
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    
    public String getProviderId() { return providerId; }
    public void setProviderId(String providerId) { this.providerId = providerId; }
    
    public TiffinPlan getSelectedPlan() { return selectedPlan; }
    public void setSelectedPlan(TiffinPlan selectedPlan) { this.selectedPlan = selectedPlan; }
    
    public LocalDateTime getOrderDateTime() { return orderDateTime; }
    
    public LocalDateTime getStartDate() { return startDate; }
    public void setStartDate(LocalDateTime startDate) { this.startDate = startDate; }
    
    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
    
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    
    public String getSpecialInstructions() { return specialInstructions; }
    public void setSpecialInstructions(String specialInstructions) { this.specialInstructions = specialInstructions; }
    
    // Business methods
    public void confirmOrder() {
        if (status == OrderStatus.PENDING) {
            status = OrderStatus.CONFIRMED;
            System.out.println("Order " + orderId + " has been confirmed!");
        } else {
            System.out.println("Order cannot be confirmed. Current status: " + status);
        }
    }
    
    public void cancelOrder() {
        if (status == OrderStatus.PENDING || status == OrderStatus.CONFIRMED) {
            status = OrderStatus.CANCELLED;
            System.out.println("Order " + orderId + " has been cancelled.");
        } else {
            System.out.println("Order cannot be cancelled. Current status: " + status);
        }
    }
    
    public void updateStatus(OrderStatus newStatus) {
        this.status = newStatus;
        System.out.println("Order " + orderId + " status updated to: " + newStatus);
    }
    
    public void displayOrderDetails() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Provider ID: " + providerId);
        System.out.println("Plan: " + selectedPlan.getPlanName());
        System.out.println("Order Date: " + orderDateTime.format(formatter));
        System.out.println("Start Date: " + startDate.format(formatter));
        System.out.println("Delivery Address: " + deliveryAddress);
        System.out.println("Status: " + status);
        System.out.println("Total Amount: $" + totalAmount);
        if (specialInstructions != null && !specialInstructions.isEmpty()) {
            System.out.println("Special Instructions: " + specialInstructions);
        }
    }
}