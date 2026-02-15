
public class Loaner {
	
	private String name;
	private Contact homeAddress;
	private Contact workAddress;
	private int amountDue;
	private int reminder;
	
	// Κατασκευαστής 1
	public Loaner(String aName,
            String haddress, String htown, int hzipCode, String hphoneNumber,
            String waddress, String wtown, int wzipCode, String wphoneNumber, int amount) {
		
		this.name = aName;
		this.amountDue = amount;
		this.reminder = 0;
		
		this.homeAddress = new Contact(haddress, htown, hzipCode, hphoneNumber);
		this.workAddress = new Contact(waddress, wtown, wzipCode, wphoneNumber);
	}
	
	// Κατασκευαστής 2
	public Loaner(String theName, Contact theHomeAddress, Contact theWorkAddress, int theAmountDue) {
		
		this.name = theName;
        this.homeAddress = theHomeAddress;
        this.workAddress = theWorkAddress;
        this.amountDue = theAmountDue;
        this.reminder = 0;
	}
	
	// Setters
	public void reduceAmount(int amount) {
		
		amountDue = amountDue - amount;
	}
	
	public void incrementReminder() {
		
		if (amountDue > 0) {
			
			reminder = reminder + 1;
		}
		else {
			
			reminder = 0;
		}
	}
	
	public void receipt(int amount) {
		

        System.out.println("*********** Receipt ***********"); 
        System.out.println("Ο/Η " + name + " paid " + amount);
        System.out.println( homeAddress.getFullAddress() );
        System.out.println("The rest is " + amountDue + " Euro");
        System.out.println("*******************************");
        
	}
	
	public void payment(int amount) {
		
		reduceAmount(amount);
		receipt(amount);
	}
	
    public void message(Contact address) {
    	
    	System.out.println("**************** Remind " + (reminder + 1) + " ****************");
		System.out.println(name);
		System.out.println( address.getFullAddress() );
		System.out.println("Please pay " + amountDue + " Euro by the end of the month");
        System.out.println("******************************************");
	
    }
    
    public void recordedMessage(Contact address) {
    	
    	System.out.println("********** Recorded message **********");
    	System.out.println("********** Remind " + (reminder + 1) + " **********");
        System.out.println("I am calling " + address.getPhoneNumber());
        System.out.println(name);
        System.out.println("Please pay " + amountDue + " Euro by the end of the month");
        System.out.println("******************************************");
    }
    
    public void sendReminder() {
    	
    	if (amountDue <= 0) {
    		return;
    	}
    	
    	if (reminder == 0) {
    		message(workAddress);
    		incrementReminder();
    	}
    	else if (reminder == 1){ 
    		message(homeAddress);
    		incrementReminder();
    	}
    	else if (reminder == 2) {
    		recordedMessage(workAddress);
    		incrementReminder();
    	}
    	else if (reminder == 3) {
    		recordedMessage(homeAddress);
    		incrementReminder();
    	}
    	else {
    		recordedMessage(homeAddress);
    		System.out.println("********** Last warning!!! **********");
            System.out.println("The remaining amount of your loan will be subtracted from your salary.");
            System.out.println("*************************************");
    	}
    }
    
}
