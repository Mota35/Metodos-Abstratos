package aplication;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

import entities.Circle;
import entities.Rectangle;
import entities.Shape;
import enumeration.Color;

public class Program {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Shape> shapes = new ArrayList<>();

        System.out.print("Enter the numbber of shapes: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.println("Shape #" + i + " data:");
            System.out.print("Rectangle or Circle (r/c)? ");
            char ch = sc.next().charAt(0);
            if (ch == 'r') {
                System.out.print("Color: ");
                Color color = Color.valueOf(sc.next());
                System.out.print("Width: ");
                double width = sc.nextDouble();
                System.out.print("Height: ");
                double height = sc.nextDouble();

                shapes.add(new Rectangle(color, width, height));
            } else if (ch == 'c') {
                System.out.print("Color: ");
                Color color = Color.valueOf(sc.next());
                System.out.print("Radius: ");
                double radius = sc.nextDouble();
                shapes.add(new Circle(color, radius));
            }
        }
        
        System.out.println();
        System.out.println("SHAPE AREAS:");
        for (Shape shape : shapes) {
            System.out.printf("%.2f%n", shape.area());
        }

        sc.close();
    }
}