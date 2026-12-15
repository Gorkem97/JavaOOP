package org.gorkem.javaoop.music;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class Playlist implements Iterable<Song> {

    private final String name;
    private final Song[] songs;
    private int size = 0;

    public Playlist(String name, int capacity) {
        this.name = name;
        this.songs = new Song[capacity];
    }

    public String getName() {
        return name;
    }

    public int size() {
        return size;
    }

    public boolean add(Song song) {
        // TODO [R1.1]: song null ise veya dizi doluysa (size >= songs.length) false döndür.
        // Aksi halde songs[size++] = song yapıp true döndür.
        throw new UnsupportedOperationException("TODO R1.1");
    }

    @Override
    public Iterator<Song> iterator() {
        // TODO [R1.2]: Yeni bir PlaylistIterator örneği döndür.
        throw new UnsupportedOperationException("TODO R1.2");
    }

    private class PlaylistIterator implements Iterator<Song> {

        private int cursor = 0;

        @Override
        public boolean hasNext() {
            // TODO [R1.2]: cursor < size ise true döndür.
            throw new UnsupportedOperationException("TODO R1.2");
        }

        @Override
        public Song next() {
            // TODO [R1.2]: hasNext() false ise NoSuchElementException fırlat.
            // Aksi halde songs[cursor++] döndür.
            throw new UnsupportedOperationException("TODO R1.2");
        }
    }

    public Song[] getSortedCopy(Comparator<Song> comparator) {
        // TODO [R3.2]: Arrays.copyOf(songs, size) ile yalnızca dolu elemanların kopyasını al.
        // comparator == null ise Arrays.sort(copy) ile doğal sırala,
        // değilse Arrays.sort(copy, comparator) ile sırala ve copy'yi döndür (orijinal songs değişmemeli).
        throw new UnsupportedOperationException("TODO R3.2");
    }
}
