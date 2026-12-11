package render;

import java.util.ArrayList;
import java.util.Random;

import util.CONST;
import util.Color;
import util.Util;
import util.Vector3f;
import world.Ground;
import world.Light;
import world.Water;

public class PhotonMap {

	private int photonsPerChunk = 40;

	private int chunkSize = 2;
	private float waterDepth = 200;
	private Random random = new Random();
	public ArrayList<Vector3f> photons[][] = new ArrayList[(int) (CONST.WORLD_WIDTH / chunkSize)][(int) (CONST.WORLD_HEIGHT / chunkSize)];

	public void createMap() {
		Water w = new Water(Color.BLUE, -1, 0.5f, 0.7f, 0.3f);
		Light l = new Light(new Vector3f(200, 1000, 400), new Color(155, 200, 200), 2f);
		Ground g = new Ground(Color.RED, -100, 0.0f, 0.0f, 1f);

		// init
		for (int i = 0; i < (int) (CONST.WORLD_WIDTH / chunkSize); i++)
			for (int j = 0; j < (int) (CONST.WORLD_WIDTH / chunkSize); j++)
				photons[i][j] = new ArrayList<Vector3f>();

		// loop through chunks
		for (int x = 0; x < CONST.WORLD_WIDTH; x += chunkSize) {
			for (int z = 0; z < CONST.WORLD_WIDTH; z += chunkSize) {

				for (int i = 0; i < photonsPerChunk; i++) {
					shootPhoton(w, g,l, x, z);
				}

			}
		}

	}

	private void shootPhoton(Water w, Ground g, Light l, int x, int z) {
		float posX = x + random.nextFloat() * chunkSize;
		float posZ = z + random.nextFloat() * chunkSize;
		Vector3f refractedDir = Util.calculateRefractedRay(new Vector3f(l.getPosition().x - posX, l.getPosition().y, l.getPosition().z- posZ).mult(-1),
				w.getNormal(new Vector3f(posX, 0, posZ)), 1, 1.5f);
		refractedDir = refractedDir.mult(waterDepth / refractedDir.y);

		posX = posX + refractedDir.x;
		posZ = posZ + refractedDir.z;
		if (posX >= 0 && posX < CONST.WORLD_WIDTH && posZ >= 0 && posZ < CONST.WORLD_HEIGHT) {
			photons[(int) posX / chunkSize][(int) posZ / chunkSize].add(new Vector3f(posX, -200, posZ));

		}

	}

	public int checkPosition(Vector3f pos, float radius) {
		int count = 0;
		int x = (int) pos.x / chunkSize;
		int z = (int) pos.z / chunkSize;
		for (int i = x - 1; i <= x + 1; i++) {
			for (int j = z - 1; j <= z + 1; j++) {
				if (i >= 0 && i < CONST.WORLD_WIDTH / chunkSize && j >= 0 && j < CONST.WORLD_HEIGHT / chunkSize) {

					for (Vector3f photon : photons[i][j]) {

						if (pos.dist(photon) < radius) {
							count++;
						}
					}
				}
			}
		}
		return count;
	}

}
