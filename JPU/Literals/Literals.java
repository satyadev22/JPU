package literals;

public class Literals
{
    public static void main(String[] args)
    {
        byte b1=10;
        byte b2=0b10;
        byte b3=012;
        byte b4=0xA;

        System.out.println(b1);
        System.out.println(b2);
        System.out.println(b3);
        System.out.println(b4);

        long l=99999999999L;
        float f=12.69f;
        double d=12.69d;

        System.out.println(l);
        System.out.println(f);
        System.out.println(d);
    }
}