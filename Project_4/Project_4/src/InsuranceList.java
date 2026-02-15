import java.util.ArrayList;

public class InsuranceList {
	
	private ArrayList<Insurance> insurances = new ArrayList<>();
	
	public void addInsurance(Insurance i) {
		
        insurances.add(i);
    }
	
	public void print() {
	    System.out.println("All Insurances: ");
	    
	    for (Insurance i : insurances) {     
	        System.out.println(i.getLastName() + ", " + i.calculateCostInsurance() + "$");
	    }
	}
	
	public Insurance searchInsurance(int code) {
		
	    for (Insurance i : insurances) {
	    	
	        if (i.getCode() == code) {
	        	
	            return i; 
	        }
	    }
	    return null; 
	}
}
