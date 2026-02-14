import java.util.ArrayList;
import java.util.List;

// Inheritance: ServiceProvider extends User and implements Service
public class ServiceProvider extends User implements Service {
    // Encapsulation: Private fields
    private String providerId;
    private String businessName;
    private List<TiffinPlan> availablePlans;
    private double rating;
    private boolean isOperational;
    private String cuisineType;
    
    public ServiceProvider(String userId, String name, String email, String phoneNumber,
                          String address, String providerId, String businessName, String cuisineType) {
        super(userId, name, email, phoneNumber, address);
        this.providerId = providerId;
        this.businessName = businessName;
        this.availablePlans = new ArrayList<>();
        this.rating = 0.0;
        this.isOperational = false;
        this.cuisineType = cuisineType;
    }
    
    // Encapsulation: Getters and Setters
    public String getProviderId() { return providerId; }
    public void setProviderId(String providerId) { this.providerId = providerId; }
    
    public String getBusinessName() { return businessName; }
    public void setBusinessName(String businessName) { this.businessName = businessName; }
    
    public List<TiffinPlan> getAvailablePlans() { return new ArrayList<>(availablePlans); }
    
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
    
    public boolean isOperational() { return isOperational; }
    public void setOperational(boolean operational) { this.isOperational = operational; }
    
    public String getCuisineType() { return cuisineType; }
    public void setCuisineType(String cuisineType) { this.cuisineType = cuisineType; }
    
    // Polymorphism: Override abstract method from User
    @Override
    public void displayUserInfo() {
        System.out.println("=== Service Provider Information ===");
        System.out.println("Provider ID: " + providerId);
        System.out.println("Business Name: " + businessName);
        System.out.println("Owner: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Phone: " + getPhoneNumber());
        System.out.println("Address: " + getAddress());
        System.out.println("Cuisine Type: " + cuisineType);
        System.out.println("Rating: " + rating + "/5.0");
        System.out.println("Status: " + (isOperational ? "Operational" : "Closed"));
        System.out.println("Available Plans: " + availablePlans.size());
    }
    
    // Polymorphism: Implement Service interface methods
    @Override
    public void startService() {
        isOperational = true;
        System.out.println(businessName + " is now operational!");
    }
    
    @Override
    public void stopService() {
        isOperational = false;
        System.out.println(businessName + " has stopped operations.");
    }
    
    @Override
    public double calculateCost() {
        return availablePlans.stream().mapToDouble(TiffinPlan::getPrice).average().orElse(0.0);
    }
    
    @Override
    public String getServiceDetails() {
        return "Business: " + businessName + ", Cuisine: " + cuisineType + 
               ", Rating: " + rating + ", Plans Available: " + availablePlans.size();
    }
    
    // Provider-specific methods
    public void addTiffinPlan(TiffinPlan plan) {
        availablePlans.add(plan);
        System.out.println("Tiffin plan '" + plan.getPlanName() + "' added successfully!");
    }
    
    public void removeTiffinPlan(String planName) {
        availablePlans.removeIf(plan -> plan.getPlanName().equals(planName));
        System.out.println("Tiffin plan '" + planName + "' removed.");
    }
    
    public void displayAvailablePlans() {
        System.out.println("\n=== Available Tiffin Plans at " + businessName + " ===");
        if (availablePlans.isEmpty()) {
            System.out.println("No plans available.");
        } else {
            for (TiffinPlan plan : availablePlans) {
                plan.displayPlanDetails();
                System.out.println("-------------------");
            }
        }
    }
}