import java.util.concurrent.Callable;

public class Car extends Vehicle{

    private int doors;

    public Car() {
    }

    public Car(String brand, double speed, String id, int mileage, boolean rented, int doors) {
        super(brand, speed, id, mileage, rented);
        this.doors = doors;
    }

    public Car(String brand, double speed, String id, int mileage, boolean rented) {
        super(brand, speed, id, mileage,rented);
    }

    public Car(String brand, double speed) {
        super(brand, speed);
    }

    public int getDoors() {
        return doors;
    }

    public void setDoors(int doors) {
        this.doors = doors;
    }

    @Override
    public void move() {
        System.out.println("Car is driving");

    }

    @Override
    public boolean needsService() {
        return getMileage()>=10000;
    }

    @Override
    public double rentalPrice(int days) {
        double price=50*days;
        if(doors>=4)
        {
            price=price+price*0.10;
        }
        return price;
    }

    @Override
    public boolean equals(Object obj) {
        if(this==obj)
        {
            return true;
        }
        if(obj==null||getClass()!=obj.getClass())
        {
            return false;
        }
        Car c=(Car) obj;
        return this.getBrand().equals(c.getBrand()) && this.getSpeed()==c.getSpeed();
    }
}
