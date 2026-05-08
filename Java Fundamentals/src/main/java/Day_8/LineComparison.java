package Day_8;

import java.util.Scanner;

class Point {

    int x;
    int y;

    // Constructor
    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

class Line implements Comparable<Line> {

    Point p1;
    Point p2;

    // Constructor
    Line(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    // Method to calculate length
    public double calculateLength() {

        double length = Math.sqrt(
                Math.pow((p2.x - p1.x), 2) +
                        Math.pow((p2.y - p1.y), 2)
        );

        return length;
    }

    // equals() method
    @Override
    public boolean equals(Object obj) {

        Line other = (Line) obj;

        return this.calculateLength() == other.calculateLength();
    }

    // compareTo() method
    @Override
    public int compareTo(Line other) {

        double length1 = this.calculateLength();
        double length2 = other.calculateLength();

        if(length1 > length2) {
            return 1;
        }
        else if(length1 < length2) {
            return -1;
        }
        else {
            return 0;
        }
    }
}


public class LineComparison {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Line Comparison Computation Program");

        // First Line Input
        System.out.println("\nEnter First Line Coordinates");

        System.out.print("Enter x1: ");
        int x1 = sc.nextInt();

        System.out.print("Enter y1: ");
        int y1 = sc.nextInt();

        System.out.print("Enter x2: ");
        int x2 = sc.nextInt();

        System.out.print("Enter y2: ");
        int y2 = sc.nextInt();

        // Second Line Input
        System.out.println("\nEnter Second Line Coordinates");

        System.out.print("Enter x3: ");
        int x3 = sc.nextInt();

        System.out.print("Enter y3: ");
        int y3 = sc.nextInt();

        System.out.print("Enter x4: ");
        int x4 = sc.nextInt();

        System.out.print("Enter y4: ");
        int y4 = sc.nextInt();

        // Create Points
        Point point1 = new Point(x1, y1);
        Point point2 = new Point(x2, y2);

        Point point3 = new Point(x3, y3);
        Point point4 = new Point(x4, y4);

        // Create Lines
        Line line1 = new Line(point1, point2);
        Line line2 = new Line(point3, point4);

        // Calculate Lengths
        double length1 = line1.calculateLength();
        double length2 = line2.calculateLength();

        System.out.println("\nLength of Line 1 = " + length1);
        System.out.println("Length of Line 2 = " + length2);

        // UC2 - equals()
        if(line1.equals(line2)) {
            System.out.println("\nBoth lines are Equal");
        }
        else {
            System.out.println("\nBoth lines are NOT Equal");
        }

        // UC3 - compareTo()
        int result = line1.compareTo(line2);

        if(result == 0) {
            System.out.println("Both lines are Equal");
        }
        else if(result > 0) {
            System.out.println("Line 1 is Greater than Line 2");
        }
        else {
            System.out.println("Line 1 is Less than Line 2");
        }
    }
}
