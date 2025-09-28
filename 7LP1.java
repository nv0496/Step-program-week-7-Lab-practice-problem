class FoodDelivery {

    // 1. Basic delivery (just distance)
    public void calculateDelivery(double distance) {
        double cost = distance * 10; // Rs.10 per km
        System.out.println("Basic Delivery:");
        System.out.println("Distance: " + distance + " km");
        System.out.println("Delivery Cost: ₹" + cost);
    }

    // 2. Premium delivery (distance + priority fee)
    public void calculateDelivery(double distance, double priorityFee) {
        double cost = (distance * 10) + priorityFee;
        System.out.println("\nPremium Delivery:");
        System.out.println("Distance: " + distance + " km");
        System.out.println("Priority Fee: ₹" + priorityFee);
        System.out.println("Total Delivery Cost: ₹" + cost);
    }

    // 3. Group delivery (distance + number of orders discount)
    public void calculateDelivery(double distance, int numberOfOrders) {
        double baseCost = distance * 10;
        double discount = numberOfOrders * 5; // ₹5 discount per order
        double finalCost = baseCost - discount;
        if(finalCost < 0) finalCost = 0; // avoid negative cost
        System.out.println("\nGroup Delivery:");
        System.out.println("Distance: " + distance + " km");
        System.out.println("Orders: " + numberOfOrders);
        System.out.println("Discount: ₹" + discount);
        System.out.println("Total Delivery Cost: ₹" + finalCost);
    }

    // 4. Festival special (distance + discount percentage + free delivery over limit)
    public void calculateDelivery(double distance, double discountPercent, double freeLimit, double orderAmount) {
        double baseCost = distance * 10;
        double discount = (baseCost * discountPercent) / 100;

        double finalCost = baseCost - discount;
        if(orderAmount >= freeLimit) {
            finalCost = 0;
            System.out.println("\nFestival Special Delivery (Free over ₹" + freeLimit + "):");
        } else {
            System.out.println("\nFestival Special Delivery:");
        }

        System.out.println("Distance: " + distance + " km");
        System.out.println("Order Amount: ₹" + orderAmount);
        System.out.println("Discount: " + discountPercent + "%");
        System.out.println("Final Delivery Cost: ₹" + finalCost);
    }

    // Main method to test
    public static void main(String[] args) {
        FoodDelivery fd = new FoodDelivery();

        fd.calculateDelivery(5);                              // Basic
        fd.calculateDelivery(10, 50);                         // Premium
        fd.calculateDelivery(8, 3);                           // Group
        fd.calculateDelivery(12, 20, 500, 600);               // Festival Special (free)
        fd.calculateDelivery(12, 20, 500, 400);               // Festival Special (paid)
    }
}
