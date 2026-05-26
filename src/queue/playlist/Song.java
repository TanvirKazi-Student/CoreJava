package queue.playlist;

public class Song {

	String name;
	String singer;
	String lyrics;
	String movie;

	public Song() {

	}

	public Song(String name, String singer, String lyrics, String movie) {
		this.name = name;
		this.singer = singer;
		this.lyrics = lyrics;
		this.movie = movie;
	}

	@Override
	public String toString() {
		return "Song [name=" + name + ", singer=" + singer + ", lyrics=" + lyrics + ", movie=" + movie + "]";
	}
}
