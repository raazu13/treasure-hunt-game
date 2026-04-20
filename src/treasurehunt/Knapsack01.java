package treasurehunt;

import java.util.ArrayList;
import java.util.List;

public class Knapsack01 {
    
    public static class KnapsackResult {
        public double maxValue;
        public List<TreasureItem> selectedItems;
        public KnapsackResult(double maxValue, List<TreasureItem> selectedItems) {
            this.maxValue = maxValue;
            this.selectedItems = selectedItems;
        }
    }

    public static KnapsackResult solve(List<TreasureItem> items, int capacity) {
        int n = items.size();
        double[][] dp = new double[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {
            TreasureItem item = items.get(i - 1);
            for (int w = 1; w <= capacity; w++) {
                if (item.getWeight() <= w) {
                    dp[i][w] = Math.max(item.getPrice() + dp[i - 1][w - item.getWeight()], dp[i - 1][w]);
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        double maxValue = dp[n][capacity];
        List<TreasureItem> selectedItems = new ArrayList<>();
        int w = capacity;
        for (int i = n; i > 0 && maxValue > 0; i--) {
            if (maxValue != dp[i - 1][w]) { // This item was included
                TreasureItem item = items.get(i - 1);
                selectedItems.add(item);
                maxValue -= item.getPrice();
                w -= item.getWeight();
            }
        }

        return new KnapsackResult(dp[n][capacity], selectedItems);
    }
}
