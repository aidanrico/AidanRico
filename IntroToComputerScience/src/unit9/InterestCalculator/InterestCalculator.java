package unit9.InterestCalculator;

import java.text.DecimalFormat;

public class InterestCalculator {
	
         //Yearly Calculations
	    //calculate the total value for each year
	 	public String calculateBalances(double principal, double rate, int year)
	 	{
	 		DecimalFormat dollars = new DecimalFormat("$0.00");
	 		String balances = "";
	 		for(int i = 1; i <= year; i++)
	 		{
	 			double amount = this.calculateBalance(principal, i, rate);
	 			balances += "\n" + i + "\t" + dollars.format(amount);
	 		} 
		   return balances;
	 	}
	  
	  
	   //calculate the amount for the current year
	   public double calculateBalance(double principal, int currentYear, double rate)
	   {
		   double amount = principal * Math.pow( ( 1 + rate / 100 ), currentYear );
		   return amount;
	   }
	   
	   
	   //Monthly Calculations
   
} 

