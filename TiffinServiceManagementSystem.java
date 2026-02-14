import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Main class demonstrating all OOP concepts in action
public class TiffinServiceManagementSystem {
    private List<Customer> customers;
    private List<ServiceProvider> providers;
    private List<Order> allOrders;
    private Scanner scanner;
    
    public TiffinServiceManagementSystem() {
        customers = new ArrayList<>();
        providers = new ArrayList<>();
        allOrders = new ArrayList<>();
        scanner = new Scanner(System.in);
        initializeSampleData();
    }
    
    // Initialize with sample data to demonstrate functionality
    private void initializeSampleData() {
        // Create sample service providers
        ServiceProvider provider1 = new ServiceProvider("U001", "Akshat Kumar", "akshat@email.com", 
            "9876543210", "Bhagalpur, Bihar", "SP001", "Akshat's Mess", "North Indian");
        provider1.setRating(4.5);
        provider1.startService();
        
        ServiceProvider provider2 = new ServiceProvider("U002", "Talha", "talha@email.com", 
            "9876543211", "123 Street Oman", "SP002", "Talha's Home Kitchen", "South Indian");
        provider2.setRating(4.8);
        provider2.startService();
        
        // Add tiffin plans to providers
        TiffinPlan plan1 = new TiffinPlan("TP001", "North Indian Deluxe", 
            "Rotis, Dal, Sabzi, Rice, Pickle", 150.0, 2, "Lunch & Dinner", "North Indian", true, 30);
        TiffinPlan plan2 = new TiffinPlan("TP002", "Executive Lunch", 
            "Premium lunch with variety", 200.0, 1, "Lunch", "North Indian", false, 30);
        
        TiffinPlan plan3 = new TiffinPlan("TP003", "South Indian Special", 
            "Sambar, Rasam, Rice, Curry, Papad", 120.0, 2, "Lunch & Dinner", "South Indian", true, 30);
        TiffinPlan plan4 = new TiffinPlan("TP004", "Breakfast Combo", 
            "Idli, Dosa, Chutney, Sambar", 80.0, 1, "Breakfast", "South Indian", true, 30);
        
        provider1.addTiffinPlan(plan1);
        provider1.addTiffinPlan(plan2);
        provider2.addTiffinPlan(plan3);
        provider2.addTiffinPlan(plan4);
        
        providers.add(provider1);
        providers.add(provider2);
        
        // Create sample customers
        Customer customer1 = new Customer("U003", "Amit Singh", "amit@email.com", 
            "9876543212", "789 Corporate Plaza", "C001", "Premium");
        Customer customer2 = new Customer("U004", "Sneha Patel", "sneha@email.com", 
            "9876543213", "321 Residential Complex", "C002", "Basic");
        
        customers.add(customer1);
        customers.add(customer2);
    }
    
    public void displayMainMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("    TIFFIN SERVICE MANAGEMENT SYSTEM");
            System.out.println("=".repeat(50));
            System.out.println("1. Customer Operations");
            System.out.println("2. Service Provider Operations");
            System.out.println("3. View All Orders");
            System.out.println("4. System Statistics");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1: customerOperations(); break;
                case 2: providerOperations(); break;
                case 3: viewAllOrders(); break;
                case 4: displaySystemStats(); break;
                case 5: 
                    System.out.println("Thank you for using Tiffin Service Management System!");
                    return;
                default: System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private void customerOperations() {
        System.out.println("\n=== CUSTOMER OPERATIONS ===");
        System.out.println("1. View All Customers");
        System.out.println("2. View Customer Details");
        System.out.println("3. Place Order");
        System.out.println("4. View Customer Order History");
        System.out.println("5. Back to Main Menu");
        System.out.print("Enter your choice: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1: viewAllCustomers(); break;
            case 2: viewCustomerDetails(); break;
            case 3: placeOrder(); break;
            case 4: viewCustomerOrderHistory(); break;
            case 5: return;
            default: System.out.println("Invalid choice.");
        }
    }
    
    private void providerOperations() {
        System.out.println("\n=== SERVICE PROVIDER OPERATIONS ===");
        System.out.println("1. View All Service Providers");
        System.out.println("2. View Provider Details");
        System.out.println("3. View Available Tiffin Plans");
        System.out.println("4. Back to Main Menu");
        System.out.print("Enter your choice: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1: viewAllProviders(); break;
            case 2: viewProviderDetails(); break;
            case 3: viewAllTiffinPlans(); break;
            case 4: return;
            default: System.out.println("Invalid choice.");
        }
    }
    
    private void viewAllCustomers() {
        System.out.println("\n=== ALL CUSTOMERS ===");
        if (customers.isEmpty()) {
            System.out.println("No customers registered.");
        } else {
            for (Customer customer : customers) {
                customer.displayUserInfo(); // Polymorphism in action
                System.out.println("Total Spent: $" + customer.calculateTotalSpent());
                System.out.println("-".repeat(40));
            }
        }
    }
    
