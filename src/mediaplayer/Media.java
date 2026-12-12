package mediaplayer;

/**
 * Base type for every playable item.
 *
 * Declared abstract so a "plain" Media can never be created: only concrete
 * kinds (Audio, Video, Podcast) exist at runtime. It still provides default
 * implementations of play() and duration(), which the subclasses override.
 */
public abstract class Media {

    private final String title;
    private final int lengthSeconds;

    protected Media(String title, int lengthSeconds) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not be empty");
        }
        if (lengthSeconds <= 0) {
            throw new IllegalArgumentException("Length must be positive, got " + lengthSeconds);
        }
        this.title = title.trim();
        this.lengthSeconds = lengthSeconds;
    }

    public String getTitle() {
        return title;
    }

    /** Raw content length, before any type-specific extras are added. */
    protected int getLengthSeconds() {
        return lengthSeconds;
    }

    /**
     * Default playback message. Note that it calls duration(), which is
     * dynamically dispatched, so even this base version reports the
     * subclass's own running time.
     */
    public void play() {
        System.out.println("Playing \"" + title + "\" (" + TimeFormatter.format(duration()) + ")");
    }

    /** Default running time: just the raw content length. */
    public int duration() {
        return lengthSeconds;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[" + title + ", " + TimeFormatter.format(duration()) + "]";
    }
}