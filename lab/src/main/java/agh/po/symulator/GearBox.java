package agh.po.symulator;

public class GearBox extends Component {
    private int numOfGears = 6;
    private int currentGear;
    private int currentGearRatio;
    private Clutch clutch;

    public int getCurrentGear(){
        return this.currentGear;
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

    public double getCurrentGearRatio(){
        return switch(currentGear){
            case 1 -> 0.5;
            case 2 -> 0.8;
            case 3 -> 1.1;
            case 4 -> 1.4;
            case 5 -> 1.7;
            case 6 -> 2.0;
            default -> 0.0; // luz
        };
    }

}
// V = obroty * przelozenie * stalajakas