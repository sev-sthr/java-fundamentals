class ProcessImage {
    private String croppedImage;
    private boolean hasImage = false;

    // background task; simulating cropping the image
    public synchronized void crop(String imageName) {
        while (hasImage) {
            try { wait(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
        croppedImage = "cropped-" + imageName;
        hasImage = true;
        System.out.println(Thread.currentThread().getName() + " -> " + croppedImage);
        notify();
    }

    // simulate convert the image in other format
    public synchronized void convert() {
        while (!hasImage) {
            try { wait(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
        System.out.println(Thread.currentThread().getName() + " -> converted-" + croppedImage);
        hasImage = false;
        notify();
    }
}

public class ImageWorkers {
    public static void main(String[] args) throws InterruptedException {
        ProcessImage process = new ProcessImage();
        String[] images = { "img1.png", "img2.png", "img3.png" };

        Thread cropper = new Thread(() -> {
            for (String img : images) {
                process.crop(img);
            }
        }, "Cropper-Thread");

        Thread converter = new Thread(() -> {
            for (int i = 0; i < images.length; i++) {
                process.convert();
            }
        }, "Converter-Thread");

        cropper.start();
        converter.start();

        cropper.join();
        converter.join();

        System.out.println("Main -> all images processed.");
    }
}
