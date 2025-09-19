package Room;

import java.util.Scanner;

public class BedRoom extends Room{
    private int numberOfBeds;
    public BedRoom(String id, String name, double baseCost, int numberOfBeds) {
        super(id, name, baseCost);
        this.numberOfBeds = numberOfBeds;
    }



    @Override
    public void addRoom() {
        Scanner sc = new Scanner(System.in);
        System.out.println("BEDROOM:");
        super.addRoom();
        System.out.print("Enter number of Beds: ");
        setNumberOfBeds(sc.nextInt());
    }

    @Override
    public void displayDetails() {
        System.out.println("BEDROOM:");
        super.displayDetails();
        System.out.println("Enter number of Beds: " + getNumberOfBeds());
    }

    @Override
    public void update() {
        Scanner sc = new Scanner(System.in);
        System.out.println("BEDROOM:");
        super.update();
        System.out.print("Upate capacity: ");
        setNumberOfBeds(sc.nextInt());
    }

    @Override
    public double calculateCost() {
        if (getNumberOfBeds() >= 3)
            return super.calculateCost() * 1.1;
        else return super.calculateCost();
    }

    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    public void setNumberOfBeds(int numberOfBeds) {
        this.numberOfBeds = numberOfBeds;
    }
}
