package world;

import main.Main;
import render.ImageCreator;
import util.CONST;
import util.Color;
import util.Intersection;
import util.Ray;
import util.Vector3f;

public class Water extends Entity {

	private float waterLevel;
	private WaterGrid grid;

	public Water(Color color, float waterLevel, float reflectivity, float transparenty, float smooth) {
		super(color, reflectivity, transparenty, smooth, 1.5f, new Vector3f());
		this.waterLevel = waterLevel;
		this.grid = new WaterGrid(waterLevel);
		this.grid.createGrid();
	}

	public Intersection checkForIntersection(Ray ray) {
		Intersection intersection = grid.findIntersection(ray);
		if (intersection.distance < CONST.MAX_RENDER_DISTANCE && intersection.distance > CONST.MIN_RENDER_DISTANCE) {
			return new Intersection(this, intersection.normal, intersection.position, intersection.distance,this.getRefractionIndex());
		}
		return null;

	}


	
	int waveCount = 4;
	float wavelength[] = { 50, 31, 18,357 };
	Vector3f d[] = { new Vector3f(1, 0, 1).normalize(), new Vector3f(1f, 0, 0.6f).normalize(), new Vector3f(1, 0, 1.3f).normalize() , new Vector3f(1, 0, 0.9f).normalize() };
	float steepness[] = { 0.2f, 0.2f, 0.2f ,0.12f};

	public Vector3f getNormal(Vector3f pos) {

		


		Vector3f normal = new Vector3f();
		for (int i = 0; i < 3; i++) {
			

			float k = (float) (2 * Math.PI / wavelength[i]);
			float f = k * (pos.dotProduct(d[i]) - (float) Math.sqrt(10 / k) * Main.TIME*0.1f);

			Vector3f tangent = new Vector3f(1 - d[i].x * d[i].x * steepness[i] * (float) Math.sin(f),
					d[i].x * steepness[i] * (float) Math.cos(f),
					-d[i].x * d[i].z * steepness[i] * (float) Math.sin(f)).normalize();

			Vector3f binormal = new Vector3f(-d[i].x * d[i].z * steepness[i] * (float) Math.sin(f),
					d[i].z * steepness[i] * (float) Math.cos(f),
					1 - d[i].z * d[i].z * steepness[i] * (float) Math.sin(f)).normalize();

			normal = normal.add(binormal.cross(tangent).normalize()).normalize();
		}
		return normal;
	}

	public float getWaterLevel() {
		return waterLevel;
	}

}
