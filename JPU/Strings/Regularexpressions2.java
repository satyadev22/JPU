package Regularexpressions2;

public class Regularexpressions2
{
    public static void main(String [] args)
    {
        String str1="abcbcbc";// only abc letters can use multile times//
        System.out.println(str1.matches("[abc]*"));

        String str2="acbbcbc";
        System.out.println(str2.matches("[abc]{3,7}"));

        String str3="jaibabu99@gmail.com";
        System.out.println(str3.matches("^[a-zA-Z0-9]{3}@[.com]"));
        System.out.println(str3.matches(".*gmail.*"));
        System.out.println(str3.matches("\\w*@gmail.com(.*)"));

        /*from chat GPT corrected version of  email validation is */
        System.out.println(str3.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.com$"));
    }
}
