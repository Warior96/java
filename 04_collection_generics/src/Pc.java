public class Pc {
    private String brand;
    private String model;
    private int year;
    private double screen;
    private double price;

    public Pc(String brand, String model, int year, double screen, double price) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.screen = screen;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Pc [brand=" + brand + ", model=" + model + ", year=" + year + ", screen=" + screen + ", price=" + price
                + "]";
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getScreen() {
        return screen;
    }

    public void setScreen(double screen) {
        this.screen = screen;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

}
