package agh.po.symulator;

public class Engine extends Component {
    private int revs;
    private final int maxRevs;

    public void increaseRevs(){
        int increment = 100;

        if (this.revs == 0) return;

        if (this.revs + increment > this.maxRevs) {
            this.revs = this.maxRevs;
            System.out.printf("Obroty osiagnieto maksymalne");
        }else {
            this.revs += increment;
        }
    }

    public void decreaseRevs(){
        int decrement = 100;

        if (this.revs == 0) {
            return;
        }

        if (this.revs - decrement < 800) {
            this.revs = 800;
            System.out.printf("Osiagnieto wczesniej minimalne obroty, nie da sie wiecej zmniejszyc");
        }else {
            this.revs -= decrement;
        }
    }

    public void startEngine(){
        this.revs = 800;
    }

    public void stopEngine(){
        this.revs = 0;
        // zerowanie biegu
    }

    public void showRevs(){
        System.out.println("Aktualne obroty: " + revs);
    }

    public int getRevs(){
        return this.revs;
    }

    public Engine(){
        this(5000);
    }

    public Engine(int maxRevs){

        if (maxRevs < 800) {
            throw new IllegalArgumentException("Maksymalne obroty muszą wynosić co najmniej 800");
        }

        this.maxRevs = maxRevs;
    }
}
