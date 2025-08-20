package view.console;

import model.Circle;

public class CircleConsoleDrawer {
	private Circle circle;

	public CircleConsoleDrawer(Circle circle) {
		if (circle == null)
			throw new IllegalArgumentException("É necessário uma instancia válida de Square");

		this.circle = circle;
	}

	public void draw() {
        double diametro = 2 * circle.getRay();
        for (int i = 0; i <= diametro; i++) {
            for (int j = 0; j <= diametro; j++) {
                double dx = i - circle.getRay();
                double dy = j - circle.getRay();
                if (dx * dx + dy * dy <= circle.getRay() * circle.getRay()) {
                    System.out.print(".");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
