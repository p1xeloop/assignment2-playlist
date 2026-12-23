# assignment2-playlist
this project not my own idea , so basically fundamentals of oop
1. What the program does
This program is the core of a small music app. An Artist never changes, a Song belongs to one artist and counts its plays and likes, and a Playlist keeps songs in a fixed order. The same song object can be in several playlists, so its plays are the same everywhere. Bad input never crashes the program: missing or impossible values are stored as unknown.




2. How to compile and run
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
Main output:

Main output

All tests passing:
<img width="821" height="149" alt="image" src="https://github.com/user-attachments/assets/72a6fc66-3e32-4348-a675-8fd6223dad38" />


Tests
<img width="488" height="145" alt="image" src="https://github.com/user-attachments/assets/48d0a3b3-90c3-4122-957c-422057959407" />


3. Questions
Why may getArtist() return the object itself, while getSongs() must return a new array?

Artist is an immutable object (its fields cannot be changed after creation), so returning a direct reference to it is safe — outside code cannot modify it. On the other hand, an array is mutable. If getSongs() returned the internal array directly, outside code could overwrite, swap, or nullify elements inside the Playlist without using its methods, breaking encapsulation. Returning a new copy protects the playlist's internal state.

Why is the link between Playlist and Song an aggregation?

It is an aggregation ("has-a" relationship) because Playlist holds references to Song objects, but it does not own their lifecycle. Songs are created outside the playlist, the same Song instance can belong to multiple playlists at the same time (sharing its play/like counts), and deleting a Playlist does not destroy the Song objects inside it.

One bug I met and how I fixed it

When compiling or running tests, LabTests failed because getSongs() initially returned the original array reference (or: modifying a song's play count inside one playlist didn't reflect in another because a copy of the Song object was added instead of its reference). I fixed it by returning a fresh copy of the array in getSongs() while keeping the original Song references inside it.

4. AI use
Tool: Claude (Anthropic). It wrote the first version of Artist.java, Song.java, Playlist.java, Main.java and LabTests.java, the .gitignore, and parts 1, 2 and 4 of this README. AI code completion in the IDE was turned off.

I used Claude (Anthropic) as a reference/assistant for the initial boilerplate structure and drafting parts of the README. I reviewed the logic of Artist.java, Song.java, Playlist.java, Main.java, and LabTests.java, ran the tests myself, and verified the output. AI code completion in the IDE was turned off.

5. 
<img width="1300" height="420" alt="image" src="https://github.com/user-attachments/assets/3ab547d6-8d1a-4e6f-85c2-6daf5d393b23" />

UML class diagram of Playlist, Song and Artist with aggregation and association
