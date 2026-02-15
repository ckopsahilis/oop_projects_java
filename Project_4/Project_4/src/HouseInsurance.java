
public class HouseInsurance extends Insurance {
	
	private int squareMeters;

	public HouseInsurance(int code, String surname, int months, int squareMeters) {
		super(code, surname, months);
		this.squareMeters = squareMeters;
	}

	public double calculateCostInsurance() {
		return squareMeters * months / 10.0;
	}
	
    public void printInfo() {
		
		System.out.println("*****House Insurance description*****");
		super.printInfo();
	}

}
