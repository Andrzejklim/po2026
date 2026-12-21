package agh.po.symulator;

public enum EngineType {
    PETROL("Benzynowy", 6500),
    DIESEL("Diesel", 4500);

    private final String name;
    private final int maxRevs;


    EngineType(String name, int maxRevs) {
        this.name = name;
        this.maxRevs = maxRevs;
    }

    public Engine createEngine() {
        return new Engine(maxRevs);
    }

    @Override
    public String toString() {
        return name;
    }
}
