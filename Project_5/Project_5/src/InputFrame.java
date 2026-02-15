import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

public class InputFrame extends JFrame {

	private ArrayList<School> schools;
	private JTextField schoolField;
	
	// Βήμα 1. Δημιουργία υποδοχέα
	private JPanel panel;

	// Βήμα 2. Δημιουργία γρ. συστατικών
	private JButton ektypwsi;
	
	public InputFrame(ArrayList<School> schools) {
		
		this.schools = schools;
		
		panel = new JPanel();
		
		schoolField = new JTextField("Eisagete to onoma ths sxolikhs monadas pou sas endiaferei");
		
		ektypwsi = new JButton("Ektypwsi");
		
		// Event Handling Βήμα 3. Κατασκευή ακροατή & 
		// Event Handling Βήμα 4. Καταχώρηση ακροατή στην πηγή των συμβάντων
		ektypwsi.addActionListener(new ButtonListener());
		
		// Βήμα 3. Προσθήκη γρ. συστατικών στον υποδοχέα
		panel.add(schoolField);
		panel.add(ektypwsi);
		
		// Βήμα 4. Προσαρμογή υποδοχέα στο παράθυρο
		this.setContentPane(panel);
	
		
		this.setSize(500, 250);
		this.setVisible(true);
		this.setTitle("Input Form");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	// Event Handling Βήμα 1. Δημιουργία κλάσης ακροατή
	private class ButtonListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			// Event Handling Βήμα 2. Συγγραφή εκτελούμενου κώδικα
			String searchName = schoolField.getText();
			
			for (School school : schools) {
				if (school.getName().equals(searchName)) {
					System.out.println("Σχολική Μονάδα: " + school.getName());
					System.out.println("Εκπαιδευτικοί:");
					for (Teacher teacher : school.getAllTeachers()) {
						System.out.println("  Όνομα: " + teacher.getName() + 
							" - Καθαρές Μηνιαίες Αποδοχές: " + teacher.katharesMiniaiesApodoxes() + "€");
					}
					return;
				}
			}
			System.out.println("Δεν βρέθηκε σχολική μονάδα με όνομα: " + searchName);
		}
	}

}
