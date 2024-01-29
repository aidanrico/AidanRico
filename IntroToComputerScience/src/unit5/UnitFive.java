package unit5;

public class UnitFive {

	public static void main(String[] args) {
		
		// Binary calculation
		String binary = "11010101";
		int sum = 0;
		
		for (int i = 0; i < binary.length(); i++) {
			sum += Integer.parseInt("" + binary.charAt(7 - i)) 
					* ((int)Math.pow(2, i));
		}
		
		System.out.println("Binary Calculation: " + sum); // 128 + 64 + 16 + 4 + 1 = 213
		
		
		
		// Digit stripping
		int number = 12345;
		sum = 0;
		while (number > 0) {
			sum += number % 10;
			number /= 10;
		}
		System.out.println("Digit stripping: " + sum);

	}

}
