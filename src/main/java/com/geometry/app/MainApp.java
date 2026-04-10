package com.geometry.app;

import com.geometry.shapes.Circle;
import com.geometry.shapes.Rectangle;
import com.geometry.shapes.Shape;
import com.geometry.shapes.Triangle;
import com.geometry.shapes3d.Cube;
import com.geometry.shapes3d.Sphere;
import com.geometry.utils.ShapeInformator;

public class MainApp {
    public static void main(String[] args) {
        Circle circle = new Circle(5);
        Rectangle rectangle = new Rectangle(4, 6);
        Triangle triangle = new Triangle(3, 4, 5);
        printShapeInfo("Круг", circle);
        printShapeInfo("Прямоугольник", rectangle);
        printShapeInfo("Треугольник", triangle);
        System.out.printf("Прямоугольник квадратный: %s %n", rectangle.isSquare());
        System.out.printf("Диаметр круга: %.2f%n %n", circle.getDiameter());
        System.out.println(ShapeInformator.getAreaInfo(circle));
        System.out.println(ShapeInformator.getAreaRatio(circle, rectangle));
        Cube cube = new Cube(5);
        System.out.printf("Объем куба: %.2f%n", cube.getVolume());
        Sphere sphere = new Sphere(3);
        System.out.printf("Объем сферы: %.2f%n", sphere.getVolume());

    }

    private static void printShapeInfo(String name, Shape shape) {
        System.out.println(name);
        System.out.printf("  Площадь: %.2f%n", shape.getArea());
        System.out.printf("  Периметр: %.2f%n", shape.getPerimeter());

        System.out.println();
    }
}
