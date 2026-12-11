package world;


import util.Color;
import util.Intersection;
import util.Ray;
import util.Vector3f;

public abstract class Entity {
	private Color color;
	private float reflectivity = 0;
	private float transparenty = 0;
	private float refractionIndex = 1;
	private float smooth = 0;
	private Vector3f position;

	public Entity(Color color, float reflectivity, float transparenty, float smooth, Vector3f position) {
		this.color = color;
		this.reflectivity = reflectivity;
		this.transparenty = transparenty;
		this.smooth = smooth;
		this.position = position;
	}

	public Entity(Color color, float reflectivity, float transparenty, float smooth, float refractionIndex, Vector3f position) {
		this.color = color;
		this.reflectivity = reflectivity;
		this.transparenty = transparenty;
		this.smooth = smooth;
		this.setRefractionIndex(refractionIndex);
		this.position = position;
	}

	public abstract Intersection checkForIntersection(Ray ray);

	public boolean isReflective() {
		return reflectivity > 0;
	}

	public boolean isTransparent() {
		return transparenty > 0;
	}

	public Color getColor() {
		return color;
	}

	public float getReflectivity() {
		return reflectivity;
	}

	public float getSmooth() {
		return smooth;
	}

	public float getTransparenty() {
		return transparenty;
	}

	public Vector3f getPosition() {
		return position;
	}

	public float getRefractionIndex() {
		return refractionIndex;
	}

	public void setRefractionIndex(float refractionIndex) {
		this.refractionIndex = refractionIndex;
	}

}
