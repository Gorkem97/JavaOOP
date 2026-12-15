package org.gorkem.javaoop.music;

/**
 * Observer sözleşmesi: MusicPlayer çalan şarkıyı değiştirdiğinde tüm kayıtlı
 * dinleyicilere bildirim gönderir. Tek soyut metoda sahip olduğu için lambda ile de
 * doğrudan kullanılabilir.
 */
@FunctionalInterface
public interface PlayerObserver {

    void onTrackChanged(Song newSong, int trackIndex);
}
