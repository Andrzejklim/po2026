package agh.po.symulator;

public class Car {
    private Engine engine;
    private GearBox gearBox;
    private Position carPosition;
    private String model;
    private String registrationNumber;
    private double weight;
    private double speed = 0;


    public void turnOn(){
        this.engine.startEngine();
    }

    public void turnOff(){
        this.engine.stopEngine();
    }

    public void upShift() throws Exception {
        gearBox.upShift();
    }

    public void downShift() throws Exception{
        gearBox.downShift();
    }

    public void increaceRevs(){
        this.engine.increaseRevs();
    }

    public void decreaseRevs(){
        this.engine.decreaseRevs();
    }

    public void pressClutch() { this.gearBox.pressClutch(); }

    public void releaseClutch() { this.gearBox.releaseClutch(); }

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

    public double getSpeed(){ return this.speed; }

    public GearBox getGearBox(){ return this.gearBox; }

    public Engine getEngine(){ return this.engine; }

    public Clutch getClutch(){
        return this.gearBox.getClutch();
    }

    public Position getCarPosition(){ return this.carPosition; }

    public Car(String model, String RegistrationNumber, Engine engine, GearBox gearBox, Position position, double weight){
        this.model = model;
        this.registrationNumber = RegistrationNumber;
        this.engine = engine;
        this.gearBox = gearBox;
        this.carPosition = position;
        this.weight = weight;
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

//        clutchFerrari.press();
        try{
            myCar.upShift();
        } catch(Exception e){
            System.out.println(e.getMessage());
        }

        myCar.carPosition.ShowPosition();
        Position pozycjaDocelowa =  new Position(3,4);

        while(myCar.carPosition.getX() != pozycjaDocelowa.getX() ||  myCar.carPosition.getY() != pozycjaDocelowa.getY()){
            myCar.carPosition.moveBy(0.1, 10, pozycjaDocelowa);
        }
    }

}

