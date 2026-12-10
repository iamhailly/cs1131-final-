//HAILLY RUSSELL 1131 L02 -- RGBA MIDTERM 
/*
 * Koen, Hailly, Zeke, Jason, Micah
*/
import javafx.scene.paint.Color;

public class Rgba {
	private int red;
	private int green;
	private int blue;
	private double opacity;

	public Rgba(int red, int green, int blue, double opacity) {
		this.red = Math.max(0, Math.min(255, red));
		this.green = Math.max(0, Math.min(255, green));
		this.blue = Math.max(0, Math.min(255, blue));
		this.opacity = Math.max(0, Math.min(1.0, opacity));
	}
	
	@Override 
	public String toString() {
		return "(" + red + "," + green + "," + blue + "," + opacity + ")";
	}

	public Color toColor() {
		return Color.rgb(red, green, blue, opacity);
	}
}
