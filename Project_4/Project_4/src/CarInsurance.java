
public class CarInsurance extends Insurance {
	
	private int cubicCentimeters;

	public CarInsurance(int code, String surname, int months, int cubicCentimeters) {
		super(code, surname, months);
		this.cubicCentimeters = cubicCentimeters;
	}

	public double calculateCostInsurance() {
		return cubicCentimeters * months / 60.0;
	}
	
	public void printInfo() {
		
		System.out.println("*****Car Insurance description*****");
		super.printInfo();
	}
	
}
