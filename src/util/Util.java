package util;

public class Util {

	public static void printProgress(int x, int y) {
		if ((x * CONST.D_HEIGHT + y) % (CONST.D_WIDTH * CONST.D_HEIGHT / 10) == 0) {
			System.out.println("Progress: " + (x * CONST.D_HEIGHT + y) / (CONST.D_WIDTH * CONST.D_HEIGHT / 100) + "%");
		}
	}

	public static Vector3f calculateReflectedRay(Vector3f incomingDirection, Vector3f normal) {

		return incomingDirection.sub(normal.mult(2 * incomingDirection.dotProduct(normal)));
	}

	public static Vector3f calculateRefractedRay(Vector3f incomingDirection, Vector3f normal, float n1, float n2) {
		incomingDirection = incomingDirection.normalize();

		float angle1 = (float) Math.acos(incomingDirection.mult(-1).dotProduct(normal) / (normal.length() * incomingDirection.length()));
		float angle2 = (float) Math.asin(Math.sqrt(1 - Math.pow(Math.cos(angle1), 2))) * (n1 / n2);

		return incomingDirection.mult(n1 / n2)
				.add(normal.mult((float) (Math.cos(angle1) * (n1 / n2) - Math.sqrt(1 - Math.pow(Math.sin(angle2), 2))))).normalize();

	}

	// returns true if intersects
	public static boolean checkForSphereIntersection(Ray ray, Vector3f pos, float radius) {

		return Math.pow(ray.dir.dotProduct(ray.base.sub(pos)), 2) - (Math.pow(ray.base.sub(pos).length(), 2) - radius * radius) >= 0;
	}

	public static float checkTriangle(Ray ray, Vector3f v0, Vector3f v1, Vector3f v2) {
		Vector3f normal = v1.sub(v0).cross(v2.sub(v0));

		if (ray.dir.dotProduct(normal) == 0) {
			return Float.MAX_VALUE;
		}

		float t = v1.sub(ray.base).dotProduct(normal) / ray.dir.dotProduct(normal);

		if (t > 0) {
			Vector3f point = ray.getPoint(t);

			float d0 = normal.dotProduct(v1.sub(v0).cross(point.sub(v0)));
			float d1 = normal.dotProduct(v2.sub(v1).cross(point.sub(v1)));
			float d2 = normal.dotProduct(v0.sub(v2).cross(point.sub(v2)));
			
			if(d0 >0 && d1>0&& d2 >0) {
				return t;
			}

		}

		return Float.MAX_VALUE;
	}

}
