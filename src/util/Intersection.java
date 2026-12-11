package util;

import world.Entity;

public class Intersection {
	public Entity entity;
	public Vector3f normal;
	public Vector3f position;
	public float distance;
	public float index;
	public boolean isGround = false;

	public Intersection(Entity e, Vector3f normal, Vector3f position, float distance) {
		this.entity = e;
		this.normal = normal;
		this.position = position;
		this.distance = distance;
		this.index = 1;
	}

	public Intersection(Entity e, Vector3f normal, Vector3f position, float distance, float index) {
		this.entity = e;
		this.normal = normal;
		this.position = position;
		this.distance = distance;
		this.index = index;
	}
	
	public Intersection(Entity e, Vector3f normal, Vector3f position, float distance, float index,boolean isGround) {
		this.entity = e;
		this.normal = normal;
		this.position = position;
		this.distance = distance;
		this.index = index;
		this.isGround = isGround;
	}
}
