package view.console;

import model.Rectangle;

public class RectangleConsoleDrawer {
	private Rectangle rectangle;

	public RectangleConsoleDrawer(Rectangle rectangle) {
		if (rectangle == null)
			throw new IllegalArgumentException("É necessário uma instancia válida de Square");

		this.rectangle = rectangle;
	}

	public void draw() {
		for (int i = 0; i < rectangle.getBase(); i++) {
			for (int j = 0; j < rectangle.getSide(); j++) {
				System.out.print(".");
			}
			System.out.println();
		}
	}

}
