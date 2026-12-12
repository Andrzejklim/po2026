package agh.po.symulator;

import static org.junit.Assert.*;

public class EngineTest {

    @org.junit.Test
    public void startEngine() {
        Engine engine = new Engine();
        engine.startEngine();

        int result = engine.getRevs();
        assertEquals(800, result);
    }

    @org.junit.Test
    public void increaseRevs() {
        Engine engine = new Engine();
        engine.startEngine();
        engine.increaseRevs();
        engine.increaseRevs();
        engine.increaseRevs();
        assertEquals(1100, engine.getRevs());
    }

    @org.junit.Test
    public void maxRevs() {
        Engine engine = new Engine(2000);
        engine.startEngine();

        for(int i = 0; i < 13 ; i++){
            engine.increaseRevs();
        }
        assertEquals(2000, engine.getRevs());
    }

    @org.junit.Test
    public void stopEngine() {
        Engine engine = new Engine();
        engine.startEngine();
        for(int i = 0; i < 12 ; i++){
            engine.increaseRevs();
        }
        engine.stopEngine();
        assertEquals(0, engine.getRevs());
    }

    @org.junit.Test
    public void minRevs() {
        Engine engine = new Engine(2000);
        engine.startEngine();
        engine.increaseRevs();
        engine.decreaseRevs();
        engine.decreaseRevs();
        assertEquals(800, engine.getRevs());
    }

}
