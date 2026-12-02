package dev.crydafan.ppm;

import java.io.*;

public class PpmIO {
    public static PpmImage readImage(String path) {
        int width;
        int height;
        int maxValue;
        PpmImage plane;
        try (PpmParser parser = new PpmParser(path)) {
            width = parser.nextInt();
            height = parser.nextInt();
            maxValue = parser.nextInt();
            if (width <= 0 || height <= 0 || maxValue <= 0) {
                throw new IllegalArgumentException("Invalid image format");
            }
            plane = new PpmImage(width, height);
            for (int i = 0; i < width * height; i++) {
                plane.redPlane.data[i] = (short) parser.nextInt();
                if (plane.redPlane.data[i] > maxValue) {
                    throw new IllegalArgumentException("Image " + path + " is too large");
                }
                plane.greenPlane.data[i] = (short) parser.nextInt();
                if (plane.greenPlane.data[i] > maxValue) {
                    throw new IllegalArgumentException("Image " + path + " is too large");
                }
                plane.bluePlane.data[i] = (short) parser.nextInt();
                if (plane.bluePlane.data[i] > maxValue) {
                    throw new IllegalArgumentException("Image " + path + " is too large");
                }
            }
            return plane;
        } catch (IOException e) {
            System.err.println("Error reading file: " + path + ": " + e.getMessage());
            return null;
        }
    }

//    public static boolean writeImage(String path, PpmImage image) {
//    }
}
