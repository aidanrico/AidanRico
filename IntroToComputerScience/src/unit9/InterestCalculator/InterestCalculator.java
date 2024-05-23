package unit9.InterestCalculator;

import java.text.DecimalFormat;

public class InterestCalculator {
	// when monthly is pressed
	public String calculateMonthsBalances(double principal, double rate, int year) {
		DecimalFormat dollars = new DecimalFormat("$0.00");
		String balances = ""; 
		for (int i = 1; i <= year; i++) {
			double amount = this.calculateMonthsBalance(principal, i, rate);
			balances += "\n" + i + "\t" + dollars.format(amount);
		}
		return balances;
	}
	//divide by 1200 for monthly
	public double calculateMonthsBalance(double principal, int currentMonth, double rate) {
		double amount = principal * Math.pow((1 + rate / 1200), currentMonth);
		return amount;
	}

	//when Yearly is pressed
	//divide by 100 for yearly
	public String calculateBalances(double principal, double rate, int year) {
		DecimalFormat dollars = new DecimalFormat("$0.00");
		String balances = "";
		for (int i = 1; i <= year; i++) {
			double amount = this.calculateBalance(principal, i, rate);
			balances += "\n" + i + "\t" + dollars.format(amount);
		}
		return balances;
	}

	public double calculateBalance(double principal, int currentYear, double rate) {
		double amount = principal * Math.pow((1 + rate / 100), currentYear);
		return amount;
	}

}
