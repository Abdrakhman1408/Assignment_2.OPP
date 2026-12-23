
public class Main {

    public static void main(String[] args) {

        Artist artist1 = new Artist("Aru Nova", "pop", 2018);
        Artist artist2 = new Artist("The Weeknd", "R&B", 2010);

        Song song1 = new Song("Blinding Lights", artist2, 200);
        Song song2 = new Song("Save Your Tears", artist2, 215);
        Song song3 = new Song("New Day", artist1, 185);
        Song song4 = new Song("Abdrakhman", artist1, 240);

        Artist invalidArtist = new Artist(null, null, 1800);
        Song invalidSong = new Song(null, null, -10);

        System.out.println("ARTISTS:");
        System.out.println(artist1);
        System.out.println(artist2);

        System.out.println("\nINVALID DATA:");
        System.out.println(invalidArtist);
        System.out.println(invalidSong);

        Playlist playlist1 = new Playlist("My Favorites", 5);
        Playlist playlist2 = new Playlist("Best Songs", 5);

        playlist1.add(song1);
        playlist1.add(song2);
        playlist1.add(song3);

        playlist2.add(song1);
        playlist2.add(song4);

        playlist1.playAll();
        playlist1.playAll();
        playlist1.playAll();

        playlist2.playAll();
        playlist2.playAll();
        playlist2.playAll();

        song1.like();
        song1.like();
        song2.like();
        song3.like();
        song4.like();

        System.out.println("\nPLAYLIST 1:");
        playlist1.printReport();

        System.out.println("\nPLAYLIST 2:");
        playlist2.printReport();

        System.out.println("\nSHARED SONG:");
        System.out.println("Plays in playlist 1: " + song1.getPlays());
        System.out.println("Plays in playlist 2: " + song1.getPlays());

        System.out.println("\nMOVE UP:");
        playlist1.moveUp(2);
        playlist1.printReport();

        System.out.println("\nREMOVE:");
        playlist1.remove(1);
        playlist1.printReport();

        System.out.println("\nMOST PLAYED:");
        System.out.println(playlist1.mostPlayed());

        System.out.println("\nCOPY TEST:");
        Song[] copy = playlist1.getSongs();

        copy[0] = null;

        System.out.println("Original playlist first song:");
        System.out.println(playlist1.get(0));
    }
}
