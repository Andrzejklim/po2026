package agh.po.symulator;

public class Car{
    private Engine engine;
    private GearBox gearBox;
    private Position carPosition;
    private String model;
    private String registrationNumber;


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




    public Car(String model, String RegistrationNumber, Engine engine, GearBox gearBox, Position position){
        this.model = model;
        this.registrationNumber = RegistrationNumber;
        this.engine = engine;
        this.gearBox = gearBox;
        this.carPosition = position;
    }

    public static void main(String[] args){
        // obiekty potrzebne do stworzenia ferrari
        Clutch clutchFerrari = new Clutch();
        Engine engineFerrari = new Engine(7000);
        GearBox gearBoxFerrari = new GearBox(0,clutchFerrari);
        Position positionFerrari = new Position(0,0);

        //utworzenie obiektu
        Car myCar = new Car("Ferrari", "12345" ,engineFerrari, gearBoxFerrari, positionFerrari);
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

