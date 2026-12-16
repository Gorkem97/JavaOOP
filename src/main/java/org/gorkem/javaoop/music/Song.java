package org.gorkem.javaoop.music;

public class Song implements Comparable<Song> {

    private final String title;
    private final String artist;
    private final int durationSeconds;

    public Song(String title, String artist, int durationSeconds) {
        this.title = title;
        this.artist = artist;
        this.durationSeconds = durationSeconds;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    @Override
    public int compareTo(Song other) {
        // TODO [R3.1]: Doğal sıralama: süreye (durationSeconds) göre artan sırada karşılaştır.
        // Süreler eşitse başlığa (title.compareTo(other.title)) göre alfabetik artan sırala.
        if (other.getDurationSeconds() == durationSeconds) {
            return title.compareTo(other.title);
        } else {
            return durationSeconds - other.getDurationSeconds();
        }

    }

    @Override
    public String toString() {
        return title + " - " + artist + " (" + durationSeconds + "s)";
    }
}
