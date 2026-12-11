package util;

public class Ray {
	public Vector3f base = new Vector3f(0, 0, 0);
	public Vector3f dir = new Vector3f(0, 0, 0);

	public Ray(Vector3f base, Vector3f direction) {
		this.base = base;
		this.dir = direction;
	}

	public Ray(float base_x, float base_y, float base_z, float direction_x, float direction_y, float direction_z) {
		this.base.x = base_x;
		this.base.y = base_y;
		this.base.z = base_z;
		this.dir.x = direction_x;
		this.dir.y = direction_y;
		this.dir.z = direction_z;

	}
	
	
	
	public Vector3f getPoint(float k) {
		return base.add(dir.mult(k));
	}

}
