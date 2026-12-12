package agh.po.symulator;

import static org.junit.Assert.*;

public class GearBoxTest {

    @org.junit.Test
    public void upShiftWithClutchPressed() throws Exception {
        Clutch clutch = new Clutch();
        GearBox gearBox = new GearBox(0, clutch);
        clutch.press();

        gearBox.upShift();
        clutch.release();

        assertEquals(1, gearBox.getCurrentGear());
    }

    @org.junit.Test
    public void downShiftWithClutchPressed() throws Exception {
        Clutch clutch = new Clutch();
        GearBox gearBox = new GearBox(3, clutch);
        clutch.press();

        gearBox.downShift();
        clutch.release();


        assertEquals(2, gearBox.getCurrentGear());
    }

    @org.junit.Test
    public void doesNotExceedMaxGear() throws Exception {
        Clutch clutch = new Clutch();
        GearBox gearBox = new GearBox(6, clutch);
        clutch.press();

        gearBox.upShift();
        clutch.release();

        assertEquals(6, gearBox.getCurrentGear());
    }

    @org.junit.Test
    public void doesNotGoBelowNeutral() throws Exception {
        Clutch clutch = new Clutch();
        GearBox gearBox = new GearBox(0, clutch);
        clutch.press();

        gearBox.downShift();
        clutch.release();

        assertEquals(0, gearBox.getCurrentGear());
    }

    @org.junit.Test(expected = Exception.class)
    public void upShiftWithoutClutchThrowsException() throws Exception {
        Clutch clutch = new Clutch();
        GearBox gearBox = new GearBox(3, clutch);

        gearBox.upShift();
        clutch.release();
    }

    @org.junit.Test(expected = Exception.class)
    public void downShiftWithoutClutchThrowsException() throws Exception {
        Clutch clutch = new Clutch();
        GearBox gearBox = new GearBox(3, clutch);

        gearBox.downShift();
        clutch.release();
    }

}
