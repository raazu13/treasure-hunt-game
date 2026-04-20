package treasurehunt;

public class TreasureItem {
    private String id;
    private int weight;
    private double price;

    public TreasureItem(String id, int weight, double price) {
        this.id = id;
        this.weight = weight;
        this.price = price;
    }

    public String getId() { return id; }
    public int getWeight() { return weight; }
    public double getPrice() { return price; }
    
    @Override
    public String toString() {
        return id + " (W:" + weight + "kg, P:" + price + "k Rs.)";
    }
}
