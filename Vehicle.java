public class Vehicle {
    private String model;
    private int year;
    private double pricePerDay;
    private String city;
    private boolean isAvailable;

    public Vehicle(String model, int year, double pricePerDay, String city) {
        this.model = model;
        this.year = year;
        this.pricePerDay = pricePerDay;
        this.city = city;
        this.isAvailable = false;
    }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
    public String getModel() { return model; }
    public int getYear() { return year; }
}
