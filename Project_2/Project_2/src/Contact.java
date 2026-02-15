
public class Contact {
	
	private String address;
	private String town;
	private int zipCode;
	private String phoneNumber;
	
	// Κατασκευαστής για τα στοιχεία επικοινωνίας.
	public Contact(String address, String town, int zipCode, String phoneNumber) {
		
		this.address = address;
		this.town = town;
		this.zipCode = zipCode;
		this.phoneNumber = phoneNumber;
	}

	// Getters και Setters
	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getTown() {
		return town;
	}

	public void setTown(String town) {
		this.town = town;
	}

	public int getZipCode() {
		return zipCode;
	}

	public void setZipCode(int zipCode) {
		this.zipCode = zipCode;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	public void setFullAddress(String address, String town, int zipCode) {
		
		this.address = address;
		this.town = town;
		this.zipCode = zipCode;	
	}
	
	public String getFullAddress() {
		
		if ( (address != null) && (town != null) && (zipCode != 0) ) {
			return address + ", " + town + ", " + zipCode;
		}
		else {
			
			String errorMessage = "";
			
			if (address == null) {
				errorMessage = errorMessage + "Missing address.\n";
			}
			
			if (town == null) {
				errorMessage = errorMessage + "Missing town.\n";
			}
			
			if (zipCode == 0) {
				errorMessage = errorMessage + "Missing zip code.\n";
			}
			
			errorMessage = errorMessage + "Please update!";
			return errorMessage;
		}
			   
	}
}
