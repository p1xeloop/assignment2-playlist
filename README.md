# assignment2-playlist
this project not my own idea , so basically fundamentals of oop
1. What the program does
This program is the core of a small music app. An Artist never changes, a Song belongs to one artist and counts its plays and likes, and a Playlist keeps songs in a fixed order. The same song object can be in several playlists, so its plays are the same everywhere. Bad input never crashes the program: missing or impossible values are stored as unknown.

Class diagram
<img width="1300" height="420" alt="image" src="https://github.com/user-attachments/assets/e41b0374-87ba-4320-ad4c-9febc74e2a68" />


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

TODO: answer in your own words

Why is the link between Playlist and Song an aggregation?

TODO: answer in your own words

One bug I met and how I fixed it

TODO: describe a real bug you met

4. AI use
Tool: Claude (Anthropic). It wrote the first version of Artist.java, Song.java, Playlist.java, Main.java and LabTests.java, the .gitignore, and parts 1, 2 and 4 of this README. AI code completion in the IDE was turned off.

TODO: update this so it matches what you changed or wrote yourself, and check that the last sentence is true
