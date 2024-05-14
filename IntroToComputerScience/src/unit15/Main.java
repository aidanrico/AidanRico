package unit15;

public class Main {

	public static void main(String[] args) {
		Artist ruv = new Artist("Ruv", "June 20 2001");
		
		Song chair = new Song("Chair", 60, "May 13 2024", "Rap");
		Song laptop = new Song("Laptop", 200, "February 02 2013", "Country");
		Song tissue = new Song("Tissue", 60, "May 01 2002", "Rap");
		Song ruvSong = new Song("Ruv Song", 500, "August 31 2001", "R&B");
		
		ruv.addSong(chair);
		ruv.addSong(laptop);
		ruv.addSong(tissue);
		ruv.addSong(ruvSong);
		
		//System.out.println(ruv.getSongs().get(0).getTitle());
	}
}
