import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		
		
		School school1 = new School("1st Highschool Polygyros", "Papadopoulos");
		School school2 = new School("17th Highschool Thessaloniki", "Nikolaou");
		School school3 = new School("3rd Highschool Patras", "Iosifidou");
		
		ArrayList<School> schools = new ArrayList<School>();
		schools.add(school1);
		schools.add(school2);
		schools.add(school3);
		
		PermanentTeacher t1 = new PermanentTeacher("Kostas", "123456789", 1500.0, 0.1, 3);
		PermanentTeacher t2 = new PermanentTeacher("Maria", "123456788", 1200.0, 0.15, 1);
		SubstituteTeacher t3 = new SubstituteTeacher("Eleni", "123456787", 20.0, 80);
		SubstituteTeacher t4 = new SubstituteTeacher("Giorgos", "123456786", 25.0, 60);
		
		school1.addTeacher(t1);
		school1.addTeacher(t2);
		school2.addTeacher(t3);
		school3.addTeacher(t4);
		
		InputFrame form = new InputFrame(schools);

	}

}
