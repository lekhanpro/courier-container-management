package courier.model;

// Base class of Document and Parcel
public class CourierItem {

    private int id;
    private double weight;

    public CourierItem(int id, double weight) {
        if (id <= 0 || weight <= 0) {
            throw new IllegalArgumentException("Item ID and weight must be positive");
        }
        this.id = id;
        this.weight = weight;
    }

    public int getId() {
        return id;
    }

    public double getWeight() {
        return weight;
    }
}
