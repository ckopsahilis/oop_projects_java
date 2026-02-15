
public class PermanentTeacher extends Teacher { 
	private double monthlySalary;
	private double cutback;
	private int children;
	
	public PermanentTeacher(String name, String AFM, double monthlySalary, double cutback, int children) {
		super(name, AFM);
		this.monthlySalary = monthlySalary;
		this.cutback = cutback;
		this.children = children;
	}
	
	@Override
	public double katharesMiniaiesApodoxes() {
		return monthlySalary*(1 - cutback) + children * 100;
	}
	

}
