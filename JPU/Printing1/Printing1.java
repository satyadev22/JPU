package printing;
public class Printing1
{
  public static void main(String []args) 
  {
    int x=10;
    float y=12.56f;
    char z='D';
    String Str="jai Babu";
    System.out.printf("%3$s %2$f  \n %1$d %4$c", x, y, Str, z);
  }
}