package main;

import render.ImageCreator;
import render.PhotonMap;
import render.Renderer;
import render.VideoCreator;
import world.Camera;
import world.World;

public class Manager {

	private Camera cam;
	private World world;
	private Renderer renderer;
	private ImageCreator imageCreator;
	private VideoCreator videoCreator;
	private PhotonMap photonMap;

	public Manager() {

		cam = new Camera();
		world = new World();
		photonMap = new PhotonMap();
		renderer = new Renderer(world,photonMap);
		imageCreator = new ImageCreator();
		videoCreator = new VideoCreator();

		world.init();
	}

	public void createVideo() {
		videoCreator.init();

		while (videoCreator.isVideoDone()) {

			cam.init();
			renderer.init(world);
			imageCreator.init();
			renderer.traceRays(cam.getPixelRays());
			videoCreator.addImage(imageCreator.createBufferedImage(renderer.getImage()));

		}

		videoCreator.finishVideo();
	}

	public void createPicture() {
		cam.init();
		renderer.init(world);
		imageCreator.init();
		renderer.traceRays(cam.getPixelRays());
		imageCreator.createImage(renderer.getImage());
	}

}
