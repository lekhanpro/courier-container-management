package courier.main;

import courier.container.CourierContainer;
import courier.exception.ContainerCapacityException;
import courier.model.Document;
import courier.model.Parcel;

public class CourierApp {

    // Input order: type, capacity, number of items, then ID and weight of each item
    public static void main(String[] args) {
        try {
            String type = args[0];
            double capacity = Double.parseDouble(args[1]);
            int n = Integer.parseInt(args[2]);
            if (n < 1 || n > 50) {
                throw new IllegalArgumentException("Number of items must be 1 to 50");
            }
            if (args.length != 3 + 2 * n) {
                throw new IllegalArgumentException("Give one ID and weight for each item");
            }

            int pos = 3;
            if (type.equals("DOCUMENT")) {
                CourierContainer<Document> box = new CourierContainer<>(capacity);
                for (int i = 0; i < n; i++) {
                    int id = Integer.parseInt(args[pos]);
                    double weight = Double.parseDouble(args[pos + 1]);
                    box.addItem(new Document(id, weight));
                    pos = pos + 2;
                }
                box.display();
            } else if (type.equals("PARCEL")) {
                CourierContainer<Parcel> box = new CourierContainer<>(capacity);
                for (int i = 0; i < n; i++) {
                    int id = Integer.parseInt(args[pos]);
                    double weight = Double.parseDouble(args[pos + 1]);
                    box.addItem(new Parcel(id, weight));
                    pos = pos + 2;
                }
                box.display();
            } else {
                throw new IllegalArgumentException("Type must be DOCUMENT or PARCEL");
            }
        } catch (ContainerCapacityException e) {
            System.out.println("ContainerCapacityException: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: Enter numbers only");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: Some input is missing");
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException: " + e.getMessage());
        }
    }
}
