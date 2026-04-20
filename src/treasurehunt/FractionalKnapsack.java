package treasurehunt;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class FractionalKnapsack {
    
    public static class FractionalItemInfo {
        public TreasureItem item;
        public double fraction;
        public double valueTaken;
        
        public FractionalItemInfo(TreasureItem item, double fraction, double valueTaken) {
            this.item = item;
            this.fraction = fraction;
            this.valueTaken = valueTaken;
        }
        
        @Override
        public String toString() {
            if (fraction == 1.0) return item.getId() + " (Full, P:" + valueTaken + "k Rs.)";
            return item.getId() + " (" + String.format("%.2f", fraction * 100) + "%, P:" + String.format("%.2f", valueTaken) + "k Rs.)";
        }
    }

    public static class FractionalResult {
        public double maxValue;
        public List<FractionalItemInfo> selectedItems;
        public FractionalResult(double maxValue, List<FractionalItemInfo> selectedItems) {
            this.maxValue = maxValue;
            this.selectedItems = selectedItems;
        }
    }

    public static FractionalResult solve(List<TreasureItem> items, int capacity) {
        List<TreasureItem> sortedItems = new ArrayList<>(items);
        sortedItems.sort((a, b) -> Double.compare(b.getPrice() / b.getWeight(), a.getPrice() / a.getWeight()));

        double totalValue = 0.0;
        int currentWeight = 0;
        List<FractionalItemInfo> selected = new ArrayList<>();

        for (TreasureItem item : sortedItems) {
            if (currentWeight + item.getWeight() <= capacity) {
                currentWeight += item.getWeight();
                totalValue += item.getPrice();
                selected.add(new FractionalItemInfo(item, 1.0, item.getPrice()));
            } else {
                int remain = capacity - currentWeight;
                double fraction = (double) remain / item.getWeight();
                double value = item.getPrice() * fraction;
                totalValue += value;
                selected.add(new FractionalItemInfo(item, fraction, value));
                break;
            }
        }

        return new FractionalResult(totalValue, selected);
    }
}
