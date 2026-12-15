package org.gorkem.javaoop;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

import org.gorkem.javaoop.music.HistoryLogger;
import org.gorkem.javaoop.music.MusicPlayer;
import org.gorkem.javaoop.music.PlayerObserver;
import org.gorkem.javaoop.music.Playlist;
import org.gorkem.javaoop.music.Song;

public class JavaOOP {

    private static int passed = 0;
    private static int total = 0;

    public static void main(String[] args) {
        runTest("R1.1 - Playlist.add (kapasite ve null kontrolü)", () -> {
            Playlist pl = new Playlist("Favoriler", 2);
            Song s1 = new Song("Nokta", "Sanatçı A", 180);
            Song s2 = new Song("Çizgi", "Sanatçı B", 210);
            Song s3 = new Song("Fazla", "Sanatçı C", 150);

            assertTrue(!pl.add(null), "null şarkı eklenememeli");
            assertTrue(pl.add(s1), "ilk şarkı eklenebilmeli");
            assertTrue(pl.add(s2), "ikinci şarkı eklenebilmeli");
            assertTrue(!pl.add(s3), "kapasite doluyken üçüncü şarkı eklenememeli");
            assertTrue(pl.size() == 2, "size 2 olmalı");
        });

        runTest("R1.2 - Playlist Iterable (for-each, tekrar gezme ve NoSuchElementException)", () -> {
            Playlist pl = new Playlist("Mix", 5);
            pl.add(new Song("Bir", "A", 100));
            pl.add(new Song("İki", "B", 200));

            int firstPass = 0;
            StringBuilder titles = new StringBuilder();
            for (Song s : pl) {
                assertTrue(s != null, "null slotlar gezilmemeli");
                titles.append(s.getTitle()).append(",");
                firstPass++;
            }
            assertTrue(firstPass == 2, "for-each 2 şarkı gezmeli");
            assertTrue("Bir,İki,".equals(titles.toString()), "sıra Bir,İki olmalı");

            int secondPass = 0;
            for (Song s : pl) {
                secondPass++;
            }
            assertTrue(secondPass == 2, "ikinci for-each baştan 2 şarkı gezmeli");

            Iterator<Song> it = pl.iterator();
            it.next();
            it.next();
            boolean threw = false;
            try {
                it.next();
            } catch (NoSuchElementException ex) {
                threw = true;
            }
            assertTrue(threw, "sona gelindikten sonra next() NoSuchElementException fırlatmalı");
        });

        runTest("R2.1/R2.3/R2.4/R2.5 - Observer bildirimleri (HistoryLogger + Lambda)", () -> {
            Playlist pl = new Playlist("Rock", 3);
            pl.add(new Song("Riff", "Grup X", 200));
            pl.add(new Song("Solo", "Grup Y", 240));

            MusicPlayer player = new MusicPlayer(pl);
            HistoryLogger logger = new HistoryLogger();
            int[] lambdaCalls = {0};

            player.addObserver(null);
            player.addObserver(logger);
            player.addObserver(logger); // aynı referans ikinci kez eklenmemeli
            player.addObserver((song, idx) -> lambdaCalls[0]++);

            player.playAll();

            assertTrue(logger.getLogCount() == 2, "HistoryLogger 2 kayıt almalı");
            assertTrue("#1: Riff".equals(logger.getEntry(0)), "ilk kayıt '#1: Riff' olmalı");
            assertTrue("#2: Solo".equals(logger.getEntry(1)), "ikinci kayıt '#2: Solo' olmalı");
            assertTrue(lambdaCalls[0] == 2, "lambda observer 2 kez tetiklenmeli");
            assertTrue("Solo".equals(player.getCurrentSong().getTitle()), "son çalan şarkı Solo olmalı");
        });

        runTest("R2.2 - Observer abonelikten çıkma (removeObserver)", () -> {
            Playlist pl = new Playlist("Jazz", 2);
            pl.add(new Song("Blue", "Miles", 300));

            MusicPlayer player = new MusicPlayer(pl);
            int[] callsA = {0};
            int[] callsB = {0};
            PlayerObserver obsA = (song, idx) -> callsA[0]++;
            PlayerObserver obsB = (song, idx) -> callsB[0]++;

            player.addObserver(obsA);
            player.addObserver(obsB);
            player.removeObserver(obsA);
            player.playAll();

            assertTrue(callsA[0] == 0, "çıkarılan observer çağrılmamalı");
            assertTrue(callsB[0] == 1, "kalan observer çağrılmalı");
        });

        runTest("R3.1 - Song Comparable (doğal sıralama: süre, eşitse başlık)", () -> {
            Song shortSong = new Song("Kısa", "A", 120);
            Song longSong = new Song("Uzun", "A", 240);
            Song tieAlpha = new Song("Alfa", "B", 180);
            Song tieBeta = new Song("Beta", "B", 180);

            assertTrue(shortSong.compareTo(longSong) < 0, "kısa şarkı önce gelmeli");
            assertTrue(longSong.compareTo(shortSong) > 0, "uzun şarkı sonra gelmeli");
            assertTrue(tieAlpha.compareTo(tieBeta) < 0, "eşit sürede alfabetik başlık önce gelmeli");
            assertTrue(tieAlpha.compareTo(new Song("Alfa", "C", 180)) == 0, "aynı süre ve başlıkta 0 dönmeli");
        });

        runTest("R3.2 - Playlist.getSortedCopy (doğal sıralama ve orijinali bozmama)", () -> {
            Playlist pl = new Playlist("Sıralama", 4);
            pl.add(new Song("Zeta", "A", 300));
            pl.add(new Song("Alfa", "B", 150));
            pl.add(new Song("Beta", "C", 150));

            Song[] sorted = pl.getSortedCopy(null);
            assertTrue(sorted.length == 3, "kopya dizi uzunluğu size (3) kadar olmalı");
            assertTrue("Alfa".equals(sorted[0].getTitle()), "1. eleman Alfa olmalı");
            assertTrue("Beta".equals(sorted[1].getTitle()), "2. eleman Beta olmalı");
            assertTrue("Zeta".equals(sorted[2].getTitle()), "3. eleman Zeta olmalı");

            Iterator<Song> original = pl.iterator();
            assertTrue("Zeta".equals(original.next().getTitle()), "orijinal playlist sırası bozulmamalı");
        });

        runTest("R3.2 - Playlist.getSortedCopy (özel Comparator: sanatçı ve süre tersten)", () -> {
            Playlist pl = new Playlist("Özel", 3);
            pl.add(new Song("S1", "Zeynep", 100));
            pl.add(new Song("S2", "Ahmet", 250));
            pl.add(new Song("S3", "Mehmet", 180));

            Song[] byArtist = pl.getSortedCopy(Comparator.comparing(Song::getArtist));
            assertTrue("Ahmet".equals(byArtist[0].getArtist()), "sanatçıya göre ilk Ahmet olmalı");
            assertTrue("Mehmet".equals(byArtist[1].getArtist()), "sanatçıya göre ikinci Mehmet olmalı");
            assertTrue("Zeynep".equals(byArtist[2].getArtist()), "sanatçıya göre üçüncü Zeynep olmalı");

            Song[] byDurationDesc = pl.getSortedCopy((a, b) -> Integer.compare(b.getDurationSeconds(), a.getDurationSeconds()));
            assertTrue(byDurationDesc[0].getDurationSeconds() == 250, "tersten sürede ilk 250s olmalı");
            assertTrue(byDurationDesc[2].getDurationSeconds() == 100, "tersten sürede son 100s olmalı");
        });

        System.out.println("\nSonuç: " + passed + " / " + total + " test geçti.");
    }

    private static void runTest(String name, Runnable test) {
        total++;
        try {
            test.run();
            passed++;
            System.out.println("[PASS] " + name);
        } catch (UnsupportedOperationException e) {
            System.out.println("[TODO] " + name + " (" + e.getMessage() + ")");
        } catch (Throwable t) {
            System.out.println("[FAIL] " + name + " -> " + t.getMessage());
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
