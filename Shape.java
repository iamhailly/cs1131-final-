//HAILLY RUSSELL L02 1131 - MIDTERM PROJECT
/*
 * Koen, Hailly, Zeke, Jason, Micah
*/
import javafx.scene.canvas.GraphicsContext;

public abstract class Shape {
	protected double x;
	protected double y;
	protected Rgba fill;
	protected Rgba stroke;
	
	public Shape(double x, double y, Rgba fill, Rgba stroke) {
		this.x = x;
		this.y = y;
		this.fill = fill;
		this.stroke = stroke;
	}

		public abstract void draw(GraphicsContext gc);

		public abstract double area();

		public abstract boolean fitsIn(double width, double height);

		public abstract boolean isEmpty();
	}

