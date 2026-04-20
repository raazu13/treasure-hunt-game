package treasurehunt;

import java.util.Random;

public class Node {
    private String id;
    private String name;
    private int bagCapacity;
    private NodeType type;
    private int x;
    private int y;

    public Node(String id, int x, int y) {
        this.id = id;
        this.name = id; // Initially name is alphabetically assigned e.g. "A"
        this.x = x;
        this.y = y;
        this.type = NodeType.NORMAL;
        Random rand = new Random();
        this.bagCapacity = 20 + rand.nextInt(6); // 20 to 25
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getBagCapacity() { return bagCapacity; }
    public void setBagCapacity(int bagCapacity) { this.bagCapacity = bagCapacity; }
    public NodeType getType() { return type; }
    
    public void setType(NodeType type) {
        this.type = type;
        if (type == NodeType.SOURCE) {
            this.name = "East-Blue";
            this.bagCapacity = 0;
        } else if (type == NodeType.CAVE) {
            this.name = "Cave";
            this.bagCapacity = 0;
        } else if (type == NodeType.MOUNTAIN) {
            this.name = "Mountain-Top";
            this.bagCapacity = 0;
        } else if (type == NodeType.SEA_FLOOR) {
            this.name = "Sea-Floor";
            this.bagCapacity = 0;
        }
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
    
    @Override
    public String toString() {
        return name + (type == NodeType.NORMAL ? " (" + bagCapacity + "kg)" : "");
    }
}
