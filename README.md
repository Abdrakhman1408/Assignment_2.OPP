# Assignment_2.OPP


# Assignment 2 - Playlist

## 1. What the program does

This project is a simple music playlist application
written in Java.

It allows users to create artists, songs and playlists.
Songs can be played and liked.
Playlists support adding, removing and moving songs.

## 2. How to compile and run

Compile the project:

javac -d out src/*.java

Run Main:

java -cp out Main

Run tests:

java -cp out LabTests

## 3. Object Relationships

Artist is associated with Song.
One artist can have many songs.

Playlist has an aggregation relationship with Song.
A song can exist without a playlist.

The getArtist() method can return the original Artist
object because Artist is immutable.

The getSongs() method must return a new array
to protect the internal playlist array.

## 4. Bug and AI Use

One bug I encountered was an incorrect array index
when removing a song. I fixed it by shifting the
remaining songs one position to the left.

AI tool: ChatGPT.
I used AI to understand the assignment requirements,
learn Java concepts and help write and explain code.
