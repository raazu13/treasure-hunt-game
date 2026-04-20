package treasurehunt;

import java.util.ArrayList;
import java.util.List;

public class Hunter {
    private String name;
    private Node destination;
    private List<Node> path;
    private int magicBagCapacity;
    private double totalDistance;
    private double fuelCost; // distance * 40
    private double foodCost; // nodes * 100
    private List<String> itemsPicked; // description of picked items
    private double totalItemPrice;
    private double profit;

    public Hunter(String name) {
        this.name = name;
        this.path = new ArrayList<>();
        this.itemsPicked = new ArrayList<>();
    }

    public String getName() { return name; }
    public Node getDestination() { return destination; }
    public void setDestination(Node destination) { this.destination = destination; }
    public List<Node> getPath() { return path; }
    public void setPath(List<Node> path) { this.path = path; }
    public int getMagicBagCapacity() { return magicBagCapacity; }
    public void setMagicBagCapacity(int cap) { this.magicBagCapacity = cap; }
    public double getTotalDistance() { return totalDistance; }
    public void setTotalDistance(double dist) { this.totalDistance = dist; }
    public double getFuelCost() { return fuelCost; }
    public void setFuelCost(double fuelCost) { this.fuelCost = fuelCost; }
    public double getFoodCost() { return foodCost; }
    public void setFoodCost(double foodCost) { this.foodCost = foodCost; }
    public List<String> getItemsPicked() { return itemsPicked; }
    public void setItemsPicked(List<String> items) { this.itemsPicked = items; }
    public double getTotalItemPrice() { return totalItemPrice; }
    public void setTotalItemPrice(double price) { this.totalItemPrice = price; }
    public double getProfit() { return profit; }
    public void setProfit(double profit) { this.profit = profit; }
}
