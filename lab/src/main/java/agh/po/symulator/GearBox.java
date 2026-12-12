package agh.po.symulator;

public class GearBox extends Component {
    private int numOfGears = 6;
    private int currentGear;
    private int currentGearRatio;
    private Clutch clutch;

    public int getCurrentGear(){
        return this.currentGear;
    }

    public int getCurrentGearRatio(){
        return this.currentGearRatio;
    }

    public void upShift() throws Exception {
        // moge zmienic bieg tylko jesli jest wcisniete sprzeglo
        if (clutch.getClutchState()) { // isPressed false || true
            // zmiana biegu o 1
            if (currentGear < numOfGears){
                currentGear += 1;
            }
        } else{
            throw new Exception("Zmiana biegu wymaga wciśniętego sprzęgła");
        }
    }

    public void downShift() throws Exception{
        // moge zmienic bieg tylko jesli jest wcisniete sprzeglo
        if (clutch.getClutchState()) { // isPressed false || true
            //zmiana biegu
            if (currentGear > 0){
                currentGear -= 1;
            }
        } else{
            throw new Exception("Zmiana biegu wymaga wciśniętego sprzęgła");
        }
    }

    public GearBox(int currentGear, Clutch clutch){
        this.currentGear = currentGear;
        this.clutch = clutch;
    }

    public void pressClutch(){
        this.clutch.press();
    }

    public void releaseClutch(){
        this.clutch.release();
    }

    public Clutch getClutch(){
        return this.clutch;
    }

}
// V = obroty * przelozenie * stalajakas