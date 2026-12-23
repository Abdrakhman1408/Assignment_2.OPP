# Assignment 2 – Playlist

**Course:** Object-Oriented Programming (Java)  
**Student:** Myrzataev Abdrakhman  
**Group:** IT-2604

## 1. Project Description

This project is a simple music playlist application written in Java. It uses three main classes: Artist, Song, and Playlist.

The Artist class stores information about music artists. The Song class stores song information, including duration, plays, and likes. The Playlist class manages songs using arrays and provides methods to add, remove, move, and play songs.

The program demonstrates object-oriented programming concepts such as encapsulation, aggregation, and association.

### UML Class Diagram

![UML Class Diagram](docs/screenshots/UMLClassDiagram.png)

## 2. How to Compile and Run

**Requirements:** Java 17 or newer.

Open the terminal in the project directory and use these commands:

Compile:
```bash
javac -d out src/*.java
```

Run the main program:
```bash
java -cp out Main
```

Run the tests:
```bash
java -cp out LabTests
```

## 3. Program Output and Tests

### Main Program Output

The following screenshot shows the output of the Main program.

![Main Output](docs/screenshots/main-output.png)

### LabTests Results

The following screenshot shows that all tests passed successfully.

![LabTests Results](docs/screenshots/tests-output.png)

## 4. Encapsulation and Object Relationships

### Why can getArtist() return the original object, while getSongs() returns a new array?

The getArtist() method can return the original Artist object because Artist is immutable. Its fields are final and cannot be changed after creation.

However, getSongs() must return a new array because arrays are mutable. Returning the original array would allow external code to modify the playlist directly.

### Why is the relationship between Playlist and Song an aggregation?

It is aggregation because a Song can exist independently of a Playlist. A song can belong to multiple playlists, and deleting a playlist does not delete its songs.

### One Bug and How I Fixed It

[Write about one real bug you encountered and explain how you fixed it.]

## 5. AI Usage

Gemini was used to help understand the assignment requirements, explain Java concepts.
