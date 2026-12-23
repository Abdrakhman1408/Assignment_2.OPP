
public class LabTests {

    static int passed = 0;
    static int failed = 0;

    public static void check(String name, boolean result) {

        if (result) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {

        Artist artist = new Artist("Aru Nova", "pop", 2018);

        check("Artist name", artist.getName().equals("Aru Nova"));
        check("Artist genre", artist.getGenre().equals("pop"));
        check("Active artist", artist.isActiveIn(2020));

        Artist boundaryArtist = new Artist("Test", "rock", 1900);
        check("Boundary year 1900", boundaryArtist.getDebutYear() == 1900);

        Artist invalidArtist = new Artist(null, null, 1800);
        check("Invalid artist name",
                invalidArtist.getName().equals("Unknown artist"));
        check("Invalid artist year",
                invalidArtist.getDebutYear() == 0);

        Song song = new Song("Test Song", artist, 185);

        check("Song title", song.getTitle().equals("Test Song"));
        check("Initial plays", song.getPlays() == 0);

        song.play();
        check("Play method", song.getPlays() == 1);

        check("Like method", song.like());
        check("Like limit", !song.like());

        check("Like rate", song.likeRate() == 1.0);
        check("Duration", song.duration().equals("3:05"));

        Song boundarySong = new Song("Boundary", artist, 3600);
        check("Maximum duration",
                boundarySong.duration().equals("60:00"));

        Song invalidSong = new Song(null, null, -5);
        check("Invalid title",
                invalidSong.getTitle().equals("Untitled"));
        check("Invalid duration",
                invalidSong.getSeconds() == 0);

        check("Unknown duration",
                invalidSong.duration().equals("-:--"));

        Playlist playlist = new Playlist("Favorites", 3);

        check("Add song", playlist.add(song));
        check("Get song", playlist.get(0) == song);
        check("Duplicate song", !playlist.add(song));

        Song song2 = new Song("Second", artist, 120);
        Song song3 = new Song("Third", artist, 180);

        check("Add second song", playlist.add(song2));
        check("Add third song", playlist.add(song3));
        check("Full playlist", !playlist.add(invalidSong));

        check("Move up", playlist.moveUp(2));
        check("Move up result", playlist.get(1) == song3);

        check("Invalid move", !playlist.moveUp(0));

        check("Remove song", playlist.remove(1) == song3);
        check("Invalid remove", playlist.remove(10) == null);

        check("Most played", playlist.mostPlayed() == song);

        Song[] copy = playlist.getSongs();
        copy[0] = null;

        check("Array copy", playlist.get(0) == song);

        Playlist empty = new Playlist("Empty", 1);

        check("Empty most played", empty.mostPlayed() == null);
        check("Empty get", empty.get(0) == null);

        Playlist small = new Playlist("Small", 0);
        check("Minimum capacity", small.getCapacity() == 1);

        Playlist large = new Playlist("Large", 200);
        check("Maximum capacity", large.getCapacity() == 100);

        check("Total seconds", playlist.totalSeconds() == 305);

        System.out.println("\n========== RESULTS ==========");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));
    }
}
