//HAILLY RUSSELL L02 1131 - MIDTERM PROJECT
/*
 * Koen, Hailly, Zeke, Jason, Micah
*/
import javafx.scene.canvas.GraphicsContext;

public class Line extends Shape {
	private double x2;
	private double y2;


	public Line (double x, double y, double x2, double y2, Rgba fill, Rgba stroke) {
		super (x, y, fill, stroke);
		this.x2 = x2;
		this.y2 = y2;
	}

	@Override 
	public double area() {
		return 0.0;
	}

	@Override
	public boolean fitsIn(double width, double height) {
		return x >= 0 && x <= width && y >= 0 && y <= height && x2 >= 0 && x2 <= width &&  y2 >= 0 && y2 <= height;
	}

	@Override
	public boolean isEmpty() {
		return x == x2 && y == y2;
	}

	@Override 
	public void draw(GraphicsContext gc) {
		gc.setStroke(stroke.toColor());
		gc.strokeLine(x, y, x2, y2);
	}

	@Override
	public String toString() {
		return "line from " + "(" + x + "," + y + ")" + " to (" + x2 + "," + y2 + ") stroke" + stroke; 
		}
	}
