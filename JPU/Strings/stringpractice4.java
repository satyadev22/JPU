package stringpractice4;
public class stringpractice4
{
    public static void main(String []arges)
    {
        String str1=("Pusha X Shikawath");
        String str2=("Pusha X ShikaWath");

        System.out.println(str1.equals(str2));
        System.out.println(str1.equalsIgnoreCase(str2));
        System.out.println(str1==str2);

        String str3="Jai Babu";
        String str4=new String("Jai Bala");

        System.out.println(str3.equals(str4));
        System.out.println(str3.compareTo(str4));

        String str5="Jai AT Babu";
        String str6=", Jai Mahesh Babu";
        System.out.println(str5.contains("Jai Babu"));
        System.out.println(str5.concat(str6));
        System.out.println(str5+str6);
    }
}