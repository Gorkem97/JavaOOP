package org.gorkem.javaoop.music;

public class HistoryLogger implements PlayerObserver {

    private final String[] entries = new String[20];
    private int count = 0;

    @Override
    public void onTrackChanged(Song newSong, int trackIndex) {
        // TODO [R2.5]: count < entries.length ise entries[count++] içerisine
        // "#" + (trackIndex + 1) + ": " + newSong.getTitle() formatında kayıt ekle.
        throw new UnsupportedOperationException("TODO R2.5");
    }

    public int getLogCount() {
        return count;
    }

    public String getEntry(int index) {
        return entries[index];
    }
}
