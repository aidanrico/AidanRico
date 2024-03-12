package unit8.PrimeNumbers;

public class PrimeNumbersCalculator {
//logic
	public boolean isPrime(int number) {
		if (number <= 1) {
			return false;
		}
		for (int i = 2; i < number; i++) {
			if (number % i == 0) {
				return false;
			}

		}
		return true;
	}

	public String findPrimeNumbers(int upperLimit) {
		String primes = "";
		for (int i = 2; i <= upperLimit; i++) {
			if (isPrime(i)) {
				primes += i + "\n";
			}
		}

		return primes;
	}

}
