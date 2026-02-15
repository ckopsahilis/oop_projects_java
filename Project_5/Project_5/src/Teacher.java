
public abstract class Teacher {
	private String name;
	private String AFM;
	
	public Teacher(String name, String AFM) {
		this.name=name;
		this.AFM=AFM;
	}
	
	public abstract double katharesMiniaiesApodoxes();
	
	public String getName() {
		return name;
	}

}
