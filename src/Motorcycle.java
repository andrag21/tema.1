public class Motorcycle extends Vehicle{

    private boolean hasSidecar;

    public Motorcycle() {
    }

    public Motorcycle(String brand, double speed, String id, int mileage, boolean rented, boolean hasSidecar) {
        super(brand, speed, id, mileage, rented);
        this.hasSidecar = hasSidecar;
    }

    public Motorcycle(String brand, double speed) {
        super(brand, speed);
    }

    public Motorcycle(String brand, double speed, String id, int mileage, boolean rented) {
        super(brand, speed, id, mileage,rented);
    }

    public boolean isHasSidecar() {
        return hasSidecar;
    }

    public void setHasSidecar(boolean hasSidecar) {
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void move() {
        System.out.println("Motorcycle is moving");

    }

    @Override
    public boolean needsService() {
        return getMileage()>=6000;
    }

    @Override
    public double rentalPrice(int days) {
        double price=30*days;
        if(hasSidecar)
        {
            price+=15*days;
        }
        return price;
    }


}
