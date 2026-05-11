package com.pluralsight;

public class App{
    public static void main(String[] args) {
        Car someCar = new Car("black",2,4,5);
        someCar.setColor("Red");
        someCar.setFuelCapacity(3);


        Hovercraft someHovercraft = new Hovercraft("black",2,4,5);
        someHovercraft.setColor("blue");
        someHovercraft.setFuelCapacity(2);

        Moped someMoped = new Moped("black",2,4,5);
        someMoped.setColor("green");
        someMoped.setFuelCapacity(1);

        SemiTruck someSemiTruck = new SemiTruck("black",2,4,5);
        someSemiTruck.setColor("Yellow");
        someSemiTruck.setFuelCapacity(5);

        //Car details displayed
        System.out.println("Car details");
        System.out.println("The car color is " + someCar.getColor());
        System.out.println("The car's Fuel Capacity is " + someCar.getFuelCapacity());
        System.out.println("The car's Cargo Capacity is " + someCar.getCargoCapacity());
        System.out.println("The car's number of passengers is " + someCar.getNumberOfPassengers());
        System.out.println(" ");

        //Hovercraft details displayed
        System.out.println("Hovercraft details");
        System.out.println("The Hovercraft color is " + someHovercraft.getColor());
        System.out.println("The Hovercraft's Fuel Capacity is " + someHovercraft.getFuelCapacity());
        System.out.println("The Hovercraft's Cargo Capacity is " + someHovercraft.getCargoCapacity());
        System.out.println("The Hovercraft's number of passengers is " + someHovercraft.getNumberOfPassengers());
        System.out.println(" ");

        //Moped details displayed
        System.out.println("Moped details");
        System.out.println("The Moped color is " + someMoped.getColor());
        System.out.println("The Moped's Fuel Capacity is " + someMoped.getFuelCapacity());
        System.out.println("The Moped's Cargo Capacity is " + someMoped.getCargoCapacity());
        System.out.println("The Moped's number of passengers is " + someMoped.getNumberOfPassengers());
        System.out.println(" ");

        //Semi Truck details displayed
        System.out.println("Semi Truck details");
        System.out.println("The Semi Truck color is " + someSemiTruck.getColor());
        System.out.println("The Semi Truck's Fuel Capacity is " + someSemiTruck.getFuelCapacity());
        System.out.println("The Semi Truck's Cargo Capacity is " + someSemiTruck.getCargoCapacity());
        System.out.println("The Semi Truck's number of passengers is " + someSemiTruck.getNumberOfPassengers());
        System.out.println(" ");
    }


}
