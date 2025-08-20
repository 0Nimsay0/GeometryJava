package view.console;

import model.Triangle;

public class TriangleConsoleDrawer {
	private Triangle triangle;
	
	public TriangleConsoleDrawer(Triangle triangle) {
		if(triangle == null)
			throw new IllegalArgumentException("É necessário uma instancia válida de Square");
		
		this.triangle = triangle;
	}
	
	public void draw() {
		for (int i = 1; i <= triangle.getBase(); i++) {
            for (int j = 1; j <= triangle.getBase() - i; j++) {
                System.out.print(" ");
            }

            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print(".");
            }

            System.out.println();
        }
	}

}
