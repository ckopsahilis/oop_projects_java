public class Employee{
	
	private String name;
    private String education;
    private int postGrad;
    private int years;
    private boolean married;
    private int noChildren;
    private int salary;
    private int bonus;   
    
    // Κατασκευαστής -> (Param = Παράμετρος)
    public Employee(String nameParam, String educationParam, int postGradParam, int yearsParam, boolean marriedParam, int noChildrenParam, int salaryParam) {
    	
    		name = nameParam;
    		education = educationParam;
    		postGrad = postGradParam;
    		years = yearsParam;
    		married = marriedParam;
    		noChildren = noChildrenParam;
    		salary = salaryParam;
    		bonus = 0;
    	}

// Getters ->
    
public String getName() {
	
	return name;																																																																																																																			
}

public String getEducation() {
	
	return education;
}

public int getPostGrad() {
	
	return postGrad;
}

public int getYears() {
	
	return years;
}

public boolean getMarried() {
	
	return married;
}

public int getNoChildren() {
	
	return noChildren;
}

public int getSalary() {
	
    return salary;
}

public int getBonus() {
	
	return bonus;
}

// Setters ->

public void setEducation(String newEducation) {
	
	education = newEducation;
}

public void setPostGrad(int newPostGrad) {
	
	postGrad = newPostGrad;
}

public void increaseYears() {
	
	years = years + 1;
}

public void setMarried(boolean newMarried) {
	
	married = newMarried;
}

public void changeNoChildren(int change) {
	
	int newTotal = noChildren + change;
	if (newTotal >= 0) {
	    noChildren = newTotal;
	} 
	else {
	    System.out.println("Λάθος! Δεν επιτρέπεται αρνητικός αριθμός παιδιών"); 
	}
}

public void calculateBonus(int amountPerYear, int amountPerChild) {
	
	int totalCalculatedBonus = 0;
	
	int yearsBonus = years*amountPerYear;
	totalCalculatedBonus = totalCalculatedBonus + yearsBonus;
	
	if (married == true) {
		totalCalculatedBonus = totalCalculatedBonus + 50;
	}
	
	int childrenBonus = noChildren*amountPerChild;
	totalCalculatedBonus = totalCalculatedBonus + childrenBonus;
	
	if (postGrad == 1) {
		totalCalculatedBonus = totalCalculatedBonus + 50;	
	}
	else if (postGrad == 2) {
		totalCalculatedBonus = totalCalculatedBonus + 100;
	}
	
	bonus = totalCalculatedBonus;
	
}

public int getMonthlyIncome() {
	
	return  salary + bonus;
}

public void printData() {
	
	System.out.println("Ονοματεπώνυμο: " + getName());
	
    System.out.println("Βαθμίδα Εκπαίδευσης: " + getEducation()); 
    
    if (postGrad == 1) {
        System.out.println("Μεταπτυχιακές σπουδές: Μεταπτυχιακό δίπλωμα");
    }
    else if (postGrad == 2) {
        System.out.println("Μεταπτυχιακές σπουδές: Διδακτορικό δίπλωμα");
    }
    else {
        System.out.println("Μεταπτυχιακές σπουδές: Δεν έχει");
    }
    
    System.out.println("Έτη υπηρεσίας: " + getYears()); 

    if (married == true) { 
         System.out.println("Οικογενειακή κατάσταση: Έγγαμος");
    }
    else {
         System.out.println("Οικογενειακή κατάσταση: Άγαμος");
    }

    System.out.println("Αριθμός ανήλικων παιδιών: " + getNoChildren());
    
    System.out.println("Μισθός: " + getSalary() + " euros");
    
    System.out.println("Μηνιαίο εισόδημα: " + getMonthlyIncome() + " euros");
}

}