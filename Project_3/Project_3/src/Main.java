
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
        FilmProgram myProgram = new FilmProgram();
        
        String answer = "y";
        
        System.out.println("***** QUESTION b: read data for all the films");
        
        do {
        	
        	System.out.print("Give title? ");
            String title = in.nextLine();

            System.out.print("Give director? ");
            String director = in.nextLine();

            System.out.print("Give playing time? ");
            int time = in.nextInt();

            System.out.print("The film is candidate for Oscar? (true/false) ");
            boolean oscar = in.nextBoolean();
            
            //Καθαρισμός buffer
            in.nextLine(); 

            System.out.print("Give show date? ");
            String date = in.nextLine();

            Film f = new Film(title, director, time, date);
            
            f.setCandidacy(oscar);

            myProgram.storeFilm(f);

            System.out.print("Continue? (y/n) ");
            answer = in.nextLine();
            
        } while (answer.equals("y"));
        
        System.out.println("***** QUESTION c: show the list of all the films *****");
        myProgram.showFilms(myProgram.getList());

        System.out.println("***** QUESTION d: show the list of films that are candidate for OSCAR *****");
        myProgram.showFilms(myProgram.candidateFilms());

        System.out.println("***** QUESTION e: show the list of films shown on November *****");
        System.out.print("Give the month to see the program of films? ");
        int month = in.nextInt();
        
        // Καθαρισμός buffer
        in.nextLine(); 
        myProgram.showFilms(myProgram.monthFilms(month));

        System.out.println("***** QUESTION f: mean time of all films *****");
        System.out.println("The mean playing time of all the films in the collection is " + myProgram.filmsMeanTime());

        System.out.println("***** QUESTION g: search for films *****");
        System.out.print("Give the title of the film for searching? ");
        String searchTitle = in.nextLine();
        myProgram.findFilm(searchTitle);
            
        System.out.print("Give the title of the film for searching? ");
        searchTitle = in.nextLine();
        myProgram.findFilm(searchTitle);
        
        // Κλείνουμε το Scanner
        in.close();
	}

}
