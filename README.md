# Media Player Hierarchy

A Java microproject demonstrating inheritance, method overriding, runtime polymorphism and arrays through a simple media player.

## Author

| Name | USN | GitHub ID |
|------|-----|-----------|
| Maroof Shaikh | 2BL25CS052 | @shaikhmaroof94 |

## Problem Statement

Design a base `Media` type with `play()` and `duration()` methods that are overridden by `Audio`, `Video` and `Podcast`. A `Playlist` holds a `Media[]` and plays each item in turn, treating every item uniformly through the base type.

## Class Design

```
             Media (abstract)
       - title, lengthSeconds
       + play(), duration()
        /        |         \
    Audio      Video      Podcast
  +artist   +resolution  +host, episode
  +2s gap   +ad seconds  +ad breaks, speed

  Playlist ──holds──> Media[]
  TimeFormatter (utility)
```

| Type | `duration()` override |
|------|-----------------------|
| Audio | content length + 2 s gap between tracks |
| Video | content length + pre-roll ad seconds |
| Podcast | (content + 30 s per ad break) / playback speed, rounded up |

## Concepts-to-File Mapping

| Concept | Where it is demonstrated |
|---------|--------------------------|
| Inheritance | `Audio.java`, `Video.java`, `Podcast.java` extend `Media.java`; constructors chain via `super(...)` |
| Method overriding | `play()` and `duration()` overridden with `@Override` in all three subclasses; `duration()` reuses `super.duration()` |
| Runtime polymorphism | `Playlist.playAll()` and `Playlist.totalDuration()` call `items[i].play()` / `items[i].duration()` on `Media` references; `Media.play()` calls the overridden `duration()` |
| Arrays | `Playlist.java` stores items in a fixed-capacity `Media[]`; `Main.java` builds a `Media[] library` |
| Encapsulation | All fields `private final`; validation in constructors; read-only getters |
| Abstraction | `Media` is `abstract`, so it cannot be instantiated directly |
| Exception handling | Invalid input throws `IllegalArgumentException` / `IllegalStateException`; demonstrated in `Main.java` |

## Project Structure


```text
media-player-hierarchy/
├── src/
│   └── mediaplayer/
│       ├── Media.java
│       ├── Audio.java
│       ├── Video.java
│       ├── Podcast.java
│       ├── Playlist.java
│       ├── TimeFormatter.java
│       └── Main.java
├── docs/
│   ├── report/
│   │   └── Project_Report.pdf
│   └── output/
│       ├── output.pdf
│       └── output.txt
├── out/
├── .gitignore
└── README.md
```

## Documentation

- [Project Report](docs/report/Project_Report.pdf)
- [Program Output (PDF)](docs/output/output.pdf)
- [Program Output (Text)](docs/output/output.txt)

## Execution

Requires JDK 11 or newer.

Compile the source files:

```bash
javac -d out src/mediaplayer/*.java
```

Run the application:

```bash
java -cp out mediaplayer.Main
```




## Sample Output

```
=== Road Trip Mix (5/5 items) ===
1. [AUDIO]   Midnight Drive by The Neon Owls  (5:56)
2. [VIDEO]   Java in 100 Seconds @ 1080p  (1:45, incl. 5s ad)
3. [PODCAST] Ep.12 Design Patterns Explained with Ravi Kumar  (42:00 at 1.5x)
4. [AUDIO]   Morning Coffee by Lena Park  (4:03)
5. [VIDEO]   City Timelapse @ 4K  (10:00)
Total running time: 1:03:44

=== Empty List (0/3 items) ===
Playlist is empty, nothing to play.

=== Error handling ===
Add to full playlist -> rejected: Playlist "Road Trip Mix" is full (capacity 5)
Add null item -> rejected: Cannot add a null item
Negative length -> rejected: Length must be positive, got -10
Blank title -> rejected: Title must not be empty
Speed out of range -> rejected: Playback speed must be between 0.5x and 2.0x, got 3.0x
Zero capacity -> rejected: Capacity must be positive, got 0
```
