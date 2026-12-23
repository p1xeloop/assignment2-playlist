# Assignment 2. Playlist

## 1. What the program does

This program is the core of a small music app. An `Artist` never changes, a `Song` belongs to one artist and counts its plays and likes, and a `Playlist` keeps songs in a fixed order. The same song object can be in several playlists, so its plays are the same everywhere. Bad input never crashes the program: missing or impossible values are stored as unknown.

![Class diagram](docs/classes.png)

## 2. How to compile and run

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

Main output:

![Main output](docs/screenshots/main.png)

All tests passing:

![Tests](docs/screenshots/tests.png)

## 3. Questions

**Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**

Artist is immutable: its fields cannot be changed after creation, so outside code cannot modify it. An array is mutable. If `getSongs()` returned the internal array, outside code could change the songs inside the playlist without using its methods. A new copy protects the playlist.

**Why is the link between Playlist and Song an aggregation?**

Playlist holds references to Song objects, but it does not own them. Songs are created outside the playlist, the same song can belong to several playlists, and deleting a playlist does not destroy its songs.

**One bug I met and how I fixed it**

I got the error "variable mine is already defined" because I declared it two times. Later I understood that one method cannot have two variables with the same name. I fixed it by deleting the second line and changing the first one.

<img width="1522" height="715" alt="image" src="https://github.com/user-attachments/assets/51bcfbad-e6af-4ed6-9b96-0ab9e9620ead" />


## 4. AI use

Tool: Claude (Anthropic).

- It wrote the first version of `Artist.java`, `Song.java`, `Playlist.java`, `Main.java` and `LabTests.java`.
- It wrote `.gitignore` and parts 1, 2 and 4 of this README.
- It made the class diagram as a draw.io file and exported the picture.
- It explained the ideas for part 3 and shortened my answers there, and helped me with Git.

I ran the program and the tests myself and changed `Main.java`.
AI code completion in the IDE was turned off.
