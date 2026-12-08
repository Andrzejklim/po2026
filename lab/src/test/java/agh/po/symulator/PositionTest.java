package agh.po.symulator;

import static org.junit.Assert.*;

public class PositionTest {

    @org.junit.Test
    public void goOneIteration(){
        Position position = new Position(0,0);
        Position dest = new Position(3,4);
        Position afterOneMove = new Position(0.6,0.8);
        position.moveBy(0.1, 10, dest);

        assertEquals(afterOneMove.getX(), position.getX(), 0.0001);
        assertEquals(afterOneMove.getY(), position.getY(), 0.0001);

    }

    @org.junit.Test
    public void goToDest(){
        Position position = new Position(0,0);
        Position dest = new Position(3,4);

        while ( position.getX() != dest.getX() || position.getY() != dest.getY()){
            position.moveBy(0.1, 10, dest);
        }

        assertEquals(dest.getX(), position.getX(), 0.0001);
        assertEquals(dest.getY(), position.getY(), 0.0001);

    }

    @org.junit.Test
    public void doesNotOvershootDest(){
        Position position = new Position(0,0);
        Position dest = new Position(3,4);

        // Krok ma długość 10, a odległość do celu wynosi 5.
        position.moveBy(1, 10, dest);

        assertEquals(dest.getX(), position.getX(), 0.0001);
        assertEquals(dest.getY(), position.getY(), 0.0001);
    }


}
