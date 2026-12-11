package util;

public class Color {

	private int r, g, b;

	public Color(int r, int g, int b) {
		super();
		this.r = r;
		this.g = g;
		this.b = b;
	}

	public Color(float r, float g, float b) {
		super();
		this.r = (int) (r * 255);
		this.g = (int) (g * 255);
		this.b = (int) (b * 255);
	}

	public Color() {
		r = 0;
		g = 0;
		b = 0;
	}

	public Color mult(Color other) {
		return new Color(((float) r / 255 )* ((float) other.r / 255), ((float) g / 255 )* ((float) other.g / 255),
				((float) b / 255 )* ((float) other.b / 255));
	}

	public Color absorb(Color other) {
		return new Color( ((255 - (float)r) / 255) * ((float) other.r / 255), ((255 - (float)g) / 255) * ((float) other.g / 255),((255 - (float)b) / 255) * ((float) other.b/ 255));
	}

	public Color setBrightness(float fac) {
		return new Color((int) ((float)r * fac), (int) ((float)g * fac), (int) ((float)b * fac));
	}

	public Color add(Color other) {
		return new Color(this.r + other.r, this.g + other.g, this.b + other.b);
	}

	public Color add(int r, int g, int b) {
		return new Color(this.r + r, this.g + g, this.b + b);
	}

	public Color add(float r, float g, float b) {
		return new Color(this.r + (int) (r * 255), this.g + (int) (g * 255), this.b + (int) (b * 255));
	}

	public int getRGB() {

		return ((0xFF) << 24) | ((r > 255 ? 255 : r & 0xFF) << 16) | ((g > 255 ? 255 : g & 0xFF) << 8) | ((b > 255 ? 255 : b & 0xFF) << 0);
	}

	public int getR() {
		return r;
	}

	public void setR(int r) {
		this.r = r;
	}

	public int getG() {
		return g;
	}

	public void setG(int g) {
		this.g = g;
	}

	public int getB() {
		return b;
	}

	public void setB(int b) {
		this.b = b;
	}

	public static final Color WHITE = new Color(255, 255, 255);

	public static final Color DARKGRAY = new Color(64, 64, 64);

	public static final Color LIGHTGRAY = new Color(192, 192, 192);

	public static final Color GRAY = new Color(128, 128, 128);

	public static final Color BLACK = new Color(0, 0, 0);

	public static final Color RED = new Color(255, 0, 0);

	public static final Color PINK = new Color(255, 175, 175);

	public static final Color ORANGE = new Color(255, 200, 0);

	public static final Color YELLOW = new Color(255, 255, 0);

	public static final Color GREEN = new Color(0, 255, 0);

	public static final Color MAGENTA = new Color(255, 0, 255);

	public static final Color CYAN = new Color(0, 255, 255);

	public static final Color BLUE = new Color(0, 0, 255);

}
