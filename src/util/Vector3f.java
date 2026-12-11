package util;

public class Vector3f {
	public float x = 0;
	public float y = 0;
	public float z = 0;

	public Vector3f(float x, float y, float z) {
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public Vector3f() {
	}

	public void set(float x, float y, float z) {
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public Vector3f normalize() {
		float length = length();

		return new Vector3f(x / length, y / length, z / length);
	}

	public float length() {
		return (float) Math.sqrt(x * x + y * y + z * z);
	}

	public Vector3f add(Vector3f other) {
		return new Vector3f(this.x + other.x, this.y + other.y, this.z + other.z);
	}

	public Vector3f sub(Vector3f other) {
		return new Vector3f(this.x - other.x, this.y - other.y, this.z - other.z);
	}

	public Vector3f mult(float factor) {
		return new Vector3f(this.x * factor, this.y * factor, this.z * factor);
	}

	public float dotProduct(Vector3f other) {
		return this.x * other.x + this.y * other.y + this.z * other.z;
	}

	public Vector3f cross(Vector3f other) {
		return new Vector3f(this.y * other.z - this.z * other.y, this.z * other.x - this.x * other.z, this.x * other.y - this.y * other.x);
	}

	public float calculateAngle(Vector3f other) {
		return (float) (Math.acos(this.dotProduct(other) / (this.length() * other.length())));
	}

	public float dist(Vector3f other) {
		return (float) Math.sqrt(((this.x - other.x) * (this.x - other.x)) + ((this.y - other.y) * (this.y - other.y))
				+ ((this.z - other.z) * (this.z - other.z)));
	}

	public String toString() {
		return "[" + x + ", " + y + ", " + z + "]";

	}
}
