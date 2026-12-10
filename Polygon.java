/*
 * Koen, Hailly, Zeke, Jason, Micah ( file from hailly )
*/
import java.util.List;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Polygon extends Shape {
	private List<Double> xPoints;
	private List<Double> yPoints;


	public Polygon (List<Double> xPoints, List<Double> yPoints, Rgba fill, Rgba stroke) {
		super(xPoints.get(0), yPoints.get(0), fill, stroke);
		this.xPoints = xPoints;
		this.yPoints = yPoints;
	}

	@Override
	public double area() {
		double sum = 0.0;
	
		for (int i = 0; i < xPoints.size(); i++) {
			int next = (i + 1) % xPoints.size();

			sum += xPoints.get(i) * yPoints.get(next) - xPoints.get(next) * yPoints.get(i);
	}
	
	return Math.abs(sum) / 2.0;
	
	}

	@Override
	public boolean fitsIn(double width, double height) {
		for (int i = 0; i < xPoints.size(); i++) {
			if (xPoints.get(i) < 0 || xPoints.get(i) > width || yPoints.get(i) < 0 || yPoints.get(i) > height) {
			return false;
		}
	}
		return true;

	}

	@Override
	public boolean isEmpty() {
		return xPoints.size() < 3 || area() == 0.0;
	}

	@Override
	public void draw(GraphicsContext gc) {
		int nPoints = xPoints.size();
		gc.setFill(fill.toColor());
		gc.setStroke(stroke.toColor());
		double[] xArray = xPoints.stream().mapToDouble(Double::doubleValue).toArray();
		double[] yArray = yPoints.stream().mapToDouble(Double::doubleValue).toArray();
		gc.fillPolygon(xArray, yArray, nPoints);
		gc.strokePolygon(xArray, yArray, nPoints);
	}

	@Override
	public String toString() {
		int nPoints = xPoints.size();

		String result = "polygon with " + nPoints + " points from ";

		for (int i = 0; i < nPoints; i++) {
			result += "(" + xPoints.get(i) + "," + yPoints.get(i) + ")";

			if (i < nPoints - 1) {
				result += ", ";
			}
		}

		result += " fill " + fill + " stroke " + stroke;

		return result;
	}
}
