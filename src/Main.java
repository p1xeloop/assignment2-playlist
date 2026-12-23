public class Main {
    public static void main(String[] args) {
        System.out.println("=== Artists and songs ===");
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist steppe = new Artist("Steppe Echo", "rock", 2005);
        System.out.println(aru);
        System.out.println(steppe);
        System.out.println("Aru Nova active in 2010? " + aru.isActiveIn(2010));
        System.out.println("Aru Nova active in 2020? " + aru.isActiveIn(2020));

        Song lights = new Song("City Lights", aru, 185);
        Song rain = new Song("Summer Rain", aru, 214); // same artist object as City Lights
        Song road = new Song("Long Road", steppe, 247);
        Song mine = new Song("TODO: YOUR NAME", steppe, 199); // TODO: put your own name here
        System.out.println(lights);
        System.out.println(rain);
        System.out.println(road);
        System.out.println(mine);
        System.out.println("Same artist object? " + (lights.getArtist() == rain.getArtist()));

        System.out.println();
        System.out.println("=== Invalid data ===");
        Artist badArtist = new Artist("  ", null, 1500);
        Song badSong = new Song(null, null, -20);
        System.out.println(badArtist);
        System.out.println(badSong);

        System.out.println();
        System.out.println("=== Two playlists, one shared song ===");
        Playlist morning = new Playlist("Morning", 5);
        morning.add(lights);
        morning.add(rain);
        morning.add(mine);
        Playlist trip = new Playlist("Road trip", 3);
        trip.add(road);
        trip.add(lights); // shared with Morning
        System.out.println("Add City Lights to Morning again: " + morning.add(lights));

        morning.playAll();
        morning.playAll();
        trip.playAll();

        System.out.println("Like City Lights: " + lights.like());
        System.out.println("Like City Lights: " + lights.like());
        System.out.println("Like Long Road: " + road.like());
        System.out.println("Like Long Road again (only 1 play): " + road.like());
        System.out.printf("Like rate of City Lights: %.2f%n", lights.likeRate());

        System.out.println();
        morning.printReport();
        System.out.println();
        trip.printReport();

        System.out.println();
        System.out.println("=== The shared song has the same plays ===");
        System.out.println("Plays in Morning: " + morning.get(0).getPlays());
        System.out.println("Plays in Road trip: " + trip.get(1).getPlays());
        System.out.println("Same object? " + (morning.get(0) == trip.get(1)));

        System.out.println();
        System.out.println("=== mostPlayed, moveUp, remove ===");
        System.out.println("Most played in Morning: " + morning.mostPlayed());
        System.out.println("Move song 3 up: " + morning.moveUp(2));
        System.out.println("Move song 1 up: " + morning.moveUp(0));
        morning.printReport();
        System.out.println("Removed: " + morning.remove(0));
        System.out.println("Remove a bad index: " + morning.remove(10));
        morning.printReport();

        System.out.println();
        System.out.println("=== getSongs() returns a copy ===");
        Song[] copy = morning.getSongs();
        copy[0] = null;
        System.out.println("Copy after the change: " + copy[0]);
        System.out.println("Playlist after the change: " + morning.get(0));
    }
}
