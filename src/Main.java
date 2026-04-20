import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("enter a number");
int n= sc.nextInt();

EvenOrOdd ev = new EvenOrOdd();
ev.evenorodd(n);

Factorial fact= new Factorial();
System.out.println(fact.factorial(n));

PositiveOrNegative pos= new PositiveOrNegative();
pos.posorneg(n);

PrimeNumber pm = new PrimeNumber();
pm.isPrime(n);

ReverseNum r= new ReverseNum();
System.out.println(r.reverse(n));

  Palindrome pal = new Palindrome();
  pal.palindrome(n);

  CountDigit c= new CountDigit();
  c.countdig(n);

  Fibonacci_series fb= new Fibonacci_series();
  fb.fibonacci(n);

  GCDCode gc = new GCDCode();
  gc.gcd(12,36);
    }
}