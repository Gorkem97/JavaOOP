package org.gorkem.javaoop.music;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class Playlist implements Iterable<Song> {

    private final String name;
    private final Song[] songs;
    private int size = 0;
    private int capacity;

    public Playlist(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
        this.songs = new Song[capacity];
    }

    public String getName() {
        return name;
    }

    public int size() {
        return size;
    }

    public boolean add(Song song) {
        if (size < capacity && song != null) {
            songs[size++] = song;
            return true;
        } else {
            return false;
        }
    }

    @Override
    public Iterator<Song> iterator() {
        PlaylistIterator playlistIterator = new PlaylistIterator();
        return playlistIterator;
    }

    private class PlaylistIterator implements Iterator<Song> {

        private int cursor = 0;

        @Override
        public boolean hasNext() {
            return cursor < size;
        }

        @Override
        public Song next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            } else {
                return songs[cursor++];
            }
        }
    }

    public Song[] getSortedCopy(Comparator<Song> comparator) {
        // TODO [R3.2]: Arrays.copyOf(songs, size) ile yalnızca dolu elemanların kopyasını al.
        // comparator == null ise Arrays.sort(copy) ile doğal sırala,
        // değilse Arrays.sort(copy, comparator) ile sırala ve copy'yi döndür (orijinal songs değişmemeli).
        Song[] copy = Arrays.copyOf(songs, size);
        if (comparator == null) {
            Arrays.sort(copy);
        } else {
            Arrays.sort(copy, comparator);
        }
        return copy;
    }
}
