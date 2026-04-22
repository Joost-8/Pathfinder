package game;
import java.awt.*;





public class Node {
    private int row, col;
    private Node previous;
    private double distance;
    private double fCost, hCost, gCost;
    private NodeState nodeState;



    public Node(int row, int col) {
        nodeState = NodeState.EMPTY;
        this.row = row;
        this.col = col;


    }

    //Setters

    public void setNodeState(NodeState nodeState) {
        this.nodeState = nodeState;

    }

    public void setPrevious(Node previous) {
        this.previous = previous;
    }

    //Getters

    public NodeState getNodeState() {
        return this.nodeState;
    }

    public Node getPrevious() {
        return this.previous;
    }

    public int getRow() {
        return this.row;
    }

    public int getCol() {
        return this.col;
    }


    public void draw(Graphics g, int cellSize) {
        
        int x = this.col * cellSize;
        int y = this.row * cellSize;

        g.setColor(nodeState.getColor());
        g.fillRect(x, y, cellSize, cellSize);
        
        g.setColor(Color.GRAY);
        g.drawRect(x, y, cellSize, cellSize);
    }


}