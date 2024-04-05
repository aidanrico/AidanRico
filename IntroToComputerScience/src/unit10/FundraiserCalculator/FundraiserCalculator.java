package unit10.FundraiserCalculator;

import java.awt.event.ActionEvent;
import java.text.DecimalFormat;

import javax.swing.JTextField;

public class FundraiserCalculator {

	/*
	 * Tasks 1. Create a global variable that holds the total amount donated and
	 * update this variable every time a donation is made 2. Complete the methods
	 * below to return the operating cost and the total raised after operating cost
	 * is deducted. 3. Update the FundraiserGUI class so that all possible errors
	 * are caught and reported to the user 4. Complete the
	 * createCalculateActionListener() method in the FundraiserGUI class such that
	 * the it shows the updated values 5. Extra Credit - create a class that
	 * encapsulates all listeners and event handlers
	 */
	
	private double total = 0;
	private double percent = 0.83;

	DecimalFormat money = new DecimalFormat("#");

	public double calculateDonation(double donationAmount) {
		double finalDonation = 0;
		try {
			finalDonation = calculateOperatingExpenses(donationAmount);
		} catch (Exception error) {

		}
		return finalDonation;
	}

	// final calculation
	public void donateJButtonActionPerformed(ActionEvent event, JTextField donationJTextField,
			JTextField afterExpensesJTextField, JTextField totalRaisedJTextField) {
		try {
			double donationAmount = Double.parseDouble(donationJTextField.getText());
			total += calculateDonation(donationAmount);

			afterExpensesJTextField.setText(money.format(calculateDonation(donationAmount)));
			totalRaisedJTextField.setText(money.format(total));
		} catch (Exception error) {

		}
	}

	// multiply by 0.83
	public double calculateOperatingExpenses(double donationAmount) {
		double calculationFinished = 0;
		try {
			calculationFinished =  percent * donationAmount;
		} catch (Exception error) {

		}
		return calculationFinished;
	}
}