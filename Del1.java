import java.util.ArrayList;

interface Playable {
    void play();
    String getTitle();
    int getDurationSeconds();
}

abstract class MediaItem {
    protected String title;
    protected int durationSeconds;

    public MediaItem(String title, int durationSeconds) {
        this.title = title;
        this.durationSeconds = durationSeconds;
    }

    public String getTitle() { return title; }
    public int getDurationSeconds() { return durationSeconds; }
}

class Song extends MediaItem implements Playable {
    private String artist;

    public Song(String title, String artist, int durationSeconds) {
        super(title, durationSeconds);
        this.artist = artist;
    }

    public void play() {
        System.out.println("Afspiller: \"" + title + "\" af " + artist +
                " (" + (durationSeconds/60) + ":" +
                String.format("%02d", durationSeconds%60) + ")");
    }
}

class Podcast extends MediaItem implements Playable {
    private String host;

    public Podcast(String title, String host, int durationSeconds) {
        super(title, durationSeconds);
        this.host = host;
    }

    public void play() {
        System.out.println("Afspiller podcast: \"" + title + "\" med " + host +
                " (" + (durationSeconds/3600) + ":" +
                String.format("%02d", (durationSeconds%3600)/60) + ":" +
                String.format("%02d", durationSeconds%60) + ")");
    }
}

class Audiobook extends MediaItem implements Playable {
    private String author;

    public Audiobook(String title, String author, int durationSeconds) {
        super(title, durationSeconds);
        this.author = author;
    }

    public void play() {
        System.out.println("Afspiller lydbog: \"" + title + "\" af " + author +
                " (" + (durationSeconds/3600) + ":" +
                String.format("%02d", (durationSeconds%3600)/60) + ":" +
                String.format("%02d", durationSeconds%60) + ")");
    }
}

class MediaPlayer {
    private ArrayList<Playable> playlist = new ArrayList<>();

    public void add(Playable item) {
        playlist.add(item);
    }

    public void playAll() {
        for (Playable p : playlist) {
            p.play();
        }
    }

    public int getTotalDuration() {
        int total = 0;
        for (Playable p : playlist) {
            total += p.getDurationSeconds();
        }
        return total;
    }
}

public class Del1 {
    public static void main(String[] args) {
        MediaPlayer player = new MediaPlayer();

        player.add(new Song("Comfortably Numb", "Pink Floyd", 382));
        player.add(new Song("Bohemian Rhapsody", "Queen", 355));
        player.add(new Podcast("Lex Fridman #400", "Lex Fridman", 6137));
        player.add(new Podcast("Joe Rogan #2000", "Joe Rogan", 7200));
        player.add(new Audiobook("Dune", "Frank Herbert", 76440));
        player.add(new Audiobook("Harry Potter", "J.K. Rowling", 50400));

        player.playAll();

        int total = player.getTotalDuration();
        System.out.println("\nSamlet tid: " + (total/3600) + "t " +
                ((total%3600)/60) + "m " + (total%60) + "s");
    }
}