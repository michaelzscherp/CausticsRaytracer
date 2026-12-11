package world;

import main.Main;
import util.CONST;
import util.Intersection;
import util.Ray;
import util.Util;
import util.Vector3f;

public class WaterGrid {
	private final int SIZE = 400;
	private Vector3f grid[][] = new Vector3f[SIZE][SIZE];
	private float waterLevel;

	public WaterGrid(float waterLevel) {
		this.waterLevel = waterLevel;
	}

	int waveCount = 4;
	float wavelength[] = { 50, 31, 18, 357 };
	Vector3f d[] = { new Vector3f(1, 0, 1).normalize(), new Vector3f(1f, 0, 0.6f).normalize(), new Vector3f(1, 0, 1.3f).normalize(),
			new Vector3f(1, 0, 0.9f).normalize() };
	float steepness[] = { 0.2f, 0.2f, 0.2f, 0.12f };

	public void createGrid() {
		for (int x = 0; x < SIZE; x++) {
			for (int z = 0; z < SIZE; z++) {
				grid[x][z] = new Vector3f(x * (CONST.WORLD_WIDTH / SIZE), waterLevel, z * (CONST.WORLD_WIDTH / SIZE));
				for (int i = 0; i < waveCount; i++) {

					float k = (float) (2 * Math.PI / wavelength[i]);
					float a = steepness[i] / k;
					float f = k * (d[i].dotProduct(new Vector3f(x, 0, z)) * (CONST.WORLD_WIDTH / SIZE)
							- (float) Math.sqrt(10 / k) * Main.TIME * 0.1f);

					grid[x][z] = grid[x][z]
							.add(new Vector3f((float) (a * Math.cos(f)), (float) (a * Math.sin(f)), (float) (a * Math.cos(f))));
				}

			}
		}
	}

	public Intersection findIntersection(Ray ray) {
		float offset = 0;
		for (int i = 0; i < waveCount; i++) {

			float k = (float) (2 * Math.PI / wavelength[i]);
			float a = steepness[i] / k;
			offset += a;
		}
		Vector3f pos = findApproxPosition(ray);
		if (pos != null)
			return checkGridTrianglesWithApprox(ray, pos, 3*offset);
		else
			return new Intersection(null, null, null, Float.MAX_VALUE);

	}


	private Vector3f findApproxPosition(Ray ray) {
		Vector3f pos = null;
		if (ray.dir.y < 0) {
			float k = (waterLevel - ray.base.y) / ray.dir.y;
			pos = ray.getPoint(k);
		}
		return pos;

	}

	private Intersection checkGridTrianglesWithApprox(Ray ray, Vector3f pos, float offset) {
		Intersection intersection = new Intersection(null, null, null, Float.MAX_VALUE);

		float distance = Float.MAX_VALUE;
		for (int i = (int) ((pos.x - offset) * (SIZE / CONST.WORLD_WIDTH)) + 1; i < (int) ((pos.x + offset) * (SIZE / CONST.WORLD_WIDTH))
				+ 1; i++) {
			for (int j = (int) ((pos.z - offset) * (SIZE / CONST.WORLD_WIDTH))
					+ 1; j < (int) ((pos.z + offset) * (SIZE / CONST.WORLD_WIDTH)) + 1; j++) {

				if (i > 0 && i < SIZE && j > 0 && j < SIZE) {

					distance = (float) (Math.min(distance, Util.checkTriangle(ray, grid[i][j], grid[i - 1][j - 1], grid[i - 1][j])));
					if (distance < intersection.distance) {
						intersection = new Intersection(null,
								grid[i - 1][j - 1].sub(grid[i][j]).cross(grid[i - 1][j].sub(grid[i][j])).normalize(),
								ray.getPoint(distance), distance);

					}
					distance = (float) (Math.min(distance, Util.checkTriangle(ray, grid[i][j], grid[i][j - 1], grid[i - 1][j - 1])));
					if (distance < intersection.distance) {
						intersection = new Intersection(null,
								grid[i][j - 1].sub(grid[i][j]).cross(grid[i - 1][j - 1].sub(grid[i][j])).normalize(),
								ray.getPoint(distance), distance);

					}
				}
			}
		}

		return intersection;
	}
}
