
public class SubstituteTeacher extends Teacher {
	private double hourlyRate;
	private int hoursWorked;

	public SubstituteTeacher(String name, String AFM, double hourlyRate, int hoursWorked) {
		super(name, AFM);
		this.hourlyRate = hourlyRate;
		this.hoursWorked = hoursWorked;
	}

	@Override
	public double katharesMiniaiesApodoxes() {
		return hourlyRate * hoursWorked;
	}

}
