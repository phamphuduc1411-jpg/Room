package Room;

import java.sql.SQLOutput;
import java.util.Scanner;

public abstract class Room {
    private String id, name;
    private double baseCost;


    public Room(String id, String name, double baseCost) {
        this.id = id;
        this.name = name;
        this.baseCost = baseCost;
    }

    public void addRoom(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Id: ");
        setId(sc.nextLine());
        System.out.print("Enter Name: ");
        setName(sc.nextLine());
        System.out.print("Enter baseCost: ");
        setBaseCost(sc.nextDouble());
    }

    public void update(){
        Scanner sc = new Scanner(System.in);
        System.out.println("ID: " + getId());
        System.out.print("Update Name: ");
        setName(sc.nextLine());
        System.out.print("Update BaseCost: ");
        setBaseCost(sc.nextDouble());
    }

    public void displayDetails(){
        System.out.println("Id:" + getId());
        System.out.println("Name: " + getName());
        System.out.println("BaseCost: " + getBaseCost());
    }

    public double calculateCost() {
        return getBaseCost();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBaseCost() {
        return baseCost;
    }

    public void setBaseCost(double baseCost) {
        this.baseCost = baseCost;
    }
}
