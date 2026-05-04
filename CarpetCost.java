public class CarpetCost {
    private RoomSize size;
    private double costPerSqFt;

    // constructor (AGGREGATION → SAFE COPY)
    public CarpetCost(RoomSize area, double cost) {
        size = new RoomSize(area); // copy constructor
        costPerSqFt = cost;
    }

    // get total cost
    public double getCost() {
        return size.getArea() * costPerSqFt;
    }

    // toString
    public String toString() {
        return size.toString() + "\n" +
               "The cost per sq ft is: $" + String.format("%.2f", costPerSqFt) + "\n" +
               "The total cost is: $" + String.format("%,.2f", getCost());

    }
}
