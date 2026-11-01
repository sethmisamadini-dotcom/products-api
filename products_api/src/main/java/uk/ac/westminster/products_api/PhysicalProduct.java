
package uk.ac.westminster.products_api;

// A PhysicalProduct IS-A Product because it has
// all the common properties of a Product.
// A ShoppingCart HAS-A Product because it contains products.

public class PhysicalProduct extends Product implements Discountable {

    private double weightKg;
    private String dimensions;
    private double discountedPrice;

    // Empty constructor
    public PhysicalProduct() {
    }

    // Full constructor
    public PhysicalProduct(Long id, String name,
                           double price, double weightKg,
                           String dimensions) {
        super(id, name, price);
        this.weightKg = weightKg;
        this.dimensions = dimensions;
        this.discountedPrice = price;
    }

    // Getter for weightKg
    public double getWeightKg() {
        return weightKg;
    }

    // Getter for dimensions
    public String getDimensions() {
        return dimensions;
    }

    // Tutorial 5 - Activity 2: Method Overriding
    @Override
    public String getSummary() {
        return "Physical: " + getName()
                + " | Weight: " + weightKg + " kg";
    }

    // Tutorial 5 - Activity 4: Apply Discount
    // Maximum discount allowed is 20%
    @Override
    public void applyDiscount(double rate) {
        double capped = Math.min(rate, 0.20);
        this.discountedPrice = getPrice() * (1 - capped);
    }

    // Tutorial 5 - Activity 4: Get Discounted Price
    @Override
    public double getDiscountedPrice() {
        return discountedPrice;
    }
}
