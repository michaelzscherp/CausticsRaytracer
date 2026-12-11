package render;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.Main;
import util.CONST;
import util.Color;

public class ImageCreator {

	private BufferedImage bufferedImage;

	public void init() {

		bufferedImage = new BufferedImage(CONST.D_WIDTH, CONST.D_HEIGHT, BufferedImage.TYPE_INT_RGB);

	}

	public void createImage(Color[][] image) {

		for (int x = 0; x < image.length; x++) {
			for (int y = 0; y < image[x].length; y++) {

				bufferedImage.setRGB(x, CONST.D_HEIGHT - y - 1, image[x][y].getRGB());
			}
		}

		File outputfile = new File("image" + String.format("%03d", Main.TIME) + ".jpg");
		try {
			ImageIO.write(bufferedImage, "jpg", outputfile);
			System.out.println("----IMAGE CREATED----");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public BufferedImage createBufferedImage(Color[][] image) {

		for (int x = 0; x < image.length; x++) {
			for (int y = 0; y < image[x].length; y++) {

				bufferedImage.setRGB(x, CONST.D_HEIGHT - y - 1, image[x][y].getRGB());
			}
		}

		return bufferedImage;
	}
}
