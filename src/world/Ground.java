package world;

import util.CONST;
import util.Color;
import util.Intersection;
import util.Ray;
import util.Vector3f;

public class Ground extends Entity {

	private float groundLevel;
	public Ground(Color color, float groundLevel, float reflectivity, float transparenty, float smooth) {
		super(color, reflectivity, transparenty, smooth, 1.5f, new Vector3f());
		this.groundLevel = groundLevel;
	}


	public Intersection checkForIntersection(Ray ray) {
		if (ray.base.y > groundLevel && ray.dir.y < 0) {
			float k = (groundLevel - ray.base.y) / ray.dir.y;

			Vector3f pos = new Vector3f(ray.getPoint(k).x, groundLevel, ray.getPoint(k).z);
			if (pos.x > 0 && pos.x < CONST.WORLD_WIDTH && pos.z > 0 && pos.z < CONST.WORLD_HEIGHT && k > CONST.ACCURACY
					&& k < CONST.MAX_RENDER_DISTANCE) {

				return new Intersection(this, new Vector3f(0, 1, 0), pos, k, 1, true);

			}
		}
		return null;
	}

}
