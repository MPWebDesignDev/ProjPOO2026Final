package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class Characters extends MovableObject {

    private int movesNum = 0;

    public Characters(String name, Point2D position) {
        super(name, position);
    }

    public int getMovesNum() {
        return movesNum;
    }

    @Override
    public boolean move(Direction direction) {
        boolean moved = super.move(direction);
        if (moved) {
            movesNum++;
        }
        return moved;
    }

    public abstract void turn(Direction direction);
}