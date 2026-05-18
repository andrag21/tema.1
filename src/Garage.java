public class Garage {

    private Vehicle[] fleet;
    private int size;

    public Garage(int capacity) {
        fleet=new Vehicle[capacity];
        size=0;
    }

    public void add(Vehicle v)
    {
        if(size==fleet.length)
        {
            throw new RuntimeException("garage is full");
        }
        for(int i=0;i<size;i++)
        {
            if(fleet[i].getId().equals(v.getId()))
            {
                throw new RuntimeException("duplicate id");
            }
        }
        fleet[size]=v;
        size++;
    }

    public Vehicle findById(String id)
    {
        for(int i=0;i<size;i++)
        {
            if(fleet[i].getId().equals(id))
            {
                return fleet[i];
            }
        }
        return null;
    }

    public void rentById(String id)
    {
        Vehicle v=findById(id);
        if(v==null)
        {
            throw new RuntimeException("vehicle not found");
        }
        v.rent();
    }

    public void returnById(String id, int drivenKm)
    {
        Vehicle v=findById(id);
        if(v==null)
        {
            throw new RuntimeException("vehicle not found");
        }
        v.returnVehicle(drivenKm);
    }

    public void printAvailable()
    {
        for(int i=0;i<size;i++)
        {
            if(!fleet[i].isRented())
            {
                System.out.println(fleet[i].getBrand());
            }
        }
    }

    public void printNeedsService()
    {
        for(int i=0;i<size;i++)
        {
            if(fleet[i].needsService())
            {
                System.out.println(fleet[i].getBrand());
            }
        }
    }

    public void printRentalEstimate(String id, int days)
    {
        Vehicle v=findById(id);
        if(v==null)
        {
            throw new RuntimeException("vehicle not found");
        }
        System.out.println(v.rentalPrice(days));
    }
}
