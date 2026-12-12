package mediaplayer;

/**
 * A fixed-capacity playlist backed by a Media[] array.
 * It knows nothing about Audio, Video or Podcast: every item is handled
 * through the base type, and the right play()/duration() is chosen at runtime.
 */
public class Playlist {

    private final String name;
    private final Media[] items;
    private int count;

    public Playlist(String name, int capacity) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Playlist name must not be empty");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive, got " + capacity);
        }
        this.name = name.trim();
        this.items = new Media[capacity];
        this.count = 0;
    }

    /** Appends an item to the next free slot of the array. */
    public void add(Media media) {
        if (media == null) {
            throw new IllegalArgumentException("Cannot add a null item");
        }
        if (count == items.length) {
            throw new IllegalStateException("Playlist \"" + name + "\" is full (capacity "
                    + items.length + ")");
        }
        items[count] = media;
        count++;
    }

    public int size() {
        return count;
    }

    /** Plays every item in order, treating each one uniformly as a Media. */
    public void playAll() {
        System.out.println("=== " + name + " (" + count + "/" + items.length + " items) ===");
        if (count == 0) {
            System.out.println("Playlist is empty, nothing to play.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.print((i + 1) + ". ");
            items[i].play(); // polymorphic call: runtime type decides which play() runs
        }
        System.out.println("Total running time: " + TimeFormatter.format(totalDuration()));
    }

    /** Sums the overridden duration() of every item. */
    public int totalDuration() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += items[i].duration();
        }
        return total;
    }
}