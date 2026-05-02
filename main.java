import java.util.ArrayList;
import java.util.List;

class Vehicle {

    private Long id;

    private String name;
    private String description;
    private String status;
    private String type;
    private String manufacturer;
    private double price;

    private ClientDevice clientDevice;

    public Vehicle() {}

    public Vehicle(String name, String description, String status, String type, String manufacturer, double price) {
        this.name = name;
        this.description = description;
        this.status = status;
        this.type = type;
        this.manufacturer = manufacturer;
        this.price = price;
    }

    public void setClientDevice(ClientDevice clientDevice) {
        this.clientDevice = clientDevice;
    }

    public ClientDevice getClientDevice() {
        return clientDevice;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", status='" + status + '\'' +
                ", type='" + type + '\'' +
                ", manufacturer='" + manufacturer + '\'' +
                ", price=" + price +
                ", clientDevice=" + (clientDevice != null ? clientDevice.getDeviceName() : "null") +
                '}';
    }
}

class ClientDevice {

    private Long id;

    private String deviceName;
    private String deviceType;

    private List<Vehicle> vehicles = new ArrayList<>();

    public ClientDevice() {}

    public ClientDevice(String deviceName, String deviceType) {
        this.deviceName = deviceName;
        this.deviceType = deviceType;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void addVehicle(Vehicle v) {
        if (v != null) {
            v.setClientDevice(this);
            vehicles.add(v);
        }
    }

    @Override
    public String toString() {
        return "ClientDevice{" +
                "deviceName='" + deviceName + '\'' +
                ", deviceType='" + deviceType + '\'' +
                ", vehiclesCount=" + vehicles.size() +
                '}';
    }
}

public class MainApp {

    public static void main(String[] args) {

        ClientDevice device = new ClientDevice("Mobile App", "Android");

        Vehicle v1 = new Vehicle("Car A", "Sedan", "Available", "Sedan", "Toyota", 20000);
        Vehicle v2 = new Vehicle("Bike B", "Sports", "Sold", "Bike", "Yamaha", 15000);

        device.addVehicle(v1);
        device.addVehicle(v2);

        System.out.println(device);
        System.out.println(v1);
        System.out.println(v2);
    }
}