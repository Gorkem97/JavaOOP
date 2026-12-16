package org.gorkem.javaoop.music;

public class MusicPlayer {

    private final Playlist playlist;
    private final PlayerObserver[] observers = new PlayerObserver[10];
    private int observerCount = 0;
    private Song currentSong;
    private int currentIndex = -1;

    public MusicPlayer(Playlist playlist) {
        this.playlist = playlist;
    }

    public Song getCurrentSong() {
        return currentSong;
    }

    public void addObserver(PlayerObserver observer) {

        if (observer == null || observerCount >= observers.length) {
            return;
        }

        for (int i = 0; i < observerCount; i++) {
            if (observers[i] == observer) {
                return;
            }
        }
        observers[observerCount++] = observer;
    }

    public void removeObserver(PlayerObserver observer) {
        boolean found = false;
        for (int i = 0; i < observerCount; i++) {
            if (found) {
                observers[i - 1] = observers[i];
            } else if (observers[i] == observer) {
                found = true;
                observers[i] = null;
            }
        }
        if (found) {
            observerCount--;
        }
    }

    private void notifyObservers(Song song, int index) {
        for (int i = 0; i < observerCount; i++) {
            observers[i].onTrackChanged(song, index);
        }
    }

    public void playAll() {
        currentIndex = 0;
        for (Song song : playlist) {
            currentSong = song;
            notifyObservers(currentSong, currentIndex);
            currentIndex++;
        }
        // TODO [R2.4]: playlist üzerinde for-each ile gez.
        // currentIndex'i 0'dan başlatarak her şarkıda currentSong ve currentIndex'i güncelle
        // ve notifyObservers(currentSong, currentIndex) çağır.
    }
}
