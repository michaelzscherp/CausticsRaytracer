package world;

import main.Main;
import util.CONST;
import util.Ray;
import util.Vector3f;

public class Camera {

	private Vector3f front = new Vector3f();
	private Vector3f up = new Vector3f();
	private Vector3f right = new Vector3f();
	private Vector3f dispPos = new Vector3f();
	private float originDistance = 30;

	private Ray[][] pixelRays = new Ray[CONST.D_WIDTH][CONST.D_HEIGHT];

	public void init() {

		front = new Vector3f(0, -1, 1).normalize();
		up = new Vector3f(0, 1, 1).normalize();
		right.set(1, 0, 0);
		dispPos.set(CONST.WORLD_WIDTH/2 + Main.TIME/10, 800, CONST.WORLD_HEIGHT/2-1000);
		setPixelRays();
		originDistance = 15 + Main.TIME/2;

	}

	private void setPixelRays() {
		Vector3f origin = dispPos.sub(front.mult(originDistance));
		for (int x = 0; x < CONST.D_WIDTH; x++) {
			for (int y = 0; y < CONST.D_HEIGHT; y++) {
				Vector3f base = dispPos.add(
						right.mult((x - CONST.D_WIDTH / 2) * CONST.PIXEL_SIZE).add(up.mult((y - CONST.D_HEIGHT / 2) * CONST.PIXEL_SIZE)));
				pixelRays[x][y] = new Ray(base, base.sub(origin).normalize());
			}
		}
	}

	public Ray[][] getPixelRays() {
		return pixelRays;
	}

}
