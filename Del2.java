import java.util.ArrayList;

interface Shape {
    double getArea();
    double getPerimeter();
}

class Rectangle implements Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getArea() {
        return width * height;
    }

    public double getPerimeter() {
        return 2 * (width + height);
    }
}

class Circle implements Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}

class Square implements Shape {
    private double side;

    public Square(double side) {
        this.side = side;
    }

    public double getArea() {
        return side * side;
    }

    public double getPerimeter() {
        return 4 * side;
    }
}

class PaintJob {
    private String name;
    private ArrayList<Shape> surfaces;
    private ArrayList<Shape> deductions;

    public PaintJob(String name) {
        this.name = name;
        this.surfaces = new ArrayList<>();
        this.deductions = new ArrayList<>();
    }

    public void addSurface(Shape s) {
        surfaces.add(s);
    }

    public void addDeduction(Shape s) {
        deductions.add(s);
    }

    public double getTotalSurface() {
        double total = 0;
        for (Shape s : surfaces) {
            total += s.getArea();
        }
        return total;
    }

    public double getTotalDeductions() {
        double total = 0;
        for (Shape s : deductions) {
            total += s.getArea();
        }
        return total;
    }

    public double getPaintableArea() {
        return getTotalSurface() - getTotalDeductions();
    }

    public void printSummary() {
        System.out.println("Malerberegning for: " + name);
        System.out.println("----------------------");
        System.out.println("Overflader der skal males:");
        for (int i = 0; i < surfaces.size(); i++) {
            Shape s = surfaces.get(i);
            System.out.println("  Flade " + (i+1) + ": " + String.format("%.2f", s.getArea()) + " m²");
        }
        System.out.println("Samlet overflade: " + String.format("%.2f", getTotalSurface()) + " m²");

        System.out.println("\nFradrag (vinduer/døre):");
        for (int i = 0; i < deductions.size(); i++) {
            Shape s = deductions.get(i);
            System.out.println("  Fradrag " + (i+1) + ": " + String.format("%.2f", s.getArea()) + " m²");
        }
        System.out.println("Samlet fradrag: " + String.format("%.2f", getTotalDeductions()) + " m²");

        System.out.println("\nAreal der skal males: " + String.format("%.2f", getPaintableArea()) + " m²");
    }
}

public class Del2 {
    public static void main(String[] args) {
        PaintJob stue = new PaintJob("Stue");

        // Tilføj overflader (vægge og loft)
        stue.addSurface(new Rectangle(5.0, 2.5));  // Væg 1: 5m bred, 2.5m høj
        stue.addSurface(new Rectangle(4.0, 2.5));  // Væg 2: 4m bred, 2.5m høj
        stue.addSurface(new Rectangle(5.0, 2.5));  // Væg 3: 5m bred, 2.5m høj
        stue.addSurface(new Rectangle(4.0, 2.5));  // Væg 4: 4m bred, 2.5m høj
        stue.addSurface(new Rectangle(5.0, 4.0));  // Loft: 5m x 4m

        // Tilføj fradrag (dør og vindue)
        stue.addDeduction(new Rectangle(0.9, 2.1));  // Dør: 0.9m x 2.1m
        stue.addDeduction(new Rectangle(1.2, 1.5));  // Vindue: 1.2m x 1.5m
        stue.addDeduction(new Circle(0.5));          // Rundt vindue: radius 0.5m

        // Print oversigt
        stue.printSummary();
    }
}