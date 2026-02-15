
public class Main {

	public static void main(String[] args) {
		     
        Contact papadopoulosHome = new Contact("Egnatia 40", "Thessaloniki", 44656, "2310897678");
        Contact papadopoulosWork = new Contact("Kassandrou 150", "Thessaloniki", 54634, "2310234567");
        
        Loaner loaner1 = new Loaner("Papadopoulos Periklhs", papadopoulosHome, papadopoulosWork, 5000);
        Loaner loaner2 = new Loaner("Stelios Xinogalos","Egnatias 156", "Thessaloniki", 54006, "2310123456", "UoM", "Thessaloniki", 54006, "2310765432", 4000);
                
        // Στέλνουμε 4 υπενθυμίσεις στον 1ο Loaner
        loaner1.sendReminder(); 
        loaner1.sendReminder(); 
        loaner1.sendReminder(); 
        loaner1.sendReminder(); 
        
        // Ο 2ος δανειστής εξοφλεί όλο το ποσό 
        loaner2.payment(4000);
        
        // Στέλνουμε υπενθύμιση στον 2ο Loaner 
        loaner2.sendReminder(); // (Δεν πρέπει να τυπώσει τίποτα, αφού amountDue=0)

        // Ο 1ος Loaner πληρώνει 2000€ 
        loaner1.payment(2000); 
        
        // Στέλνουμε 5η υπενθύμιση στον 1ο δανειστή 
        loaner1.sendReminder(); 
        
        // Ο 1ος Loaner πληρώνει 3000€ (εξόφληση) 
        loaner1.payment(3000);
        
        // Στέλνουμε υπενθύμιση στον 1ο Loaner
        loaner1.sendReminder(); // (Δεν πρέπει να τυπώσει τίποτα)

	}

}
