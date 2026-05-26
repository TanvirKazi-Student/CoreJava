package queue.playlist;

import queue.ArrayQueue;

public class PlayList {

	String name;

	private ArrayQueue<Song> list = new ArrayQueue<Song>();

	private PlayList() {

	}

	public PlayList(String name) {
		super();
		this.name = name;
	}

	public boolean addSong(String name, String singer, String lyrics, String movie) {
		if (name != null && singer != null && lyrics != null && movie != null) {
			list.add(new Song(name, singer, lyrics, movie));
			System.out.println(name + "song added!");
			return true;
		}
		return false;
	}

	public void showCurrentSong() {
		Song s = list.element();
		if (s != null) {
			System.out.println(s);
		} else {
			System.out.println("no song in the palylist");
		}
	}

	public void playNext() {
		if (list.size() > 1) {
			list.remove();
			System.out.println(list.element().name + " is playing next");
		} else {
			System.out.println("no more song in the playlist");
		}
	}

	public boolean searchSong(String name, String singer, String lyrics, String movie) {
		return list.contains(new Song(name, singer, lyrics, movie));
	}

	public void shuffleplayList() {
		list.shuffle();
	}

	public boolean addNextSong(String name, String singer, String lyrics, String movie) {
		return list.makenextHead(new Song(name, singer, lyrics, movie));
	}

	public String toString() {
		return list.toString();
	}

}
