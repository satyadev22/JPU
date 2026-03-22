// Java Variable Practice Problems with Solutions

// 🔹 LOCAL VARIABLES
class LocalVariableExamples {
    void square(int num) 
    {
        int result = num * num;
        System.out.println("Square: " + result);
    }

    void circleArea(double radius) 
    {
        double area = 3.14159 * radius * radius;
        System.out.println("Area of circle: " + area);
    }

    void greet() 
    {
        String name = "Sai";
        System.out.println("Hello, " + name);
    }

    void add(int a, int b) 
    {
        int sum = a + b;
        System.out.println("Sum: " + sum);
    }

    void maxOfThree(int x, int y, int z) 
    {
        int max = x;
        if (y > max) max = y;
        if (z > max) max = z;
        System.out.println("Max: " + max);
    }

    void swap(int x, int y) {
        int temp = x;
        x = y;
        y = temp;
        System.out.println("Swapped: x=" + x + ", y=" + y);
    }

    void reverseString(String str) {
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--)
            rev += str.charAt(i);
        System.out.println("Reversed: " + rev);
    }

    void isEven(int n) {
        System.out.println(n + " is " + (n % 2 == 0 ? "Even" : "Odd"));
    }

    void countVowels(String s) {
        int count = 0;
        for (char c : s.toLowerCase().toCharArray())
            if ("aeiou".indexOf(c) >= 0) count++;
        System.out.println("Vowel count: " + count);
    }

    void fibonacci(int n) {
        int a = 0, b = 1;
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }

    void address() {
        String city = "Hyderabad", state = "Telangana";
        System.out.println(city + ", " + state);
    }

    void compoundInterest(double p, double r, double t) {
        double amount = p * Math.pow(1 + r / 100, t);
        System.out.println("Compound Interest = " + (amount - p));
    }

    void arraySum(int[] arr) {
        int sum = 0;
        for (int num : arr) sum += num;
        System.out.println("Array Sum: " + sum);
    }

    void leapYear(int year) {
        boolean leap = (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
        System.out.println(year + " is " + (leap ? "Leap Year" : "Not a Leap Year"));
    }

    void primeNumbers(int limit) {
        for (int i = 2; i <= limit; i++) {
            boolean isPrime = true;
            for (int j = 2; j * j <= i; j++)
                if (i % j == 0) isPrime = false;
            if (isPrime) System.out.print(i + " ");
        }
        System.out.println();
    }

    void isPalindrome(String str) {
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--)
            rev += str.charAt(i);
        System.out.println(str + " is " + (str.equals(rev) ? "Palindrome" : "Not Palindrome"));
    }

    void factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) fact *= i;
        System.out.println("Factorial: " + fact);
    }

    void digitCount(int num) {
        int count = 0;
        while (num != 0) {
            num /= 10;
            count++;
        }
        System.out.println("Digits: " + count);
    }

    void tempConversion(double c) {
        double f = c * 9 / 5 + 32;
        System.out.println("Fahrenheit: " + f);
    }

    void valueChange() {
        int x = 5;
        System.out.println("Initial: " + x);
        x = 10;
        System.out.println("Updated: " + x);
    }
}

// ✅ Instance and Static variable examples will follow in separate code blocks due to size.

public class Main {
    public static void main(String[] args) {
        LocalVariableExamples obj = new LocalVariableExamples();
        obj.square(4);
        obj.circleArea(3);
        obj.greet();
        obj.add(5, 10);
        obj.maxOfThree(4, 7, 2);
        obj.swap(10, 20);
        obj.reverseString("Java");
        obj.isEven(11);
        obj.countVowels("Variable");
        obj.fibonacci(5);
        obj.address();
        obj.compoundInterest(1000, 5, 2);
        obj.arraySum(new int[]{1, 2, 3, 4});
        obj.leapYear(2024);
        obj.primeNumbers(10);
        obj.isPalindrome("madam");
        obj.factorial(5);
        obj.digitCount(12345);
        obj.tempConversion(37);
        obj.valueChange();
    }
}
