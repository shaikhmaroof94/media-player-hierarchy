package mediaplayer;

/** A music track. Adds a short silent gap after each track during playback. */
public class Audio extends Media {

    private static final int TRACK_GAP_SECONDS = 2;

    private final String artist;

    public Audio(String title, String artist, int lengthSeconds) {
        super(title, lengthSeconds);
        if (artist == null || artist.isBlank()) {
            throw new IllegalArgumentException("Artist must not be empty");
        }
        this.artist = artist.trim();
    }

    public String getArtist() {
        return artist;
    }

    /** Running time includes the inter-track gap. */
    @Override
    public int duration() {
        return super.duration() + TRACK_GAP_SECONDS;
    }

    @Override
    public void play() {
        System.out.println("[AUDIO]   " + getTitle() + " by " + artist
                + "  (" + TimeFormatter.format(duration()) + ")");
    }
}