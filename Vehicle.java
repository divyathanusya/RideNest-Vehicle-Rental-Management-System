import java.io.Serializable;

public class Vehicle implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private String type;
    private String model;
    private double rentalPrice;
    private boolean available;

    public Vehicle(int id, String name, String type, String model,
                   double rentalPrice, boolean available) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.model = model;
        this.rentalPrice = rentalPrice;
        this.available = available;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public String getModel() { return model; }
    public double getRentalPrice() { return rentalPrice; }
    public boolean isAvailable() { return available; }

    public void setName(String name) { this.name = name; }
    public void setType(String type) { this.type = type; }
    public void setModel(String model) { this.model = model; }
    public void setRentalPrice(double rentalPrice) { this.rentalPrice = rentalPrice; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + type + " | " + model
                + " | Rs. " + String.format("%.2f", rentalPrice)
                + " per day | " + (available ? "Available" : "Not Available");
    }
}
