package com.imageprocessing.backend.controller;
import com.imageprocessing.backend.service.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/image")
public class ImageController {
    @GetMapping("/test")
public String test() {
    return "CONTROLLER WORKING";
}
    @Autowired
private ImageService imageService;
    @PostMapping("/upload")
    public Map<String, Object> uploadImage(@RequestParam("image") MultipartFile file) {
        System.out.println(">>> CONTROLLER HIT");

        Map<String, Object> response = new HashMap<>();

        try {
            BufferedImage image = ImageIO.read(file.getInputStream());

            if (image == null) {
                response.put("error", "Invalid image file");
                return response;
            }
            int[] pixels = imageService.convertToPixelArray(image);
            BufferedImage grayImage = imageService.convertToGrayscale(image);
            ImageIO.write(grayImage, "png",
        new java.io.File("grayscale_output.png"));
            int width = image.getWidth();
            int height = image.getHeight();

            response.put("message", "Image uploaded successfully");
            response.put("width", width);
            response.put("height", height);
            response.put("pixels", pixels.length);
            response.put("grayscaleCreated", true);
        } catch (IOException e) {
            response.put("error", "Failed to read image");
        }

        return response;
    }
    @PostMapping("/grayscale")
public Map<String, Object> grayscaleImage(
        @RequestParam("image") MultipartFile file) {

    Map<String, Object> response = new HashMap<>();

    try {

        BufferedImage image =
                ImageIO.read(file.getInputStream());

        if (image == null) {
            response.put("error", "Invalid image");
            return response;
        }

        BufferedImage grayImage =
                imageService.convertToGrayscale(image);

        ImageIO.write(
                grayImage,
                "png",
                new java.io.File("outputs/grayscale_output.png")
        );

        response.put("message", "Grayscale successful");

    } catch (IOException e) {

        response.put("error", e.getMessage());
    }

    return response;
}
    @PostMapping("/brightness")
public Map<String, Object> adjustBrightness(
        @RequestParam("image") MultipartFile file,
        @RequestParam("brightness") int brightness) {
    System.out.println("Brightness value = " + brightness);
    Map<String, Object> response = new HashMap<>();

    try {

        BufferedImage image = ImageIO.read(file.getInputStream());

        if (image == null) {
            response.put("error", "Invalid image");
            return response;
        }

        BufferedImage brightImage =
                imageService.adjustBrightness(image, brightness);

        ImageIO.write(
                brightImage,
                "png",
                new java.io.File("outputs/brightness_output.png")
        );

        response.put("message", "Brightness adjusted successfully");
        response.put("brightness", brightness);

    } catch (IOException e) {
        response.put("error", e.getMessage());
    }

    return response;
}
@PostMapping("/contrast")
public Map<String, Object> adjustContrast(
        @RequestParam("image") MultipartFile file,
        @RequestParam("contrast") double contrast) {
    System.out.println("contrast value = " + contrast);
    Map<String, Object> response = new HashMap<>();

    try {

        BufferedImage image = ImageIO.read(file.getInputStream());

        if (image == null) {
            response.put("error", "Invalid image");
            return response;
        }

        BufferedImage contrastImage =
                imageService.adjustContrast(image, contrast);

        ImageIO.write(
                contrastImage,
                "png",
                new java.io.File("outputs/contrast_output.png")
        );

        response.put("message", "Contrast adjusted successfully");
        response.put("contrast", contrast);

    } catch (IOException e) {
        response.put("error", e.getMessage());
    }

    return response;
}
@PostMapping("/flip-horizontal")
public Map<String, Object> flipHorizontal(
        @RequestParam("image") MultipartFile file) {

    Map<String, Object> response = new HashMap<>();

    try {

        BufferedImage image = ImageIO.read(file.getInputStream());

        if (image == null) {
            response.put("error", "Invalid image");
            return response;
        }

        BufferedImage flippedImage =
                imageService.flipHorizontal(image);

        ImageIO.write(
                flippedImage,
                "png",
                new java.io.File("outputs/horizontal_flip_output.png")
        );

        response.put("message", "Image flipped successfully");

    } catch (IOException e) {
        response.put("error", e.getMessage());
    }

    return response;
}
@PostMapping("/flip-vertical")
public Map<String, Object> flipVertical(
        @RequestParam("image") MultipartFile file) {

    Map<String, Object> response = new HashMap<>();

    try {

        BufferedImage image = ImageIO.read(file.getInputStream());

        if (image == null) {
            response.put("error", "Invalid image");
            return response;
        }

        BufferedImage flippedImage =
                imageService.flipVertical(image);

        ImageIO.write(
                flippedImage,
                "png",
                new java.io.File("outputs/vertical_flip_output.png")
        );

        response.put("message", "Vertical flip successful");

    } catch (IOException e) {
        response.put("error", e.getMessage());
    }

    return response;
}
@PostMapping("/rotate")
public Map<String, Object> rotateImage(
        @RequestParam("image") MultipartFile file) {

    Map<String, Object> response = new HashMap<>();

    try {

        BufferedImage image = ImageIO.read(file.getInputStream());

        if (image == null) {
            response.put("error", "Invalid image");
            return response;
        }

        BufferedImage rotatedImage =
                imageService.rotate90Clockwise(image);

        ImageIO.write(
                rotatedImage,
                "png",
                new java.io.File("outputs/rotated_output.png")
        );

        response.put("message", "Rotation successful");

    } catch (IOException e) {
        response.put("error", e.getMessage());
    }

    return response;
}
@PostMapping("/zoom-in")
public Map<String, Object> zoomIn(
        @RequestParam("image") MultipartFile file,
        @RequestParam("factor") int factor) {

    Map<String, Object> response = new HashMap<>();

    try {
        System.out.println("Factor = " + factor);
        BufferedImage image = ImageIO.read(file.getInputStream());

        if (image == null) {
            response.put("error", "Invalid image");
            return response;
        }
        System.out.println("Original Width = " + image.getWidth());
        System.out.println("Original Height = " + image.getHeight());
        BufferedImage zoomedImage =
                imageService.zoomIn(image, factor);

        boolean saved = ImageIO.write(
                zoomedImage,
                "png",
                new java.io.File("outputs/zoom_in_output.png")
        );

        response.put("message", "Zoom in successful");
        response.put("factor", factor);

    } catch (IOException e) {
        e.printStackTrace();
        response.put("error", e.getMessage());
    }

    return response;
}
@PostMapping("/zoom-out")
public Map<String, Object> zoomOut(
        @RequestParam("image") MultipartFile file,
        @RequestParam("factor") int factor) {

    Map<String, Object> response = new HashMap<>();

    try {

        BufferedImage image = ImageIO.read(file.getInputStream());

        if (image == null) {
            response.put("error", "Invalid image");
            return response;
        }

        BufferedImage zoomedImage =
                imageService.zoomOut(image, factor);

        ImageIO.write(
                zoomedImage,
                "png",
                new java.io.File("outputs/zoom_out_output.png")
        );

        response.put("message", "Zoom out successful");
        response.put("factor", factor);

    } catch (IOException e) {
        response.put("error", e.getMessage());
    }

    return response;
}
@PostMapping("/blur")
public Map<String, Object> blurImage(
        @RequestParam("image") MultipartFile file) {

    Map<String, Object> response = new HashMap<>();

    try {

        BufferedImage image = ImageIO.read(file.getInputStream());

        if (image == null) {
            response.put("error", "Invalid image");
            return response;
        }

        BufferedImage blurredImage =
                imageService.blurImage(image);

        ImageIO.write(
                blurredImage,
                "png",
                new java.io.File("outputs/blur_output.png")
        );

        response.put("message", "Blur successful");

    } catch (IOException e) {
        response.put("error", e.getMessage());
    }

    return response;
}
@PostMapping("/sharpen")
public Map<String, Object> sharpenImage(
        @RequestParam("image") MultipartFile file) {

    Map<String, Object> response = new HashMap<>();

    try {

        BufferedImage image = ImageIO.read(file.getInputStream());

        if (image == null) {
            response.put("error", "Invalid image");
            return response;
        }

        BufferedImage sharpenedImage =
                imageService.sharpenImage(image);

        ImageIO.write(
                sharpenedImage,
                "png",
                new java.io.File("outputs/sharpen_output.png")
        );

        response.put("message", "Sharpen successful");

    } catch (IOException e) {
        response.put("error", e.getMessage());
    }

    return response;
}
@PostMapping("/layer")
public Map<String, Object> layerImages(
        @RequestParam("image1") MultipartFile file1,
        @RequestParam("image2") MultipartFile file2) {

    Map<String, Object> response = new HashMap<>();

    try {

        BufferedImage image1 =
                ImageIO.read(file1.getInputStream());

        BufferedImage image2 =
                ImageIO.read(file2.getInputStream());

        if (image1 == null || image2 == null) {
            response.put("error", "Invalid image");
            return response;
        }

        BufferedImage layeredImage =
                imageService.layerImages(image1, image2);

        ImageIO.write(
                layeredImage,
                "png",
                new java.io.File("outputs/layered_output.png")
        );

        response.put("message", "Layering successful");

    } catch (IOException e) {
        response.put("error", e.getMessage());
    }

    return response;
}
@PostMapping("/detect-shape")
public Map<String, Object> detectShape(
        @RequestParam("image") MultipartFile file) {

    Map<String, Object> response = new HashMap<>();

    try {

        BufferedImage image =
                ImageIO.read(file.getInputStream());

        if (image == null) {
            response.put("error", "Invalid image");
            return response;
        }

        String result =
                imageService.detectShape(image);

        response.put("result", result);

    } catch (IOException e) {

        response.put("error", e.getMessage());
    }

    return response;
}
@PostMapping("/remove-background")
public Map<String, Object> removeBackground(
        @RequestParam("image") MultipartFile file) {

    Map<String, Object> response = new HashMap<>();

    try {

        BufferedImage image =
                ImageIO.read(file.getInputStream());

        if (image == null) {

            response.put("error", "Invalid image");
            return response;
        }

        BufferedImage result =
                imageService.removeBackground(image);

        ImageIO.write(
                result,
                "png",
                new java.io.File("outputs/background_removed.png")
        );

        response.put(
                "message",
                "Background removed successfully");

    } catch (IOException e) {

        response.put("error", e.getMessage());
    }

    return response;
}
}