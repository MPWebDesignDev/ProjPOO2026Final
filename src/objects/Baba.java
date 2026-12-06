package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Baba extends Characters {

    private String direction = "r";

    public Baba(Point2D position) {
        super("baba", position);
    }

    @Override
    public String getName() {
        return "baba-" + direction;
    }

    @Override
    public int getLayer() {
        return 25;
    }

    @Override
    public boolean canMove(BoxRules rules) {
        return true;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    @Override
    public void turn(Direction d) {
        if (d != null) {
            this.direction = d.name().substring(0, 1).toLowerCase();
        }
    }
}