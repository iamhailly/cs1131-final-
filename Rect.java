//HAILLY RUSSELL -- CS1131 L02 MIDTERM PROJECT
/*
 * Koen, Hailly, Zeke, Jason, Micah
*/
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Rect extends Shape {
	private double width;
	private double height;

	public Rect (double x, double y, double width, double height, Rgba fill, Rgba stroke) {
		super (x, y, fill, stroke);
		this.width = width; 
		this.height = height; 
	}
	
	@Override
	public double area() {
		return width * height;
	}

	@Override
	public boolean fitsIn(double width, double height) {
		return x >= 0 && y >= 0 && x + this.width <= width && y + this.height <= height;
	}
	
	@Override
	public boolean isEmpty() {
		return width <= 0 || height <= 0;
	}

	public void draw(GraphicsContext gc) { 
		gc.setFill(fill.toColor());
		gc.setStroke(stroke.toColor());
		gc.fillRect(x, y, width, height);
		gc.strokeRect(x, y, width, height);
	
	}

	public String toString() {
		return "rectangle " + width + "x" + height + " at (" + x + "," + y + ") fill " + fill.toString() + " stroke " + stroke.toString();
	}
}

