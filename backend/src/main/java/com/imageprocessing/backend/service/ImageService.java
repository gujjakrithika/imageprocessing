package com.imageprocessing.backend.service;

import org.springframework.stereotype.Service;

import java.awt.image.BufferedImage;

@Service
public class ImageService {

    // Convert image to 1D pixel array
    public int[] convertToPixelArray(BufferedImage image) {

        int width = image.getWidth();
        int height = image.getHeight();

        int[] pixels = new int[width * height];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                // KEY LINE: extract RGB value
                int rgb = image.getRGB(x, y);

                // convert 2D → 1D index
                int index = y * width + x;

                pixels[index] = rgb;
            }
        }

        return pixels;
    }
    public BufferedImage convertToGrayscale(BufferedImage image) {

    int width = image.getWidth();
    int height = image.getHeight();

    BufferedImage grayImage =
            new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

    for (int y = 0; y < height; y++) {

        for (int x = 0; x < width; x++) {

            int rgb = image.getRGB(x, y);

            int red = (rgb >> 16) & 0xFF;
            int green = (rgb >> 8) & 0xFF;
            int blue = rgb & 0xFF;

            int gray = (red + green + blue) / 3;

            int grayRgb =
                    (gray << 16) |
                    (gray << 8) |
                    gray;

            grayImage.setRGB(x, y, grayRgb);
        }
    }

    return grayImage;
}
public BufferedImage adjustBrightness(
        BufferedImage image,
        int brightness) {

    int width = image.getWidth();
    int height = image.getHeight();

    BufferedImage brightImage =
            new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

    for (int y = 0; y < height; y++) {

        for (int x = 0; x < width; x++) {

            int rgb = image.getRGB(x, y);

            int red = (rgb >> 16) & 0xFF;
            int green = (rgb >> 8) & 0xFF;
            int blue = rgb & 0xFF;

            red = Math.min(255, Math.max(0, red + brightness));
            green = Math.min(255, Math.max(0, green + brightness));
            blue = Math.min(255, Math.max(0, blue + brightness));

            int newRgb =
                    (red << 16) |
                    (green << 8) |
                    blue;

            brightImage.setRGB(x, y, newRgb);
        }
    }

    return brightImage;
}
public BufferedImage adjustContrast(
        BufferedImage image,
        double factor) {

    int width = image.getWidth();
    int height = image.getHeight();

    BufferedImage contrastImage =
            new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

    for (int y = 0; y < height; y++) {

        for (int x = 0; x < width; x++) {

            int rgb = image.getRGB(x, y);

            int red = (rgb >> 16) & 0xFF;
            int green = (rgb >> 8) & 0xFF;
            int blue = rgb & 0xFF;

            red = (int) ((red - 128) * factor + 128);
            green = (int) ((green - 128) * factor + 128);
            blue = (int) ((blue - 128) * factor + 128);

            red = Math.min(255, Math.max(0, red));
            green = Math.min(255, Math.max(0, green));
            blue = Math.min(255, Math.max(0, blue));

            int newRgb =
                    (red << 16) |
                    (green << 8) |
                    blue;

            contrastImage.setRGB(x, y, newRgb);
        }
    }

    return contrastImage;
}
public BufferedImage flipHorizontal(BufferedImage image) {

    int width = image.getWidth();
    int height = image.getHeight();

    BufferedImage flippedImage =
            new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

    for (int y = 0; y < height; y++) {

        for (int x = 0; x < width; x++) {

            int rgb = image.getRGB(x, y);

            int newX = width - 1 - x;

            flippedImage.setRGB(newX, y, rgb);
        }
    }

    return flippedImage;
}
public BufferedImage flipVertical(BufferedImage image) {

    int width = image.getWidth();
    int height = image.getHeight();

    BufferedImage flippedImage =
            new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

    for (int y = 0; y < height; y++) {

        for (int x = 0; x < width; x++) {

            int rgb = image.getRGB(x, y);

            int newY = height - 1 - y;

            flippedImage.setRGB(x, newY, rgb);
        }
    }

    return flippedImage;
}
public BufferedImage rotate90Clockwise(BufferedImage image) {

    int width = image.getWidth();
    int height = image.getHeight();

    BufferedImage rotatedImage =
            new BufferedImage(height, width, BufferedImage.TYPE_INT_RGB);

    for (int y = 0; y < height; y++) {

        for (int x = 0; x < width; x++) {

            int rgb = image.getRGB(x, y);

            int newX = height - 1 - y;
            int newY = x;

            rotatedImage.setRGB(newX, newY, rgb);
        }
    }

    return rotatedImage;
}
public BufferedImage zoomIn(BufferedImage image, int factor) {

    int width = image.getWidth();
    int height = image.getHeight();

    int newWidth = width * factor;
    int newHeight = height * factor;

    BufferedImage zoomedImage =
            new BufferedImage(newWidth, newHeight, BufferedImage.TYPE_INT_RGB);

    for (int y = 0; y < newHeight; y++) {

        for (int x = 0; x < newWidth; x++) {

            int originalX = x / factor;
            int originalY = y / factor;

            int rgb = image.getRGB(originalX, originalY);

            zoomedImage.setRGB(x, y, rgb);
        }
    }

    return zoomedImage;
}
public BufferedImage zoomOut(BufferedImage image, int factor) {

    int width = image.getWidth();
    int height = image.getHeight();

    int newWidth = width / factor;
    int newHeight = height / factor;

    BufferedImage zoomedImage =
            new BufferedImage(newWidth, newHeight, BufferedImage.TYPE_INT_RGB);

    for (int y = 0; y < newHeight; y++) {

        for (int x = 0; x < newWidth; x++) {

            int originalX = x * factor;
            int originalY = y * factor;

            int rgb = image.getRGB(originalX, originalY);

            zoomedImage.setRGB(x, y, rgb);
        }
    }

    return zoomedImage;
}
public BufferedImage blurImage(BufferedImage image) {

    int width = image.getWidth();
    int height = image.getHeight();

    BufferedImage blurredImage =
            new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

    for (int y = 1; y < height - 1; y++) {

        for (int x = 1; x < width - 1; x++) {

            int redSum = 0;
            int greenSum = 0;
            int blueSum = 0;

            for (int dy = -1; dy <= 1; dy++) {

                for (int dx = -1; dx <= 1; dx++) {

                    int rgb = image.getRGB(x + dx, y + dy);

                    redSum += (rgb >> 16) & 0xFF;
                    greenSum += (rgb >> 8) & 0xFF;
                    blueSum += rgb & 0xFF;
                }
            }

            int red = redSum / 9;
            int green = greenSum / 9;
            int blue = blueSum / 9;

            int newRgb =
                    (red << 16) |
                    (green << 8) |
                    blue;

            blurredImage.setRGB(x, y, newRgb);
        }
    }

    return blurredImage;
}
public BufferedImage sharpenImage(BufferedImage image) {

    int width = image.getWidth();
    int height = image.getHeight();

    BufferedImage sharpenedImage =
            new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

    int[][] kernel = {
            {0, -1, 0},
            {-1, 5, -1},
            {0, -1, 0}
    };

    for (int y = 1; y < height - 1; y++) {

        for (int x = 1; x < width - 1; x++) {

            int red = 0;
            int green = 0;
            int blue = 0;

            for (int ky = -1; ky <= 1; ky++) {

                for (int kx = -1; kx <= 1; kx++) {

                    int rgb = image.getRGB(x + kx, y + ky);

                    int weight = kernel[ky + 1][kx + 1];

                    red += ((rgb >> 16) & 0xFF) * weight;
                    green += ((rgb >> 8) & 0xFF) * weight;
                    blue += (rgb & 0xFF) * weight;
                }
            }

            red = Math.min(255, Math.max(0, red));
            green = Math.min(255, Math.max(0, green));
            blue = Math.min(255, Math.max(0, blue));

            int newRgb =
                    (red << 16) |
                    (green << 8) |
                    blue;

            sharpenedImage.setRGB(x, y, newRgb);
        }
    }

    return sharpenedImage;
}
public BufferedImage layerImages(
        BufferedImage image1,
        BufferedImage image2) {

    int width = Math.min(
            image1.getWidth(),
            image2.getWidth());

    int height = Math.min(
            image1.getHeight(),
            image2.getHeight());

    BufferedImage layeredImage =
            new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

    for (int y = 0; y < height; y++) {

        for (int x = 0; x < width; x++) {

            int rgb1 = image1.getRGB(x, y);
            int rgb2 = image2.getRGB(x, y);

            int red =
                    (((rgb1 >> 16) & 0xFF) +
                     ((rgb2 >> 16) & 0xFF)) / 2;

            int green =
                    (((rgb1 >> 8) & 0xFF) +
                     ((rgb2 >> 8) & 0xFF)) / 2;

            int blue =
                    ((rgb1 & 0xFF) +
                     (rgb2 & 0xFF)) / 2;

            int newRgb =
                    (red << 16) |
                    (green << 8) |
                    blue;

            layeredImage.setRGB(x, y, newRgb);
        }
    }

    return layeredImage;
}
public String detectShape(BufferedImage image) {

    int width = image.getWidth();
    int height = image.getHeight();

    int minX = width;
    int minY = height;

    int maxX = 0;
    int maxY = 0;

    boolean found = false;

    for (int y = 0; y < height; y++) {

        for (int x = 0; x < width; x++) {

            int rgb = image.getRGB(x, y);

            int red = (rgb >> 16) & 0xFF;
            int green = (rgb >> 8) & 0xFF;
            int blue = rgb & 0xFF;

            int gray = (red + green + blue) / 3;

            if (gray < 100) {

                found = true;

                minX = Math.min(minX, x);
                minY = Math.min(minY, y);

                maxX = Math.max(maxX, x);
                maxY = Math.max(maxY, y);
            }
        }
    }

    if (!found) {
        return "No Shape Found";
    }

    int shapeWidth = maxX - minX;
    int shapeHeight = maxY - minY;

    if (Math.abs(shapeWidth - shapeHeight) < 10) {
        return "Square Detected";
    }

    return "Rectangle Detected";
}
public BufferedImage removeBackground(BufferedImage image) {

    int width = image.getWidth();
    int height = image.getHeight();

    BufferedImage output =
            new BufferedImage(
                    width,
                    height,
                    BufferedImage.TYPE_INT_ARGB);

    for (int y = 0; y < height; y++) {

        for (int x = 0; x < width; x++) {

            int rgb = image.getRGB(x, y);

            int red = (rgb >> 16) & 0xFF;
            int green = (rgb >> 8) & 0xFF;
            int blue = rgb & 0xFF;

            if (red > 240 && green > 240 && blue > 240) {

                output.setRGB(x, y, 0x00000000);

            } else {

                output.setRGB(x, y, rgb);
            }
        }
    }

    return output;
}
}