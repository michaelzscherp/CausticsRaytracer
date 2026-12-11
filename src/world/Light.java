package world;

import util.Color;
import util.Vector3f;

public class Light {

	private float brightness = 0;
	private Color color = new Color(205, 200, 200);
	private Vector3f position;

	public Light(Vector3f position, float brightness) {
		this.brightness = brightness;
		this.position = position;
	}

	public Light(Vector3f position, Color color, float brightness) {
		this.brightness = brightness;
		this.position = position;
		this.color = color;
	}

	public float getBrightness() {
		return brightness;
	}

	public void setBrightness(float brightness) {
		this.brightness = brightness;
	}

	public Vector3f getPosition() {
		return position;
	}

	public void setPosition(Vector3f position) {
		this.position = position;
	}

	public Color getColor() {
		return color;
	}

	public void setColor(Color color) {
		this.color = color;
	}

}
