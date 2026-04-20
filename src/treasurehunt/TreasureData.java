

package treasurehunt;

import java.util.ArrayList;
import java.util.List;

public class TreasureData {
    public static List<TreasureItem> getCaveItems() {
        List<TreasureItem> items = new ArrayList<>();
        items.add(new TreasureItem("A1", 2, 5));
        items.add(new TreasureItem("B1", 3, 7));
        items.add(new TreasureItem("C1", 7, 10));
        items.add(new TreasureItem("D1", 8, 14));
        items.add(new TreasureItem("E1", 7, 19));
        items.add(new TreasureItem("F1", 2, 4));
        items.add(new TreasureItem("G1", 4, 9));
        items.add(new TreasureItem("H1", 3, 10));
        items.add(new TreasureItem("I1", 9, 23));
        items.add(new TreasureItem("J1", 2, 2));
        return items;
    }

    public static List<TreasureItem> getMountainItems() {
        List<TreasureItem> items = new ArrayList<>();
        items.add(new TreasureItem("A2", 5, 15));
        items.add(new TreasureItem("B2", 4, 9));
        items.add(new TreasureItem("C2", 6, 19));
        items.add(new TreasureItem("D2", 9, 34));
        items.add(new TreasureItem("E2", 7, 19));
        items.add(new TreasureItem("F2", 3, 10));
        items.add(new TreasureItem("G2", 2, 7));
        items.add(new TreasureItem("H2", 1, 13));
        items.add(new TreasureItem("I2", 10, 29));
        items.add(new TreasureItem("J2", 12, 40));
        return items;
    }

    public static List<TreasureItem> getSeaFloorItems() {
        List<TreasureItem> items = new ArrayList<>();
        items.add(new TreasureItem("A3", 3, 8));
        items.add(new TreasureItem("B3", 2, 4));
        items.add(new TreasureItem("C3", 2, 3));
        items.add(new TreasureItem("D3", 9, 17));
        items.add(new TreasureItem("E3", 11, 28));
        items.add(new TreasureItem("F3", 12, 30));
        items.add(new TreasureItem("G3", 7, 19));
        items.add(new TreasureItem("H3", 8, 21));
        items.add(new TreasureItem("I3", 1, 3));
        items.add(new TreasureItem("J3", 10, 29));
        return items;
    }
}
