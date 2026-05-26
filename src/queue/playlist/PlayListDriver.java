package queue.playlist;

public class PlayListDriver {

	public static void main(String[] args) {

		PlayList p1 = new PlayList("M39");

		p1.addSong("Aadat", "Atif Aslam", "Mitun Sharma", "Kaliyug");

		p1.addSong("Hassen", "Talwinder", "Talwinder", "Hassen");

		p1.addSong("Zingat", "Ajay Atul", "Ajay Atul", "Sairat");

		p1.addSong("LalPari", "Hony Singh", "Hony Singh", "HouseFull 5");

		p1.addSong(null, null, null, null);

		System.out.println(p1);

		System.out.println("-------------");

		p1.playNext();

		System.out.println("-------------");

//		p1.shuffleplayList();

		System.out.println(p1);

		System.out.println("-------------");

		p1.addNextSong("Chandra", "Shreya Ghoshal", "Guru Thakur", "Chandramukhi");

		System.out.println(p1);

		System.out.println("----------------");

		p1.addNextSong("LalPari", "Hony Singh", "Hony Singh", "HouseFull 5");

		System.out.println(p1);
	}
}
