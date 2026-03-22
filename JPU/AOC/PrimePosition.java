import java.util.*;

public class PrimePosition
{
    
    // Check if a number is prime
    public static boolean isPrime(int num)
    {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++)
        {
            if (num % i == 0)
                return false;
        }
        return true;
    }

    // Generate first n primes
    public static List<Integer> generatePrimes(int n)
    {
        List<Integer> primes = new ArrayList<>();
        int num = 2;
        while (primes.size() < n)
        {
            if (isPrime(num))
                primes.add(num);
            num++;
        }
        return primes;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String input = sc.next();

        // Convert to digit positions
        List<Integer> positions = new ArrayList<>();
        int maxPos = 0;

        for (char ch : input.toCharArray())
        {
            int pos = Character.getNumericValue(ch);
            positions.add(pos);
            if (pos > maxPos)
                maxPos = pos;
        }

        // Generate required prime numbers
        List<Integer> primeList = generatePrimes(maxPos);

        System.out.print("Corresponding primes: ");
        for (int pos : positions)
        {
            System.out.print(primeList.get(pos - 1) + " ");
        }
    }
}
