import java.util.Scanner;

public class Diamond
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N : ");
        int n = sc.nextInt();

        System.out.print("Enter Symbol : ");
        char c = sc.next().charAt(0);

        // Upper half of the diamond
        for (int i = 1; i <= n; i++)
        {
            // Spaces before the characters
            for (int j = 1; j <= n - i; j++)
            {
                System.out.print(" ");
            }

            // Characters
            for (int j = 1; j <= i * 2 - 1; j++)
            {
                System.out.print(c);
            }

            System.out.println();
        }

        // Lower half of the diamond
        for (int i = n - 1; i >= 1; i--)
        {
            // Spaces before the characters
            for (int j = 1; j <= n - i; j++)
            {
                System.out.print(" ");
            }

            // Characters
            for (int j = 1; j <= i * 2 - 1; j++)
            {
                System.out.print(c);
            }

            System.out.println();
        }

        sc.close();
    }
}
