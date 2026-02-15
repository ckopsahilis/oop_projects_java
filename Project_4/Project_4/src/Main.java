import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
        InsuranceList myList = new InsuranceList();
        
       
        CarInsurance car1 = new CarInsurance(1234, "Smith", 12, 1400);
        CarInsurance car2 = new CarInsurance(1235, "Johnson", 6, 1600);
        
        HouseInsurance house1 = new HouseInsurance(1236, "Roberts", 12, 120);
        HouseInsurance house2 = new HouseInsurance(1237, "James", 24, 100);
        
        myList.addInsurance(car1);
        myList.addInsurance(car2);
        myList.addInsurance(house1);
        myList.addInsurance(house2);
        
        myList.print();
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter the code of an insurance: "); 
        int codeToFind = scanner.nextInt();
        
        Insurance found = myList.searchInsurance(codeToFind);
        
        if (found != null) {

            found.printInfo();
        } else {

            System.out.println("There is no insurance " + codeToFind); 
        }
        
        scanner.close();

	}

}
