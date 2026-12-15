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
        // TODO [R2.1]: observer null ise yoksay.
        // Aynı observer zaten kayıtlıysa (referans == ile kontrol) tekrar ekleme.
        // Yer varsa observers[observerCount++] = observer olarak ekle.
        throw new UnsupportedOperationException("TODO R2.1");
    }

    public void removeObserver(PlayerObserver observer) {
        // TODO [R2.2]: observers içinde == ile eşleşen observer'ı bul.
        // Bulursan sonraki elemanları bir sola kaydır, son boşluğu null yap ve observerCount'u azalt.
        throw new UnsupportedOperationException("TODO R2.2");
    }

    private void notifyObservers(Song song, int index) {
        // TODO [R2.3]: 0 .. observerCount - 1 aralığındaki her observer için
        // onTrackChanged(song, index) metodunu çağır.
        throw new UnsupportedOperationException("TODO R2.3");
    }

    public void playAll() {
        // TODO [R2.4]: playlist üzerinde for-each ile gez.
        // currentIndex'i 0'dan başlatarak her şarkıda currentSong ve currentIndex'i güncelle
        // ve notifyObservers(currentSong, currentIndex) çağır.
        throw new UnsupportedOperationException("TODO R2.4");
    }
}
