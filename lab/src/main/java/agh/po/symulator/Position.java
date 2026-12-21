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
        System.out.printf("X: %.2f Y: %.2f \n", this.x, this.y);
//        System.out.println("x: " + this.x + " y: " + this.y);
    }

    public void moveBy(double dt, double V, Position dest){
        if (dt <= 0 || V <= 0) return;

        // x2 i y2 oznaczam jako pozycja docelowa
        double x2 = dest.getX();
        double y2 = dest.getY();

        // x1 i y1 oznaczam jako pozycja aktualna
        double x1 = this.x;
        double y1 = this.y;

        double dx = x2 - x1;
        double dy = y2 - y1;

        double distance = Math.sqrt(Math.pow(dx, 2) + Math.pow(dy, 2));
        //  v = s / t wiec s = V * dt
        double step = V * dt;

        if (step < distance) {
            this.x += (step / distance) * dx;
            this.y += (step / distance) * dy;
        } else{
            this.x = x2;
            this.y = y2;
        }
        ShowPosition();
    }

    public boolean isAt(Position dest){
        if (Math.abs(dest.getX() - this.x) < 0.001 && Math.abs(dest.getY() - this.y) < 0.001){
            return true;
        }else{
            return false;
        }
    }

    public Position(){
        this(0, 0);
    }

    public Position(double x, double y) {
        this.x = x;
        this.y = y;
    }

}
