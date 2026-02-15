
import java.util.ArrayList;

public class FilmProgram {
	
	private ArrayList<Film> list;
	
	public FilmProgram() {
		
		list = new ArrayList<Film>();
	}
	
	public void storeFilm(Film f) {
		
		list.add(f);
	}

	public int numberOfFilms() {
		 
		return list.size();
	}
	
	public ArrayList<Film> getList() {
		
		return list;
	}
	
	public ArrayList<Film> candidateFilms() {
		
		ArrayList<Film> candidates = new ArrayList<Film>();
		
		for (Film f : list) {
			
			if (f.isCandidacy()) {
				
				candidates.add(f);
			}
		}
		return candidates;
	}
	
	public ArrayList<Film> monthFilms(int month) {
		
		ArrayList<Film> monthList = new ArrayList<Film>();
		
		for (Film f : list) {
			
			String date = f.getShowDate();
			
			//Κρατάω μόνο το κομμάτι του μήνα
			String monthStr = date.substring(3, 5);
			
			//Το μετατρέπω από string σε αριθμό
			int filmMonth = Integer.parseInt(monthStr);
			
			if (filmMonth == month) {
				
				monthList.add(f);
			}
		}
		return monthList;
	}
	
	//Double = αριθμός με 2 δεκαδικά
	public double filmsMeanTime() {
		
		int sum = 0;
		for (Film f : list) {
			
			sum = sum + f.getPlayingTime();
		}
		
		if (list.size() == 0) {
			return 0.0;
		}
		return (double) sum / list.size();		
	}
	
	public void findFilm(String title) {
		
		for (Film f : list) {
			
			if (f.getTitle().equals(title)) {
				f.print();	
				return;
			}
		}
		System.out.println("The film " + title + " does not belong to the collection");
	}
	
	public void showFilms(ArrayList<Film> alist) {
		
		for (Film f : alist) {
			
			f.print();	
		}
	}
}
