package main;

public class Main {

	public static int TIME = 0;

	public static void main(String[] args) {
		while (TIME < 240) {
			new Manager().createPicture();
			TIME += 2;
		}

	}

}