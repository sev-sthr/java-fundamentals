/**
 * This is the base class. It defines the contract every encoder must fulfill.
 *
 * Any code that accepts an ImageEncoder reference can work with jpeg, avif,
 * or any future format without knowing the concrete type.
 */
abstract class ImageEncoder {

    /**
     * Every encoder needs to know what image it is encoding.
     *
     * Declared protected so subclasses can access width and height directly
     * without needing getters. Inherited by every class below in the hierarchy.
     */
    protected int width;
    protected int height;

    public ImageEncoder(int width, int height) {
        this.width  = width;
        this.height = height;
    }

    /**
     * Abstract methods form the "contract". Any concrete (non-abstract) class
     * that extends ImageEncoder must implement all three. An abstract subclass
     * like LossyEncoder is allowed to leave them unimplemented and pass
     * the obligation down to its own subclasses.
     *
     * Callers (like exportImage in Demo) only need these three methods.
     * That is what makes subtyping useful: a stable contract, swappable
     * implementations.
     */
    public abstract void encode(String imageName);
    public abstract String fileExtension();
    public abstract String mimeType();
}


/**
 * Jpeg and avif are both lossy formats, meaning they discard some image
 * data to achieve smaller file sizes.
 *
 * Since both formats need a quality setting, that shared state lives here
 * instead of being duplicated in each class.
 */
abstract class LossyEncoder extends ImageEncoder {

    /**
     * Quality is declared once here and inherited by JpegEncoder and
     * AvifEncoder. Neither class needs to declare or manage it on
     * its own. This is the main reason for placing LossyEncoder in the
     * middle of the hierarchy.
     */
    protected int quality;

    public LossyEncoder(int width, int height, int quality) {
        super(width, height);
        // Silently clamp quality to a valid range (lol). This keeps subclasses free
        // of validation, but it also hides bad inputs from callers.
        this.quality = Math.max(1, Math.min(100, quality));
    }
}


/**
 * Now, this fully implements the ImageEncoder contract for jpeg.
 *
 * Inherits width and height from ImageEncoder, and quality from LossyEncoder.
 * Only adds what is specific to jpeg: its mime type, file extension, and how
 * it describes its own encoding process.
 */
class JpegEncoder extends LossyEncoder {

    public JpegEncoder(int width, int height, int quality) {
        super(width, height, quality);
    }

    /**
     * When encode() is called on an ImageEncoder that happens to hold
     * a JpegEncoder, this method runs. The caller does not need to know
     * that it just calls encode().
     */
    @Override
    public void encode(String imageName) {
        System.out.println("encoding " + imageName + " as jpeg");
        System.out.println("  dimensions : " + width + "x" + height);
        System.out.println("  quality    : " + quality);
        System.out.println("  algorithm  : dct-based lossy compression");
    }

    @Override public String fileExtension() { return ".jpg"; }
    @Override public String mimeType()      { return "image/jpeg"; }
}


/**
 * Same structure as JpegEncoder but for avif.
 *
 * The class hierarchy does not change: AvifEncoder still extends LossyEncoder
 * and inherits quality, width, and height just like JpegEncoder does. That is
 * the point, the shape of the hierarchy stays stable even as new formats
 * are added.
 */
class AvifEncoder extends LossyEncoder {

    public AvifEncoder(int width, int height, int quality) {
        super(width, height, quality);
    }

    @Override
    public void encode(String imageName) {
        System.out.println("encoding " + imageName + " as avif");
        System.out.println("  dimensions : " + width + "x" + height);
        System.out.println("  quality    : " + quality);
        System.out.println("  algorithm  : av1-based lossy compression");
    }

    @Override public String fileExtension() { return ".avif"; }
    @Override public String mimeType()      { return "image/avif"; }
}


/**
 * exportImage only knows about ImageEncoder. It has no idea whether it is
 * talking to jpeg or avif at runtime.
 *
 * Any subtype of ImageEncoder can stand in wherever an ImageEncoder is expected,
 * and the behavior changes based on the actual object behind the reference.
 */
public class SubtypingSubclassDemo {

    /**
     * This accepts any ImageEncoder, subtyping payoff :)
     *
     * The reference type (ImageEncoder) is fixed at compile time. What gets
     * resolved at runtime is which overridden method actually runs, based on
     * the real object held by the reference.
     */
    static void exportImage(ImageEncoder encoder, String imageName) {
        System.out.println("mime type  : " + encoder.mimeType());
        System.out.println("extension  : " + encoder.fileExtension());
        encoder.encode(imageName);
        System.out.println();
    }

    public static void main(String[] args) {

        // At runtime, one holds a JpegEncoder and the other an AvifEncoder.
        ImageEncoder jpeg = new JpegEncoder(1920, 1080, 80);
        ImageEncoder avif = new AvifEncoder(1920, 1080, 80);

        exportImage(jpeg, "photo");
        exportImage(avif, "photo");

        System.out.println("shared inherited state via LossyEncoder:");
        System.out.println("  jpeg quality : " + ((LossyEncoder) jpeg).quality);
        System.out.println("  avif quality : " + ((LossyEncoder) avif).quality);
    }
}
