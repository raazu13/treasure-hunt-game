
package treasurehunt;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TreasureHuntGUI extends JFrame {
    private GraphPanel graphPanel;
    private Graph graph;
    
    public TreasureHuntGUI() {
        setTitle("Treasure Hunt Simulation Game");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        graph = new Graph();
        graphPanel = new GraphPanel(graph);
        add(graphPanel, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel();
        JButton runBtn = new JButton("Run Simulation");
        JButton clearBtn = new JButton("Clear Graph");
        
        controlPanel.add(new JLabel("Controls: Left Click to add Node. Drag between nodes to add Edge. Right Click Node/Edge for Menu."));
        controlPanel.add(runBtn);
        controlPanel.add(clearBtn);
        
        add(controlPanel, BorderLayout.SOUTH);
        
        clearBtn.addActionListener(e -> {
            graph.clear();
            graphPanel.resetSpecialNodes();
            graphPanel.repaint();
        });

        runBtn.addActionListener(e -> runSimulation());
    }

    private void runSimulation() {
        Node source = graphPanel.getSourceNode();
        Node cave = graphPanel.getCaveNode();
        Node mountain = graphPanel.getMountainNode();
        Node seaFloor = graphPanel.getSeaFloorNode();
        
        if (source == null || cave == null || mountain == null || seaFloor == null) {
            JOptionPane.showMessageDialog(this, "Please ensure East-Blue, Cave, Mountain, and Sea-Floor are all marked on the graph.");
            return;
        }

        SimulationEngine engine = new SimulationEngine(graph, source, cave, mountain, seaFloor);
        engine.runSimulation();
        
        // Show Results
        showResultsDialog(engine.getHunters(), engine.getWinner());
    }

    private void showResultsDialog(List<Hunter> hunters, Hunter winner) {
        JDialog dialog = new JDialog(this, "Simulation Results", true);
        dialog.setSize(600, 500);
        dialog.setLayout(new BorderLayout());

        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("           TREASURE HUNT RESULTS         \n");
        sb.append("=========================================\n\n");
        sb.append("WINNER: ").append(winner != null ? winner.getName() : "None").append("!!!\n\n");
        
        for (Hunter h : hunters) {
            sb.append("Hunter: ").append(h.getName()).append("\n");
            sb.append("Assigned Destination: ").append(h.getDestination().getName()).append("\n");
            
            if (h.getProfit() == -9999999.0) {
                sb.append("Path: NO VALID PATH FROM EAST-BLUE\n");
            } else {
                sb.append("Path: ");
                for (int i = 0; i < h.getPath().size(); i++) {
                    sb.append(h.getPath().get(i).getName());
                    if (i < h.getPath().size() - 1) sb.append(" -> ");
                }
                sb.append("\n");
                sb.append("Total Travel Distance: ").append(h.getTotalDistance()).append(" km\n");
                sb.append("Fuel Expenses: Rs. ").append(h.getFuelCost()).append("\n");
                sb.append("Food Expenses: Rs. ").append(h.getFoodCost()).append("\n");
                sb.append("Magic Bag Capacity (at predecessor): ").append(h.getMagicBagCapacity()).append(" kg\n");
                
                sb.append("Items picked: ").append(h.getItemsPicked().isEmpty() ? "None" : "").append("\n");
                for (String itemStr : h.getItemsPicked()) {
                    sb.append("  - ").append(itemStr).append("\n");
                }
                sb.append("Total Item Price: Rs. ").append(h.getTotalItemPrice()).append("\n");
                sb.append("TOTAL PROFIT: Rs. ").append(h.getProfit()).append("\n");
            }
            sb.append("-----------------------------------------\n");
        }
        
        textArea.setText(sb.toString());
        textArea.setCaretPosition(0);
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        dialog.add(scrollPane, BorderLayout.CENTER);

        JButton okBtn = new JButton("Close");
        okBtn.addActionListener(e -> dialog.dispose());
        JPanel bp = new JPanel();
        bp.add(okBtn);
        dialog.add(bp, BorderLayout.SOUTH);

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } 
        catch (Exception ignored) {}
        
        SwingUtilities.invokeLater(() -> {
            TreasureHuntGUI frame = new TreasureHuntGUI();
            frame.setVisible(true);
        });
    }
}
