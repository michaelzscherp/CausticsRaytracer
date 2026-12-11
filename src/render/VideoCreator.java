package render;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import org.jcodec.api.awt.AWTSequenceEncoder;
import org.jcodec.common.io.NIOUtils;
import org.jcodec.common.model.Rational;

public class VideoCreator {

	private int framesToEncode = 0;
	private float duration = 1;
	private AWTSequenceEncoder enc;
	public static int currentFrame = 0;

	public void init() {
		framesToEncode = (int) (30 * duration);
		try {
			enc = AWTSequenceEncoder.create30Fps(new File("video.avi"));

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	public void addImage(BufferedImage image) {
		try {
			enc.encodeImage(image);
			currentFrame++;
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public boolean isVideoDone() {
		return currentFrame < framesToEncode;
	}

	public void finishVideo() {

		try {
			enc.finish();
			System.out.println("----VIDEO CREATED----");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}