package unit8.PrimeNumbers;

public class PrimeNumbersCalculator {

	/**
	 * Determine if value is a prime number
	 * @param value the amount of incoming damage
	 * @return boolean whether the number is prime
	 */
	public boolean isPrime(int value) {
		for (int i = 2; i < value; i++) {
			if (value % i == 0) 
				return false;
		}
		return true;
	}

	/**
	 * Get all the prime numbers from 2 to the upper limit
	 * @param upper limit value
	 * @return all the primes
	 */
	public String getAllPrimes(int upperLimit) {
		String primes = "";
		for (int i = 2; i <= upperLimit; i++) {
			if (isPrime(i)) primes += i + "\n";
		}
		return primes;
	}
	
	
}
