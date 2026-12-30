package courier.container;

import courier.exception.ContainerCapacityException;
import courier.model.CourierItem;
import java.util.ArrayList;
import java.util.Iterator;

// T can be only CourierItem or its child class
public class CourierContainer<T extends CourierItem> {

    private double capacity;
    private double total = 0;
    private ArrayList<T> items = new ArrayList<>();

    public CourierContainer(double capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.capacity = capacity;
    }

    public void addItem(T item) throws ContainerCapacityException {
        for (T old : items) {
            if (old.getId() == item.getId()) {
                throw new IllegalArgumentException("Item ID must be unique");
            }
        }
        if (total + item.getWeight() > capacity) {
            throw new ContainerCapacityException("Container weight capacity exceeded");
        }
        items.add(item);
        total = total + item.getWeight();
    }

    public double getTotalWeight() {
        return total;
    }

    public void display() {
        System.out.print("Stored Items:");
        Iterator<T> itr = items.iterator();
        while (itr.hasNext()) {
            T item = itr.next();
            System.out.print(" " + item.getId());
        }
        System.out.println();
        System.out.printf("Total Weight: %.2f kg%n", getTotalWeight());
        System.out.printf("Remaining Capacity: %.2f kg%n", capacity - getTotalWeight());
    }
}
