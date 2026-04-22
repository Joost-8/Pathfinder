package game;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import java.awt.*;

public class GridPanel extends JPanel {
    
    private final int rows = 30;
    private final int cols = 30;
    private final int cellSize = 20;
    private Node startNode;
    private Node endNode;

    private Node[][] grid;
    private int currentStep;


    public GridPanel() {
        grid = new Node[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = new Node(i, j);
            }
        }

        this.startNode = null;
        this.endNode = null;

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int row = e.getY() / cellSize;
                int col = e.getX() / cellSize;
                boolean inBounds = row >= 0 && row < grid.length && col >= 0 && col < grid[0].length;

                if (!inBounds) {return;}
                    Node node = grid[row][col];
                    boolean isStartOrEndNode = node.getNodeState() == NodeState.START || node.getNodeState() == NodeState.END;

                if (isStartOrEndNode && SwingUtilities.isLeftMouseButton(e)) {return;}

                if (e.isControlDown() && SwingUtilities.isLeftMouseButton(e)) {
                    
                    if (startNode == null) { 
                        node.setNodeState(NodeState.START);
                        GridPanel.this.startNode = node;

                    } else {
                        GridPanel.this.startNode.setNodeState(NodeState.EMPTY);
                        node.setNodeState(NodeState.START);
                        GridPanel.this.startNode = node;
                    }
            
                } else if (e.isShiftDown() && SwingUtilities.isLeftMouseButton(e)) {

                    if (endNode == null) {
                        node.setNodeState(NodeState.END); 
                        GridPanel.this.endNode = node;

                    } else {
                        GridPanel.this.endNode.setNodeState(NodeState.EMPTY);
                        node.setNodeState(NodeState.END);
                        GridPanel.this.endNode = node;
                    }
                
                
                } else if (SwingUtilities.isLeftMouseButton(e)) {
                        if (node.getNodeState() == NodeState.EMPTY) {
                            node.setNodeState(NodeState.WALL);
                        } else {
                            node.setNodeState(NodeState.EMPTY);
                        }    
                    
                
                } /**else if (SwingUtilities.isRightMouseButton(e)) {
                    if (node.getNodeState() == NodeState.EMPTY) {
                        node.setNodeState(NodeState.WALL);
                    } else {
                        node.setNodeState(NodeState.EMPTY);
                    }
                    
                }*/
                repaint();   
            }

            
        });
    }


    public Node getNode(int row, int col) {
        return grid[row][col];
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Node[] row : grid) {
            for (Node node : row) {
                node.draw(g, cellSize);
            }
        }
    }

    public boolean checkIntialConditions() {

        if (startNode != null && endNode != null) {
            return true;
        }
        return false;

    }

    public Node getStartNode() {
        return this.startNode;
    }

    public Node getEndNode() {
        return this.endNode;
    }

    public Node[][] getGrid() {
        return this.grid;
    }


    public void animateAlgorithm(List<Node> visitedOrder, List<Node> shortestPath) {
        this.currentStep = 0;
        Timer timer = new Timer(50, event -> {
            
            if (currentStep < visitedOrder.size()) {
                Node node = visitedOrder.get(currentStep);
                node.setNodeState(NodeState.ANIME);
                currentStep++;
                repaint();
            } else {
                for (Node node : shortestPath) {
                    node.setNodeState(NodeState.PATH);
                    repaint();
                }
                ((Timer)event.getSource()).stop();
            }
        });

        timer.start();

    }

}
