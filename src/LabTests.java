public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("Aru Nova", "pop", 2018);

        System.out.println("--- Normal cases ---");
        check("artist toString with a year", artist.toString().equals("Aru Nova (pop, since 2018)"));
        check("duration 185 is 3:05", new Song("A", artist, 185).duration().equals("3:05"));

        Song rated = new Song("Rated", artist, 100);
        rated.play();
        rated.play();
        check("like after a play works", rated.like());
        check("likeRate is 0.5", rated.likeRate() == 0.5);

        Song a = new Song("A", artist, 60);
        Song b = new Song("B", artist, 70);
        Song c = new Song("C", artist, 80);
        Playlist list = new Playlist("List", 3);
        list.add(a);
        list.add(b);
        list.add(c);
        check("totalSeconds is the sum", list.totalSeconds() == 210);
        check("moveUp swaps two songs", list.moveUp(1) && list.get(0) == b && list.get(1) == a);

        Song removed = list.remove(0);
        check("remove leaves no gap", removed == b && list.getCount() == 2
                && list.get(0) == a && list.get(1) == c && list.get(2) == null);

        Playlist second = new Playlist("Second", 5);
        second.add(a);
        second.playAll();
        check("shared song has the same plays", list.get(0).getPlays() == 1
                && second.get(0).getPlays() == 1);

        System.out.println("--- Boundary cases ---");
        check("years 1900 and 2026 are kept", new Artist("X", "pop", 1900).getDebutYear() == 1900
                && new Artist("X", "pop", 2026).getDebutYear() == 2026);
        check("years 1899 and 2027 become 0", new Artist("X", "pop", 1899).getDebutYear() == 0
                && new Artist("X", "pop", 2027).getDebutYear() == 0);
        check("seconds 1 and 3600 are kept", new Song("X", artist, 1).getSeconds() == 1
                && new Song("X", artist, 3600).getSeconds() == 3600);
        check("seconds 0 and 3601 become 0", new Song("X", artist, 0).getSeconds() == 0
                && new Song("X", artist, 3601).getSeconds() == 0);
        check("capacity 0 becomes 1, 101 becomes 100", new Playlist("X", 0).getCapacity() == 1
                && new Playlist("X", 101).getCapacity() == 100);

        Playlist full = new Playlist("Full", 1);
        full.add(a);
        check("add to a full playlist is false", !full.add(b) && full.getCount() == 1);

        Playlist tie = new Playlist("Tie", 2);
        tie.add(b);
        tie.add(c);
        check("mostPlayed returns the first on a tie", tie.mostPlayed() == b);
        check("mostPlayed of an empty playlist is null", new Playlist("Empty", 3).mostPlayed() == null);

        System.out.println("--- Invalid cases ---");
        Artist unknown = new Artist(null, "  ", 0);
        check("bad artist becomes unknown", unknown.toString().equals("Unknown artist (other)"));
        check("unknown year is never active", !unknown.isActiveIn(2026));

        Song bad = new Song("", null, -5);
        check("bad song becomes unknown", bad.getTitle().equals("Untitled")
                && bad.getArtist().getName().equals("Unknown artist")
                && bad.duration().equals("-:--"));
        check("like without plays is false", !bad.like() && bad.getLikes() == 0);
        check("likeRate without plays is 0.0", bad.likeRate() == 0.0);
        check("add null is false", !new Playlist("X", 2).add(null));
        check("add the same object twice is false", !list.add(a) && list.getCount() == 2);
        check("bad indexes are safe", list.get(-1) == null && list.remove(2) == null
                && !list.moveUp(0) && !list.moveUp(2) && list.getCount() == 2);

        System.out.println("--- Copy check ---");
        Song[] copy = list.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", copy.length == 2 && list.get(0) == a);

        System.out.println();
        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}
