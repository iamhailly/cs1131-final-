//HAILLY RUSSELL L02 1131 - MIDTERM PROGRAM CIRCLE
/*
 * Koen, Hailly, Zeke, Jason, Micah
*/
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Circle extends Shape {
	private double radius;
	
	public Circle (double x, double y, double radius, Rgba fill, Rgba stroke) {
		super(x, y, fill, stroke);
		this.radius = radius;
	}

	@Override
	public double area() {
		return Math.PI * Math.pow(radius, 2);
	}
	
	@Override
	public void draw(GraphicsContext gc) {
		gc.setFill(fill.toColor());
		gc.setStroke(stroke.toColor());

		double topLeftX = x - radius;
		double topLeftY = y - radius;
		double diameter = radius * 2;
		gc.fillOval(topLeftX, topLeftY, diameter, diameter);
		gc.strokeOval(topLeftX, topLeftY, diameter, diameter);

	}

	@Override
	public boolean isEmpty() {
		return radius <= 0;
	}

	@Override
	public boolean fitsIn(double width, double height) {
		return x - radius >= 0 && x + radius <= width && y - radius >= 0 && y + radius <= height;

	}
	

	public String toString() {
		return "circle radius " + radius + " at (" + x + "," + y + ") fill " + fill.toString() + " stroke " + stroke.toString(); 
	}
}
