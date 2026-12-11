package render;

import util.CONST;
import util.Color;
import util.Intersection;
import util.Ray;
import util.Vector3f;
import util.Util;
import world.Entity;
import world.Light;
import world.World;

public class Renderer {
	private Color[][] image;
	private World world;
	private PhotonMap photonMap;

	public Renderer(World world, PhotonMap photonMap) {
		this.world = world;
		this.photonMap = photonMap;
	}

	public void init(World world) {
		image = new Color[CONST.D_WIDTH][CONST.D_HEIGHT];
		photonMap.createMap();
	}

	public void traceRays(Ray[][] rays) {
		System.out.println("Tracing started");
		long start = System.currentTimeMillis();

		for (int x = 0; x < CONST.D_WIDTH; x++) {
			for (int y = 0; y < CONST.D_HEIGHT; y++) {

				Util.printProgress(x, y);
				image[x][y] = traceRay(rays[x][y], 1, 0);

			}
		}

		System.out.println("Progress: Done");
		System.out.println("Total trace time: " + (System.currentTimeMillis() - start) + "ms");
	}

	private Color traceRay(Ray ray, float currentMedium, int depth) {

		if (depth > CONST.MAX_RAY_DEPTH)
			return CONST.BACKGROUND_COLOR;

		Intersection intersection = findIntersection(ray);

		if (intersection == null) {
			return CONST.BACKGROUND_COLOR;
		}

		Color color = new Color();

		Color reflectionColor = new Color();
		if (intersection.entity.isReflective()) {
			Ray reflectionRay = new Ray(intersection.position, Util.calculateReflectedRay(ray.dir, intersection.normal));
			reflectionColor = traceRay(reflectionRay, currentMedium, depth + 1);
		}

		Color refractionColor = new Color();
		if (intersection.entity.isTransparent()) {
			Ray refractionRay = new Ray(intersection.position,
					Util.calculateRefractedRay(ray.dir, intersection.normal, currentMedium, intersection.index));
			refractionColor = traceRay(refractionRay, intersection.index, depth + 1);
		}

		for (Light l : world.getLights()) {

			Ray toLight = new Ray(intersection.position, l.getPosition().sub(intersection.position).normalize());
			Color lightColor = l.getColor().setBrightness(l.getBrightness());

			float angle = intersection.normal.calculateAngle(toLight.dir);

			// normal lighting
			float brightness = 0.2f;
			if (angle >= 0 && angle <= Math.PI / 2) {
				brightness += (float) (Math.PI / 2 - angle) * 0.6f;
			}

			// specular lighting

			Vector3f reflectedLightDir = Util.calculateReflectedRay(intersection.position.sub(l.getPosition()).mult(-1), intersection.normal)
					.normalize();
			float specFac = (float) Math.pow(reflectedLightDir.dotProduct(ray.dir), 133) * intersection.entity.getReflectivity();

			// mix lighting
			color = color.add(l.getColor().setBrightness(specFac * 0.5f));
			color = color.add(intersection.entity.getColor().mult(lightColor)).setBrightness(brightness);

		}
		if (intersection.isGround) {
			int amount = photonMap.checkPosition(intersection.position, 1.0f);

			color = color.add(new Color(amount, amount, amount));

		}

		color = color.setBrightness(intersection.entity.getSmooth())
				.add(reflectionColor.setBrightness(intersection.entity.getReflectivity()))
				.add(refractionColor.setBrightness(intersection.entity.getTransparenty()));

		return color;
	}

	private Intersection findIntersection(Ray ray) {
		Intersection intersection = null;
		float shortestDistance = CONST.MAX_RENDER_DISTANCE;

		for (Entity e : world.getEntities()) {
			Intersection temp = e.checkForIntersection(ray);
			if (temp != null && temp.distance < shortestDistance) {
				intersection = temp;
				shortestDistance = intersection.distance;
			}
		}
		return intersection;
	}

	public Color[][] getImage() {
		return image;
	}

}
