// Abstract class demonstrating Abstraction
public abstract class User {
    // Encapsulation: Private fields
    private String userId;
    private String name;
    private String email;
    private String phoneNumber;
    private String address;
    
    // Constructor
    public User(String userId, String name, String email, String phoneNumber, String address) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }
    
    // Encapsulation: Getters and Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    // Abstract method - must be implemented by subclasses
    public abstract void displayUserInfo();
    
    // Common method for all users
    public void updateProfile(String name, String email, String phoneNumber, String address) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
        System.out.println("Profile updated successfully!");
    }
}