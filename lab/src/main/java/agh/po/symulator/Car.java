package agh.po.symulator;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Car extends Thread {
    private Engine engine;
    private GearBox gearBox;
    private Position carPosition;
    private String model;
    private String registrationNumber;
    private double weight;
    private double speed = 0;

    private volatile Position target;

    //region listenery
    private final List<CarListener> listeners = new CopyOnWriteArrayList<>();

    public void addListener(CarListener l){
        listeners.add(l);
    }

    public void removeListener(CarListener l){listeners.remove(l);}

    private void notifyListeners(){
        for (CarListener listener : listeners) {
            listener.update();
        }
    }
    //endregion

    public void driveTo(Position newTarget){
        this.target = newTarget;
    }

    @Override
    public void run() {
        double dt = 0.1;

        while(true){
            Position currentTarget = target;
            if(currentTarget != null && !carPosition.isAt(currentTarget)){
                carPosition.moveBy(dt, getSpeed(), currentTarget);
                notifyListeners();
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    public void turnOn(){
        this.engine.startEngine();
        notifyListeners();
    }

    public void turnOff(){
        this.engine.stopEngine();
        notifyListeners();
    }

    public void upShift() throws Exception {
        gearBox.upShift();
        notifyListeners();
    }

    public void downShift() throws Exception{
        gearBox.downShift();
        notifyListeners();
    }

    public void increaceRevs(){
        this.engine.increaseRevs();
        notifyListeners();
    }

    public void decreaseRevs(){
        this.engine.decreaseRevs();
        notifyListeners();
    }

    public void pressClutch() {
        this.gearBox.pressClutch();
        notifyListeners();
    }

    public void releaseClutch() {
        this.gearBox.releaseClutch();
        notifyListeners();
    }

    public String getModel(){
        return this.model;
    }

    @Override
    public String toString() {
        return model + " (" + registrationNumber + ")";
    }

    public String getRegistrationNumber(){
        return this.registrationNumber;
    }

    public double getWeight(){
        return this.weight;
    }

    public GearBox getGearBox(){ return this.gearBox; }

    public Engine getEngine(){ return this.engine; }

    public Clutch getClutch(){
        return this.gearBox.getClutch();
    }

    public Position getCarPosition(){ return this.carPosition; }

    public double getSpeed(){
        boolean engineOff = engine.getRevs() == 0;
        boolean neutral = gearBox.getCurrentGear() == 0;
        boolean clutchPressed = getClutch().getClutchState();

        if (engineOff || neutral || clutchPressed) {
            return 0;
        }

        return engine.getRevs()
                * gearBox.getCurrentGearRatio()
                * 0.01;
    }

    public Car(String model, String RegistrationNumber, Engine engine, GearBox gearBox, Position position, double weight){
        this.model = model;
        this.registrationNumber = RegistrationNumber;
        this.engine = engine;
        this.gearBox = gearBox;
        this.carPosition = position;
        this.weight = weight;

        setDaemon(true);
        start();
    }

    public static void main(String[] args){
        // obiekty potrzebne do stworzenia ferrari
        Clutch clutchFerrari = new Clutch();
        Engine engineFerrari = new Engine(7000);
        GearBox gearBoxFerrari = new GearBox(0,clutchFerrari);
        Position positionFerrari = new Position(0,0);

        //utworzenie obiektu
        Car myCar = new Car("Ferrari", "12345" ,engineFerrari, gearBoxFerrari, positionFerrari, 500);
        myCar.turnOn();

        clutchFerrari.press();
        try{
            myCar.upShift();
        } catch(Exception e){
            System.out.println(e.getMessage());
        }
        clutchFerrari.release();
        myCar.increaceRevs();
        myCar.increaceRevs();
        myCar.increaceRevs();


        myCar.carPosition.ShowPosition();
        Position pozycjaDocelowa =  new Position(10,5);

        myCar.driveTo(pozycjaDocelowa);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}

