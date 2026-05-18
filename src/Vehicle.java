import java.util.Objects;

public abstract class Vehicle {
    private String brand;
    private double speed;

    private String id;
    private int mileage;
    private boolean rented;

    public Vehicle() {
    }

    public Vehicle(String brand, double speed) {
        this.brand = brand;
        this.speed = speed;
    }

    public Vehicle(String brand, double speed, String id, int mileage, boolean rented) {
        this.brand = brand;
        this.speed = speed;
        this.id=id;
        this.mileage=mileage;
        this.rented=rented;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public abstract void move();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public boolean isRented() {
        return rented;
    }

    public void setRented(boolean rented) {
        this.rented = rented;
    }

    public void rent()
    {
        if(rented)
        {
            throw new RuntimeException("vehicle already rented");
        }
        rented=true;
    }

    public void returnVehicle(int drivenKm)
    {
        if(!rented)
        {
            throw new RuntimeException("vehicle is not rented");
        }
        if(drivenKm<=0)
        {
            throw new RuntimeException("invalid km");
        }
        mileage+=drivenKm;
        rented=false;
    }

    public abstract boolean needsService();

    public abstract double rentalPrice(int days);
}

