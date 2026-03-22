import java.util.Scanner;

class Expression {
    public static void main(String[] args) {
        float base, height, area;

        System.out.println("Enter the Base, Height: ");
        Scanner sc = new Scanner(System.in);
        
        base = sc.nextFloat();
        height = sc.nextFloat();

        area = (base * height) / 2f;

        System.out.println("Area of triangle: " + area);
    }
}
