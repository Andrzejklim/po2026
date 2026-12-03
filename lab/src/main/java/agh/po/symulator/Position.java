package agh.po.symulator;

public class Position {
    private double x;
    private double y;

    public double getX(){
        return this.x;
    }

    public double getY(){
        return this.y;
    }

    public void ShowPosition(){
        System.out.printf("X: %.2f Y:%.2f \n", this.x, this.y);
//        System.out.println("x: " + this.x + " y: " + this.y);
    }

    public void moveBy(double dt, double V, double[] dest){
        if (dt <= 0 || V <= 0) return;

        double actualPosition[] = {getX(), getY()};
        double traveled = 0;

        double x1 = actualPosition[0];
        double y1 = actualPosition[1];

        // niech pozycja docelowa to (x2, y2)
        double x2 = dest[0];
        double y2 = dest[1];

        double dx = x2 - x1;
        double dy = y2 - y1;

        // z^2 = sqrt ( dx^2 + dy2^2)
        double distance = Math.sqrt( Math.pow(dx, 2) + Math.pow(dy, 2) );

        while(traveled < distance){
            this.x = x1 + (traveled / distance) * dx;
            this.y = y1 + (traveled / distance) * dy;
            traveled = traveled + dt * V;
            ShowPosition();
        }

        if (distance > 0) {
            this.x = dest[0];
            this.y = dest[1];
            ShowPosition();
        }
        System.out.printf("Przemieszczenie zalejo: %.3f sekund", (distance / V));
    }

    public Position(){
        this(0, 0);
    }

    public Position(double x, double y) {
        this.x = x;
        this.y = y;
    }

}
