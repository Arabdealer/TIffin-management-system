// Class demonstrating Encapsulation
public class TiffinPlan {
    // Encapsulation: Private fields
    private String planId;
    private String planName;
    private String description;
    private double price;
    private int mealsPerDay;
    private String mealType; // Breakfast, Lunch, Dinner, All
    private String cuisineType;
    private boolean isVegetarian;
    private int durationDays;
    
    public TiffinPlan(String planId, String planName, String description, double price,
                     int mealsPerDay, String mealType, String cuisineType, 
                     boolean isVegetarian, int durationDays) {
        this.planId = planId;
        this.planName = planName;
        this.description = description;
        this.price = price;
        this.mealsPerDay = mealsPerDay;
        this.mealType = mealType;
        this.cuisineType = cuisineType;
        this.isVegetarian = isVegetarian;
        this.durationDays = durationDays;
    }
    
    // Encapsulation: Getters and Setters
    public String getPlanId() { return planId; }
    public void setPlanId(String planId) { this.planId = planId; }
    
    public String getPlanName() { return planName; }
    public void setPlanName(String planName) { this.planName = planName; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public int getMealsPerDay() { return mealsPerDay; }
    public void setMealsPerDay(int mealsPerDay) { this.mealsPerDay = mealsPerDay; }
    
    public String getMealType() { return mealType; }
    public void setMealType(String mealType) { this.mealType = mealType; }
    
    public String getCuisineType() { return cuisineType; }
    public void setCuisineType(String cuisineType) { this.cuisineType = cuisineType; }
    
    public boolean isVegetarian() { return isVegetarian; }
    public void setVegetarian(boolean vegetarian) { this.isVegetarian = vegetarian; }
    
    public int getDurationDays() { return durationDays; }
    public void setDurationDays(int durationDays) { this.durationDays = durationDays; }
    
    // Business methods
    public double calculateTotalCost() {
        return price * durationDays;
    }
    
    public double getPricePerMeal() {
        return price / mealsPerDay;
    }
    
    public void displayPlanDetails() {
        System.out.println("Plan ID: " + planId);
        System.out.println("Plan Name: " + planName);
        System.out.println("Description: " + description);
        System.out.println("Price per day: $" + price);
        System.out.println("Meals per day: " + mealsPerDay);
        System.out.println("Meal Type: " + mealType);
        System.out.println("Cuisine: " + cuisineType);
        System.out.println("Vegetarian: " + (isVegetarian ? "Yes" : "No"));
        System.out.println("Duration: " + durationDays + " days");
        System.out.println("Total Cost: $" + calculateTotalCost());
        System.out.println("Price per meal: $" + String.format("%.2f", getPricePerMeal()));
    }
}