    private void viewAllProviders() {
        System.out.println("\n=== ALL SERVICE PROVIDERS ===");
        if (providers.isEmpty()) {
            System.out.println("No service providers registered.");
        } else {
            for (ServiceProvider provider : providers) {
                provider.displayUserInfo(); // Polymorphism in action
                System.out.println("Service Details: " + provider.getServiceDetails());
                System.out.println("-".repeat(40));
            }
        }
    }
    
    private void viewCustomerDetails() {
        System.out.print("Enter Customer ID: ");
        String customerId = scanner.nextLine();
        
        Customer customer = findCustomerById(customerId);
        if (customer != null) {
            customer.displayUserInfo();
        } else {
            System.out.println("Customer not found.");
        }
    }
    
    private void viewProviderDetails() {
        System.out.print("Enter Provider ID: ");
        String providerId = scanner.nextLine();
        
        ServiceProvider provider = findProviderById(providerId);
        if (provider != null) {
            provider.displayUserInfo();
            provider.displayAvailablePlans();
        } else {
            System.out.println("Service Provider not found.");
        }
    }
    
    private void viewAllTiffinPlans() {
        System.out.println("\n=== ALL AVAILABLE TIFFIN PLANS ===");
        boolean found = false;
        for (ServiceProvider provider : providers) {
            if (!provider.getAvailablePlans().isEmpty()) {
                System.out.println("\nFrom: " + provider.getBusinessName());
                provider.displayAvailablePlans();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No tiffin plans available.");
        }
    }
    
    private void placeOrder() {
        System.out.print("Enter Customer ID: ");
        String customerId = scanner.nextLine();
        
        Customer customer = findCustomerById(customerId);
        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }
        
        System.out.print("Enter Provider ID: ");
        String providerId = scanner.nextLine();
        
        ServiceProvider provider = findProviderById(providerId);
        if (provider == null || !provider.isOperational()) {
            System.out.println("Service Provider not found or not operational.");
            return;
        }
        
        provider.displayAvailablePlans();
        System.out.print("Enter Plan ID: ");
        String planId = scanner.nextLine();
        
        TiffinPlan selectedPlan = null;
        for (TiffinPlan plan : provider.getAvailablePlans()) {
            if (plan.getPlanId().equals(planId)) {
                selectedPlan = plan;
                break;
            }
        }
        
        if (selectedPlan == null) {
            System.out.println("Plan not found.");
            return;
        }
        
        System.out.print("Enter delivery address: ");
        String deliveryAddress = scanner.nextLine();
        
        System.out.print("Enter special instructions (optional): ");
        String specialInstructions = scanner.nextLine();
        
        String orderId = "ORD" + String.format("%03d", allOrders.size() + 1);
        Order order = new Order(orderId, customerId, providerId, selectedPlan,
            LocalDateTime.now().plusDays(1), deliveryAddress, specialInstructions);
        
        customer.placeOrder(order);
        allOrders.add(order);
        order.confirmOrder();
    }
    
    private void viewCustomerOrderHistory() {
        System.out.print("Enter Customer ID: ");
        String customerId = scanner.nextLine();
        
        Customer customer = findCustomerById(customerId);
        if (customer != null) {
            customer.viewOrderHistory();
        } else {
            System.out.println("Customer not found.");
        }
    }
    
    private void viewAllOrders() {
        System.out.println("\n=== ALL ORDERS ===");
        if (allOrders.isEmpty()) {
            System.out.println("No orders found.");
        } else {
            for (Order order : allOrders) {
                order.displayOrderDetails();
                System.out.println("-".repeat(40));
            }
        }
    }
    
    private void displaySystemStats() {
        System.out.println("\n=== SYSTEM STATISTICS ===");
        System.out.println("Total Customers: " + customers.size());
        System.out.println("Total Service Providers: " + providers.size());
        System.out.println("Total Orders: " + allOrders.size());
        
        int operationalProviders = 0;
        int totalPlans = 0;
        for (ServiceProvider provider : providers) {
            if (provider.isOperational()) operationalProviders++;
            totalPlans += provider.getAvailablePlans().size();
        }
        
        System.out.println("Operational Providers: " + operationalProviders);
        System.out.println("Total Available Plans: " + totalPlans);
        
        double totalRevenue = allOrders.stream().mapToDouble(Order::getTotalAmount).sum();
        System.out.println("Total Revenue: $" + totalRevenue);
    }
    
    // Helper methods
    private Customer findCustomerById(String customerId) {
        return customers.stream()
            .filter(c -> c.getCustomerId().equals(customerId))
            .findFirst().orElse(null);
    }
    
    private ServiceProvider findProviderById(String providerId) {
        return providers.stream()
            .filter(p -> p.getProviderId().equals(providerId))
            .findFirst().orElse(null);
    }
    
    public static void main(String[] args) {
        System.out.println("Welcome to Tiffin Service Management System!");
        System.out.println("Demonstrating OOP Concepts:");
        System.out.println("✓ Abstraction: Abstract User class and Service interface");
        System.out.println("✓ Encapsulation: Private fields with getters/setters");
        System.out.println("✓ Inheritance: Customer and ServiceProvider extend User");
        System.out.println("✓ Polymorphism: Method overriding and interface implementation\n");
        
        TiffinServiceManagementSystem system = new TiffinServiceManagementSystem();
        system.displayMainMenu();
    }
}