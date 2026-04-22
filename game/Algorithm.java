package game;
import java.util.List;



public interface Algorithm {
    void run(Node startNode, Node endNode, Node[][] grid);
    List<Node> getVisitedOrder();
    List<Node> getShortestPath();
}

