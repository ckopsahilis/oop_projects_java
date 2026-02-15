
public class TestEmployee {

	public static void main(String[] args) {
		
		// "Ελένη Παπαδοπούλου", "ΠΕ", Διδακτορικό, 25 έτη, Έγγαμος, 2 παιδιά, 1800 μισθός.
        Employee emp1 = new Employee("Ελένη Παπαδοπούλου", "ΠΕ", 2, 25, true, 2, 1800);

        // "Νίκος Παπαδόπουλος", "ΠΕ", Μεταπτυχιακό, 4 έτη, Έγγαμος, 2 παιδιά, 1200 μισθός.
        Employee emp2 = new Employee("Νίκος Παπαδόπουλος", "ΠΕ", 1, 4, true, 2, 1200);
        
        System.out.println("==============================");
        emp1.printData(); 
        System.out.println("==============================");
        System.out.println("==============================");
        emp2.printData(); 
        System.out.println("==============================");
        
        System.out.println("*** Αλλαγή του αριθμού ανήλικων παιδιών του/της " + emp1.getName());
        emp1.changeNoChildren(-3); 

        System.out.println("*** Αλλαγή του αριθμού ανήλικων παιδιών του/της " + emp1.getName());
        emp1.changeNoChildren(-2); 

        System.out.println("*** Υπολογισμός μηνιαίου εισοδήματος του/της " + emp1.getName());
        emp1.calculateBonus(10, 30); 

        System.out.println("==============================");
        emp1.printData(); 
        System.out.println("==============================");
        
        System.out.println("*** Υπολογισμός μηνιαίου εισοδήματος του/της " + emp2.getName());
        emp2.calculateBonus(10, 30); 
        
        System.out.println("==============================");
        emp2.printData(); 
        System.out.println("==============================");

	}

}
