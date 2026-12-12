package mediaplayer;

/** A video clip. May carry a pre-roll advertisement that adds to its running time. */
public class Video extends Media {

    private final String resolution;
    private final int adSeconds;

    public Video(String title, String resolution, int lengthSeconds, int adSeconds) {
        super(title, lengthSeconds);
        if (resolution == null || resolution.isBlank()) {
            throw new IllegalArgumentException("Resolution must not be empty");
        }
        if (adSeconds < 0) {
            throw new IllegalArgumentException("Ad length cannot be negative, got " + adSeconds);
        }
        this.resolution = resolution.trim();
        this.adSeconds = adSeconds;
    }

    public String getResolution() {
        return resolution;
    }

    /** Running time includes the pre-roll ad. */
    @Override
    public int duration() {
        return super.duration() + adSeconds;
    }

    @Override
    public void play() {
        String adNote = adSeconds > 0 ? ", incl. " + adSeconds + "s ad" : "";
        System.out.println("[VIDEO]   " + getTitle() + " @ " + resolution
                + "  (" + TimeFormatter.format(duration()) + adNote + ")");
    }
}