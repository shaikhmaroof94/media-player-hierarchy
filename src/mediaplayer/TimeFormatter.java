package mediaplayer;

/** Utility for turning a number of seconds into m:ss or h:mm:ss. */
public final class TimeFormatter {

    private TimeFormatter() {
        // utility class: no instances
    }

    public static String format(int totalSeconds) {
        if (totalSeconds < 0) {
            throw new IllegalArgumentException("Seconds cannot be negative, got " + totalSeconds);
        }
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;
        if (hours > 0) {
            return String.format("%d:%02d:%02d", hours, minutes, seconds);
        }
        return String.format("%d:%02d", minutes, seconds);
    }
}