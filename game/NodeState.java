package game;
import java.awt.Color;

public enum NodeState {
    
    EMPTY(Color.WHITE, true),
    WALL(Color.BLACK, false),
    START(Color.GREEN, true),
    END(Color.RED, true),
    VISITED(Color.WHITE, true),
    PATH(Color.BLUE, true),
    ANIME(Color.YELLOW, true);


    private final Color color;
    private final boolean traversable;

    NodeState(Color color, boolean traversable) {
        this.color = color;
        this.traversable = traversable;
    }


    public Color getColor() {
        return color;
    }

    public boolean isTraversable() {
        return this.traversable;
    }



}
