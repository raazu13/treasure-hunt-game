package treasurehunt;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GraphPanel extends JPanel {
    private Graph graph;
    private int nodeCounter = 0;
    
    private Node edgeStartNode = null;
    private Point dragPoint = null;

    private Node sourceNode = null;
    private Node caveNode = null;
    private Node mountainNode = null;
    private Node seaFloorNode = null;

    public GraphPanel(Graph graph) {
        this.graph = graph;
        setBackground(Color.WHITE);
        
        MouseAdapter ma = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (SwingUtilities.isRightMouseButton(e)) {
                    Node clicked = findNodeAt(e.getPoint());
                    if (clicked != null) {
                        showNodeMenu(e, clicked);
                    } else {
                        Edge edgeClicked = findEdgeAt(e.getPoint());
                        if (edgeClicked != null) {
                            showEdgeMenu(e, edgeClicked);
                        }
                    }
                } else if (SwingUtilities.isLeftMouseButton(e)) {
                    Node clicked = findNodeAt(e.getPoint());
                    if (clicked == null) {
                        // Create Node
                        String name = getNextNodeName();
                        Node newNode = new Node(name, e.getX(), e.getY());
                        graph.addNode(newNode);
                        repaint();
                    } else {
                        // Prepare for moving or drawing edge
                        edgeStartNode = clicked;
                    }
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (SwingUtilities.isLeftMouseButton(e) && edgeStartNode != null) {
                    Node endNode = findNodeAt(e.getPoint());
                    if (endNode != null && endNode != edgeStartNode) {
                        // Check if edge already exists, to avoid duplicates (optional, we can just add)
                        String weightStr = JOptionPane.showInputDialog(GraphPanel.this, "Enter edge weight (km):", "1.0");
                        if (weightStr != null) {
                            try {
                                double weight = Double.parseDouble(weightStr);
                                graph.addEdge(new Edge(edgeStartNode, endNode, weight));
                            } catch (NumberFormatException ex) {
                                JOptionPane.showMessageDialog(GraphPanel.this, "Invalid weight.");
                            }
                        }
                    }
                    edgeStartNode = null;
                    dragPoint = null;
                    repaint();
                }
            }
            
            @Override
            public void mouseDragged(MouseEvent e) {
                if (SwingUtilities.isLeftMouseButton(e) && edgeStartNode != null) {
                    dragPoint = e.getPoint();
                    repaint();
                }
            }
        };
        
        addMouseListener(ma);
        addMouseMotionListener(ma);
    }
    
    public void resetSpecialNodes() {
        sourceNode = null;
        caveNode = null;
        mountainNode = null;
        seaFloorNode = null;
        nodeCounter = 0;
    }

    private String getNextNodeName() {
        int index = nodeCounter++;
        if (index < 26) {
            return String.valueOf((char)('A' + index));
        }
        return "N" + index;
    }
    
    private void showNodeMenu(MouseEvent e, Node node) {
        JPopupMenu menu = new JPopupMenu();
        
        JMenuItem mSource = new JMenuItem("Mark as East-Blue (Source)");
        mSource.addActionListener(ev -> setSourceNode(node));
        
        JMenuItem mCave = new JMenuItem("Mark as Cave");
        mCave.addActionListener(ev -> setCaveNode(node));
        
        JMenuItem mMountain = new JMenuItem("Mark as Mountain-Top");
        mMountain.addActionListener(ev -> setMountainNode(node));
        
        JMenuItem mSeaFloor = new JMenuItem("Mark as Sea-Floor");
        mSeaFloor.addActionListener(ev -> setSeaFloorNode(node));

        menu.add(mSource);
        menu.add(mCave);
        menu.add(mMountain);
        menu.add(mSeaFloor);
        menu.show(this, e.getX(), e.getY());
    }

    private void showEdgeMenu(MouseEvent e, Edge edge) {
        JPopupMenu menu = new JPopupMenu();
        JMenuItem mWeight = new JMenuItem("Change Weight");
        mWeight.addActionListener(ev -> {
            String weightStr = JOptionPane.showInputDialog(GraphPanel.this, "Enter new edge weight (km):", edge.getWeight());
            if (weightStr != null) {
                try {
                    double weight = Double.parseDouble(weightStr);
                    edge.setWeight(weight);
                    repaint();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(GraphPanel.this, "Invalid weight.");
                }
            }
        });
        menu.add(mWeight);
        menu.show(this, e.getX(), e.getY());
    }

    private void setSourceNode(Node node) {
        if (sourceNode != null && sourceNode != node) {
            sourceNode.setType(NodeType.NORMAL);
            sourceNode.setName(sourceNode.getId()); 
        }
        sourceNode = node;
        node.setType(NodeType.SOURCE);
        repaint();
    }
    
    private void setCaveNode(Node node) {
        if (caveNode != null && caveNode != node) {
            caveNode.setType(NodeType.NORMAL);
            caveNode.setName(caveNode.getId());
        }
        caveNode = node;
        node.setType(NodeType.CAVE);
        repaint();
    }

    private void setMountainNode(Node node) {
        if (mountainNode != null && mountainNode != node) {
            mountainNode.setType(NodeType.NORMAL);
            mountainNode.setName(mountainNode.getId());
        }
        mountainNode = node;
        node.setType(NodeType.MOUNTAIN);
        repaint();
    }

    private void setSeaFloorNode(Node node) {
        if (seaFloorNode != null && seaFloorNode != node) {
            seaFloorNode.setType(NodeType.NORMAL);
            seaFloorNode.setName(seaFloorNode.getId());
        }
        seaFloorNode = node;
        node.setType(NodeType.SEA_FLOOR);
        repaint();
    }

    public Node getSourceNode() { return sourceNode; }
    public Node getCaveNode() { return caveNode; }
    public Node getMountainNode() { return mountainNode; }
    public Node getSeaFloorNode() { return seaFloorNode; }

    private Node findNodeAt(Point p) {
        for (Node n : graph.getNodes()) {
            if (p.distance(n.getX(), n.getY()) <= 20) {
                return n;
            }
        }
        return null;
    }
    
    private Edge findEdgeAt(Point p) {
        for (Edge e : graph.getEdges()) {
            double dist = ptLineDistSq(e.getSource().getX(), e.getSource().getY(), e.getTarget().getX(), e.getTarget().getY(), p.x, p.y);
            if (dist < 50) return e; 
        }
        return null;
    }

    private double ptLineDistSq(double x1, double y1, double x2, double y2, double px, double py) {
        double l2 = (x2-x1)*(x2-x1) + (y2-y1)*(y2-y1);
        if (l2 == 0) return (px-x1)*(px-x1) + (py-y1)*(py-y1);
        double t = ((px-x1)*(x2-x1) + (py-y1)*(y2-y1)) / l2;
        t = Math.max(0, Math.min(1, t));
        return (px - (x1 + t*(x2-x1)))*(px - (x1 + t*(x2-x1))) + (py - (y1 + t*(y2-y1)))*(py - (y1 + t*(y2-y1)));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (edgeStartNode != null && dragPoint != null) {
            g2.setColor(Color.GRAY);
            g2.drawLine(edgeStartNode.getX(), edgeStartNode.getY(), dragPoint.x, dragPoint.y);
        }

        g2.setStroke(new BasicStroke(2));
        for (Edge e : graph.getEdges()) {
            g2.setColor(Color.BLACK);
            drawArrowEdge(g2, e);
        }

        for (Node n : graph.getNodes()) {
            if (n.getType() == NodeType.SOURCE) g2.setColor(Color.CYAN);
            else if (n.getType() == NodeType.CAVE) g2.setColor(Color.ORANGE);
            else if (n.getType() == NodeType.MOUNTAIN) g2.setColor(Color.LIGHT_GRAY);
            else if (n.getType() == NodeType.SEA_FLOOR) g2.setColor(Color.BLUE);
            else g2.setColor(Color.GREEN);
            
            g2.fillOval(n.getX() - 20, n.getY() - 20, 40, 40);
            g2.setColor(Color.BLACK);
            g2.drawOval(n.getX() - 20, n.getY() - 20, 40, 40);
            
            String label = n.toString();
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(label, n.getX() - fm.stringWidth(label) / 2, n.getY() - 25);
        }
    }

    private void drawArrowEdge(Graphics2D g2, Edge e) {
        int x1 = e.getSource().getX(), y1 = e.getSource().getY();
        int x2 = e.getTarget().getX(), y2 = e.getTarget().getY();

        double angle = Math.atan2(y2 - y1, x2 - x1);
        int nodeRadius = 20;
        int startX = (int) (x1 + nodeRadius * Math.cos(angle));
        int startY = (int) (y1 + nodeRadius * Math.sin(angle));
        int endX = (int) (x2 - nodeRadius * Math.cos(angle));
        int endY = (int) (y2 - nodeRadius * Math.sin(angle));

        g2.drawLine(startX, startY, endX, endY);
        
        int arrowSize = 8;
        int xTop = (int) (endX - arrowSize * Math.cos(angle - Math.PI / 6));
        int yTop = (int) (endY - arrowSize * Math.sin(angle - Math.PI / 6));
        int xBot = (int) (endX - arrowSize * Math.cos(angle + Math.PI / 6));
        int yBot = (int) (endY - arrowSize * Math.sin(angle + Math.PI / 6));
        g2.fillPolygon(new int[]{endX, xTop, xBot}, new int[]{endY, yTop, yBot}, 3);

        int mx = (startX + endX) / 2;
        int my = (startY + endY) / 2;
        g2.setColor(Color.RED);
        g2.drawString(String.valueOf(e.getWeight()), mx, my - 5);
    }
}
