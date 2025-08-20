package view;

import model.*;
import view.console.*;

public class Main {
	public static void main(String [] args) {
		Square square1 = new Square("Q1", 4);
		Rectangle rectangle1 = new Rectangle("R1", 10, 5);
		Triangle triangle = new Triangle("T1", 10, 10);
		Circle circle = new Circle("C1", 10.0);
		
		System.out.printf("%s, área: %.2f", square1.getDescription(), square1.area());
		System.out.println("\nDesenho");
		SquareConsoleDrawer squareConsoleDrawer = new SquareConsoleDrawer(square1);
		
		squareConsoleDrawer.draw();
		
		System.out.printf("%s, área: %.2f", rectangle1.getDescription(), rectangle1.area());
		System.out.println("\nDesenho");
		RectangleConsoleDrawer rectangleConsoleDrawer = new RectangleConsoleDrawer(rectangle1);
		
		rectangleConsoleDrawer.draw();
		
		System.out.printf("%s, área: %.2f", triangle.getDescription(),triangle.area());
		System.out.println("\nDesenho");
		TriangleConsoleDrawer triangleConsoleDrawer = new TriangleConsoleDrawer(triangle);
		
		triangleConsoleDrawer.draw();
		
		System.out.printf("%s, área: %.2f", circle.getDescription(), circle.area());
		System.out.println("\nDesenho");
		CircleConsoleDrawer circleConsoleDrawer = new CircleConsoleDrawer(circle);
		
		circleConsoleDrawer.draw();
	}
}
