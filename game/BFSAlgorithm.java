package game;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Queue;


public class BFSAlgorithm implements Algorithm{
    private Queue<Node> queue;
    private Node[][] grid;
    private List<Node> visitedOrder;
    private List<Node> shortestPath;
    private Node endNode;
    
    
    
    public BFSAlgorithm() {
        queue = new LinkedList<>();
        visitedOrder = new ArrayList<>();
        shortestPath = new ArrayList<Node>();
    }

    public void setEndNode(Node endNode) {
        this.endNode = endNode;
    }
   
   
   @Override
    public void run(Node startNode, Node endNode, Node[][] grid) {
        if (startNode == null || endNode == null) {return;}
        queue.clear();
        visitedOrder.clear();
        shortestPath.clear();
        setGrid(grid);
        setEndNode(endNode);
        startNode.setPrevious(null);
        startNode.setNodeState(NodeState.VISITED);
        visitedOrder.add(startNode);
        queue.add(startNode);

        boolean reachedEndNode = false;


        while (!queue.isEmpty()) {
            Node current = queue.poll();

            // defensive: skip null elements if any
            if (current == null) { 
                continue;
            }

            if (reachedEndNode) {break;}

            if (current == endNode) {break;}

            int row = current.getRow();
            int col = current.getCol();

            List<Node> neighbours = getNeighbours(row, col);

            for (Node neighbour : neighbours) {
                if (neighbour == null) continue;
                boolean condition = neighbour.getNodeState() != NodeState.WALL && neighbour.getNodeState() != NodeState.VISITED;
                if (!condition) { continue; }

                neighbour.setPrevious(current);
                queue.add(neighbour);
                visitedOrder.add(neighbour);

                if (neighbour.getNodeState() == NodeState.END) {
                    // ensure endNode field points to the grid instance and has previous set
                    this.endNode = grid[neighbour.getRow()][neighbour.getCol()];
                    this.endNode.setPrevious(current);
                    reachedEndNode = true;
                    break;
                }
                neighbour.setNodeState(NodeState.VISITED);

            }

        }

        System.out.println(visitedOrder.size());

    }


    public boolean isInBound(int row, int col) {
        return row >= 0 && row < grid.length && col >= 0 && col < grid[0].length;
    }

    public List<Node> getNeighbours(int row, int col) {
        List<Node> neighbours = new ArrayList<>();

        int[] nRows = {-1, 0, 1, 0};
        int[] nCOls = {0, 1, 0, -1};

        

        for (int i = 0; i < 4; i++) {
            int nr = row + nRows[i];
            int nc = col + nCOls[i];

            if (!isInBound(nr, nc)) {continue;}

            neighbours.add(grid[nr][nc]);
        }

        return neighbours;

    }
    
    public void setGrid(Node[][] grid) {
        this.grid = grid;
    }
    
    
    
    @Override
    public List<Node> getVisitedOrder() {
        return this.visitedOrder;
    }
    
    
    @Override
    public List<Node> getShortestPath() {
        shortestPath.clear(); // always clear previous result

        Node current = grid[endNode.getRow()][endNode.getCol()];

        if (current.getPrevious() == null) {
            return shortestPath; // no path found
        }

        while (current != null && current.getNodeState() != NodeState.START) {
            shortestPath.add(current);
            current = current.getPrevious();
        }

        Collections.reverse(shortestPath);
        return shortestPath;
    }
}