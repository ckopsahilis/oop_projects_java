
public abstract class Insurance {
	
	protected int code;
	protected String lastname;
	protected int months;
	
	public Insurance(int code, String surname, int months) {
		
		this.code = code;
		this.lastname = surname;
		this.months = months;
	}
	
	public abstract double calculateCostInsurance();
	
	public void printInfo() {
		System.out.println("Insurance code number: " + code);
		System.out.println("Insured's last name: " + lastname);
		System.out.println("Insurance duration: " + months);
		System.out.println("Insurance cost: " + calculateCostInsurance() + "$");
    }
    
    public int getCode() {
        return code;
    }
    
    public String getLastName() {
        return lastname;
    }
}
