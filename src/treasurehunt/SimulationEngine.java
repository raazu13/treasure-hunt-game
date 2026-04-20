package treasurehunt;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SimulationEngine {
    private Graph graph;
    private Node source;
    private Node cave;
    private Node mountain;
    private Node seaFloor;
    private List<Hunter> hunters;
    private Hunter winner;

    public SimulationEngine(Graph graph, Node source, Node cave, Node mountain, Node seaFloor) {
        this.graph = graph;
        this.source = source;
        this.cave = cave;
        this.mountain = mountain;
        this.seaFloor = seaFloor;
        this.hunters = new ArrayList<>();
        this.hunters.add(new Hunter("Luffy"));
        this.hunters.add(new Hunter("Law"));
        this.hunters.add(new Hunter("Blackbeard"));
    }

    public void runSimulation() {
        // 1. Randomly assign destinations
        List<Node> destinations = new ArrayList<>();
        destinations.add(cave);
        destinations.add(mountain);
        destinations.add(seaFloor);
        Collections.shuffle(destinations);

        for (int i = 0; i < hunters.size(); i++) {
            hunters.get(i).setDestination(destinations.get(i));
        }

        // 2. Compute logic for each hunter
        for (Hunter hunter : hunters) {
            PathFinder.PathResult result = PathFinder.findShortestPath(graph, source, hunter.getDestination());
            if (result == null) {
                // Cannot reach destination
                hunter.setProfit(-9999999.0);
                continue;
            }
            
            hunter.setPath(result.path);
            hunter.setTotalDistance(result.totalDistance);
            hunter.setFuelCost(result.totalDistance * 40.0);
            
            // Food cost: 100 Rs per node in path.
            hunter.setFoodCost(result.path.size() * 100.0);
            
            // Bag capacity from predecessor
            if (result.predecessor != null) {
                hunter.setMagicBagCapacity(result.predecessor.getBagCapacity());
            } else {
                hunter.setMagicBagCapacity(0); // If destination is source itself
            }
            
            // Solve knapsack
            solveKnapsackForHunter(hunter);
            
            // Calculate final profit
            hunter.setProfit(hunter.getTotalItemPrice() - hunter.getFuelCost() - hunter.getFoodCost());
        }

        // 3. Determine Winner
        if (!hunters.isEmpty()) {
            winner = hunters.get(0);
            for (Hunter h : hunters) {
                if (h.getProfit() > winner.getProfit()) {
                    winner = h;
                }
            }
        }
    }

    private void solveKnapsackForHunter(Hunter hunter) {
        Node dest = hunter.getDestination();
        int cap = hunter.getMagicBagCapacity();
        List<String> picked = new ArrayList<>();
        double totalPriceInThousands = 0.0;
        
        if (dest == cave) {
            Knapsack01.KnapsackResult result = Knapsack01.solve(TreasureData.getCaveItems(), cap);
            for (TreasureItem item : result.selectedItems) {
                picked.add(item.toString());
            }
            totalPriceInThousands = result.maxValue;
        } else if (dest == mountain) {
            Knapsack01.KnapsackResult result = Knapsack01.solve(TreasureData.getMountainItems(), cap);
            for (TreasureItem item : result.selectedItems) {
                picked.add(item.toString());
            }
            totalPriceInThousands = result.maxValue;
        } else if (dest == seaFloor) {
            FractionalKnapsack.FractionalResult result = FractionalKnapsack.solve(TreasureData.getSeaFloorItems(), cap);
            for (FractionalKnapsack.FractionalItemInfo info : result.selectedItems) {
                picked.add(info.toString());
            }
            totalPriceInThousands = result.maxValue;
        }
        
        hunter.setItemsPicked(picked);
        hunter.setTotalItemPrice(totalPriceInThousands * 1000.0); // Converted from thousand Rs to absolute Rs
    }

    public List<Hunter> getHunters() { return hunters; }
    public Hunter getWinner() { return winner; }
}
