import java.io.Serializable;
import java.util.ArrayList;

public class DataFile implements Serializable {
    private static final long serialVersionUID = 1L;

    private ArrayList<Vehicle> vehicles = new ArrayList<>();

    public ArrayList<Vehicle> getVehicles() {
        return vehicles;
    }
}
