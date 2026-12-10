// HAILLY RUSSELL L02 1131 - MIDTERM PROJECT
/*
 * Koen, Hailly, Zeke, Jason, Micah
*/
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Text extends Shape {
	private String text;

	public Text(double x, double y, String text, Rgba fill, Rgba stroke) {
		super(x, y, fill, stroke);
		this.text = text;
	}
	
	@Override
	public double area() {
		return 0.0;

	}

	@Override 
	public boolean fitsIn(double width, double height) {
		return x >= 0 && x <= width && y >= 0 && y <= height;
	}

	@Override
	public boolean isEmpty() {
		return text.trim().isEmpty();
	}

	@Override
	public void draw(GraphicsContext gc) {
		gc.setStroke(stroke.toColor());
		gc.fillText(text, x, y);
	}

	@Override
	public String toString() {
		return "text \"" + text + "\" at (" + x + "," + y + ") stroke " + stroke;
	}
}
