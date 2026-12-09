//HAILLY RUSSELL L02 1131 - MIDTERM PROJECT

public abstract class Shape implements Drawable {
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
	
		public abstract double area();

		public abstract boolean fitsIn(double width, double height);

		public abstract boolean isEmpty();
	}

