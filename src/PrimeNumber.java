public class PrimeNumber {


    public void isPrime(int n) {
        if (n <= 1) {
            System.out.println("not prime");
        } else {
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    System.out.println("not prime");
                } else {
                    System.out.println("it is prime");
                }
            }

        }
    }
}
