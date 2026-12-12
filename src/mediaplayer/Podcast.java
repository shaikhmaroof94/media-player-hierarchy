package mediaplayer;

/**
 * A podcast episode. Running time accounts for ad breaks and the listener's
 * playback speed (e.g. 1.5x finishes sooner).
 */
public class Podcast extends Media {

    private static final int AD_BREAK_SECONDS = 30;
    private static final double MIN_SPEED = 0.5;
    private static final double MAX_SPEED = 2.0;

    private final String host;
    private final int episodeNumber;
    private final int adBreaks;
    private final double playbackSpeed;

    public Podcast(String title, String host, int episodeNumber,
                   int lengthSeconds, int adBreaks, double playbackSpeed) {
        super(title, lengthSeconds);
        if (host == null || host.isBlank()) {
            throw new IllegalArgumentException("Host must not be empty");
        }
        if (episodeNumber <= 0) {
            throw new IllegalArgumentException("Episode number must be positive, got " + episodeNumber);
        }
        if (adBreaks < 0) {
            throw new IllegalArgumentException("Ad breaks cannot be negative, got " + adBreaks);
        }
        if (playbackSpeed < MIN_SPEED || playbackSpeed > MAX_SPEED) {
            throw new IllegalArgumentException("Playback speed must be between "
                    + MIN_SPEED + "x and " + MAX_SPEED + "x, got " + playbackSpeed + "x");
        }
        this.host = host.trim();
        this.episodeNumber = episodeNumber;
        this.adBreaks = adBreaks;
        this.playbackSpeed = playbackSpeed;
    }

    public String getHost() {
        return host;
    }

    /** Running time = (content + ad breaks) / speed, rounded up to the next second. */
    @Override
    public int duration() {
        int totalSeconds = super.duration() + adBreaks * AD_BREAK_SECONDS;
        return (int) Math.ceil(totalSeconds / playbackSpeed);
    }

    @Override
    public void play() {
        System.out.println("[PODCAST] Ep." + episodeNumber + " " + getTitle() + " with " + host
                + "  (" + TimeFormatter.format(duration()) + " at " + playbackSpeed + "x)");
    }
}