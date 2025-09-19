package Room;

import java.util.Scanner;

public class MeetingRoom extends Room{
    private int capacity;
    public MeetingRoom(String id, String name, double baseCost, int capacity) {
        super(id, name, baseCost);
        this.capacity = capacity;
    }


    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public void addRoom() {
        Scanner sc = new Scanner(System.in);
        System.out.println("MEETING ROOM:");
        super.addRoom();
        System.out.print("Enter capacity: ");
        setCapacity(sc.nextInt());
    }

    @Override
    public void displayDetails() {
        System.out.println("MEETING ROOM:");
        super.displayDetails();
        System.out.println("Enter capacity: " + getCapacity());
    }

    @Override
    public void update() {
        Scanner sc = new Scanner(System.in);
        System.out.println("MEETING ROOM:");
        super.update();
        System.out.print("Upate capacity: ");
        setCapacity(sc.nextInt());
    }

    @Override
    public double calculateCost() {
        if (getCapacity() > 50)
        return super.calculateCost() * 1.2;
        else return super.calculateCost();
    }


}
