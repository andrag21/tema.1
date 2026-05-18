void main() {
//    Vehicle[] vehicles=new Vehicle[3];
//    vehicles[0]=new Car("bmw", 220);
//    vehicles[1]=new Motorcycle("yamaha", 180);
//    vehicles[2]=new Truck("volvo", 85);
//
//    for(Vehicle v: vehicles)
//    {
//        v.move();
//    }
//
//    Car c1=new Car("bmv", 220);
//    Car c2=new Car("bmv", 220);
//    System.out.println(c1.equals(c2));

    Garage g = new Garage(10);
    Car c1 = new Car("BMW",220,
            "C1",5000,false,4);
    Car c2 = new Car("Audi",210,
            "C2",12000,false,2);
    Motorcycle m1 = new Motorcycle(
            "Yamaha",180,
            "M1",3000,
            false,true);
    Motorcycle m2 = new Motorcycle(
            "Suzuki",170,
            "M2",7000,
            false,false);
    Truck t1 = new Truck(
            "Volvo",140,
            "T1",16000,
            false,5000);

    g.add(c1);
    g.add(c2);
    g.add(m1);
    g.add(m2);
    g.add(t1);

    g.rentById("C1");
    g.rentById("M1");

    System.out.println("Available vehicles:");
    g.printAvailable();

    System.out.println();

    System.out.println("Vehicles needing service:");
    g.printNeedsService();

    System.out.println();

    System.out.println("Rental estimate:");
    g.printRentalEstimate("T1",5);

    System.out.println();

    g.returnById("C1",300);

    System.out.println("Mileage after return:");
    System.out.println(c1.getMileage());

}