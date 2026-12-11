package world;

import util.CONST;
import util.Color;
import util.Intersection;
import util.Ray;
import util.Vector3f;

public class Sphere extends Entity {

	float radius;

	public Sphere(Color color, Vector3f position, float radius) {
		super(color, 0.3f, 0.6f, 0.5f, 1.12f, position);
		this.radius = radius;
	}

	public Sphere(Color color, Vector3f position, float radius, float reflectivity, float transparenty, float smooth, float index) {
		super(color, reflectivity, transparenty, smooth, index, position);
		this.radius = radius;
	}

	public Intersection checkForIntersection(Ray ray) {

		float s = (float) (Math.pow(ray.dir.dotProduct(ray.base.sub(getPosition())), 2)
				- (Math.pow(ray.base.sub(getPosition()).length(), 2) - radius * radius));

		if (s < 0)
			return null;

		float t = -(ray.dir.dotProduct(ray.base.sub(getPosition())));

		float d = (float) Math.min(Math.max(CONST.ACCURACY, t + Math.sqrt(s)), Math.max(CONST.ACCURACY, t - Math.sqrt(s)));

		if (d == CONST.ACCURACY)
			return null;

		Vector3f intersectionPoint = ray.getPoint(d);

		Vector3f normal = intersectionPoint.sub(getPosition()).normalize();

		if (normal.dotProduct(ray.dir) > 0)
			return new Intersection(this, normal.mult(-1), intersectionPoint, d, 1);
		else
			return new Intersection(this, normal, intersectionPoint, d, this.getRefractionIndex());

	}

}
