package org.gorkem.javaoop.music;

public class HistoryLogger implements PlayerObserver {

    private final String[] entries = new String[20];
    private int count = 0;

    @Override
    public void onTrackChanged(Song newSong, int trackIndex) {
        if (count < entries.length) {
            entries[count] = "#" + (trackIndex + 1) + ": " + newSong.getTitle();
            count++;
        }
    }

    public int getLogCount() {
        return count;
    }

    public String getEntry(int index) {
        return entries[index];
    }
}
