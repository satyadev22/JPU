package printing;
public class Printingflags
{
    public static void main(String []args)
    {
        int d=-1;
        float a=1234.788f;
        String str="Babu";
        System.out.printf("%(9d \n %6.2f \n %-20s \n %20s",d,a,str,str);
        System.out.format("\n %(9d \n %6.2f \n %-20s \n %20s",d,a,str,str);
    }
}

