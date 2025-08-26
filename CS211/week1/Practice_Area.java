package CS211.week1;

class Area {
    public double rectArea(double width, double height) {
        return width * height;
    }

    public double triArea(double base, double height) {
        return base * height / 2.0;
    }
}

public class Practice_Area {
    public static void main(String[] args) {
        Area myShape = new Area();

        double a = myShape.rectArea(5.0, 5.0);
        double b = myShape.triArea(10.5, 7.3);

        System.out.println("Rectangle area: " + a);
        System.out.println("Triangle area: " + b);
    }
}

