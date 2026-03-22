class Regularexpressions1
{
    public static void main(String []args)
    {
        String str1="J";
        System.out.println(str1.matches("."));
        
        String str2="a";//b,c
        System.out.println(str2.matches("[abc]"));

        String str3="p"; //true for aplhabets other than abc
        System.out.println(str3.matches("[^abc]"));
        
        String str4="7";
        System.out.println(str4.matches("[a-zA-Z0-9]"));

        String str5="a"; // a|b = OR, any one of them
        System.out.println(str5.matches("a|b"));

        String str6="B";// any alphabet both cases and any single digits
        System.out.println(str6.matches("\\w"));

        String str7="7";// any Single digit
        System.out.println(str7.matches("\\d"));

        String str8="*";// any Special characters other than alphanumeric
        System.out.println(str8.matches("\\D"));

    }
}