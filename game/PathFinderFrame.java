package game;
import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class PathFinderFrame extends JFrame {

    private GridPanel gridPanel;
    private JPanel header;

    private JButton run;
    private JButton clear;

    private Algorithm algorithm;

    
    public PathFinderFrame() {
        gridPanel = new GridPanel();
        header = new JPanel();

        run = new JButton("run");
        clear = new JButton("clear");

        algorithm = new BFSAlgorithm(); //can change later 

    }

    public void setUp() {

        header.add(run);

        add(gridPanel, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        run.addActionListener(e -> {
            if (!gridPanel.checkIntialConditions()) return;

            Node start = gridPanel.getStartNode();
            Node end = gridPanel.getEndNode();
            Node[][] grid = gridPanel.getGrid();
            BFSAlgorithm algo = new BFSAlgorithm();

            Thread worker = new Thread(() -> {
                // run BFS in background thread
                algo.run(start, end, grid);

                // compute final results AFTER run completes
                List<Node> visited = new ArrayList<>(algo.getVisitedOrder());   // copy for thread-safety
                List<Node> shortest = new ArrayList<>(algo.getShortestPath());  // copy for thread-safety

                // schedule animation on Event Dispatch Thread
                javax.swing.SwingUtilities.invokeLater(() -> {
                    gridPanel.animateAlgorithm(visited, shortest);
                });
            }, "BFS-Worker");
            worker.start();
        
        });

        setSize(750, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }



}
