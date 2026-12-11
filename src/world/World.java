package world;

import java.util.ArrayList;
import java.util.List;

import main.Main;
import util.CONST;
import util.Color;
import util.Vector3f;

public class World {

	private List<Entity> entities = new ArrayList<Entity>();
	private List<Light> lights = new ArrayList<Light>();

	public void init() {

		entities.add(new Water(new Color(40, 40, 255), 0, 0.6f, 0.2f, 0.6f));
		entities.add(new Ground(new Color(189, 147, 40), -200, 0.0f, 0.0f, 1f));


		lights.add(new Light(new Vector3f(200, 1000, 400), new Color(155, 200, 200), 2f));

		Vector3f pos = new Vector3f(500, 0, 400);
		int waveCount = 4;
		float wavelength[] = { 50, 31, 18, 357 };
		Vector3f d[] = { new Vector3f(1, 0, 1).normalize(), new Vector3f(1f, 0, 0.6f).normalize(), new Vector3f(1, 0, 1.3f).normalize(),
				new Vector3f(1, 0, 0.9f).normalize() };
		float steepness[] = { 0.2f, 0.2f, 0.2f, 0.12f };

		for (int i = 0; i < waveCount; i++) {

			float k = (float) (2 * Math.PI / wavelength[i]);
			float a = steepness[i] / k;
			float f = k * (d[i].dotProduct(new Vector3f(pos.x, 0, pos.z)) - (float) Math.sqrt(10 / k) * Main.TIME * 0.1f);

			pos = pos.add(new Vector3f((float) (a * Math.cos(f)), (float) (a * Math.sin(f)), (float) (a * Math.cos(f))));
		}

		entities.add(new Sphere(Color.WHITE, pos, 100, 0.3f, 0.0f, 0.8f, 1.0f));
	}

	public List<Entity> getEntities() {
		return entities;
	}

	public List<Light> getLights() {
		return lights;
	}

}
