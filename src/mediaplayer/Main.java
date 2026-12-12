package mediaplayer;

/** Entry point: demonstrates normal playback plus edge and error cases. */
public class Main {

    public static void main(String[] args) {

        // 1. Normal case: a mixed library stored in a base-type array
        Media[] library = {
            new Audio("Midnight Drive", "The Neon Owls", 354),
            new Video("Java in 100 Seconds", "1080p", 100, 5),
            new Podcast("Design Patterns Explained", "Ravi Kumar", 12, 3720, 2, 1.5),
            new Audio("Morning Coffee", "Lena Park", 241),
            new Video("City Timelapse", "4K", 600, 0)
        };

        Playlist roadTrip = new Playlist("Road Trip Mix", 5);
        for (Media item : library) {
            roadTrip.add(item);
        }
        roadTrip.playAll();

        // 2. Edge case: playing an empty playlist
        System.out.println();
        new Playlist("Empty List", 3).playAll();

        // 3. Error cases: invalid input is rejected with a clear message
        System.out.println();
        System.out.println("=== Error handling ===");
        attempt("Add to full playlist", () -> roadTrip.add(new Audio("Extra Song", "Anyone", 180)));
        attempt("Add null item", () -> roadTrip.add(null));
        attempt("Negative length", () -> new Audio("Broken Track", "Nobody", -10));
        attempt("Blank title", () -> new Video("   ", "720p", 60, 0));
        attempt("Speed out of range", () -> new Podcast("Fast Talk", "Host", 1, 600, 0, 3.0));
        attempt("Zero capacity", () -> new Playlist("Nothing", 0));
    }

    /** Runs an action and reports whether it was rejected. */
    private static void attempt(String label, Runnable action) {
        try {
            action.run();
            System.out.println(label + " -> accepted (unexpected)");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(label + " -> rejected: " + e.getMessage());
        }
    }
}
