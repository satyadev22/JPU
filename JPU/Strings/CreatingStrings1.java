
public class CreatingStrings
 {
    public static void main(String []args)
    {
        String str1="Java Program";
        System.out.println(str1);

       // String str2="Java";
       // System.out.println(str2);

        char c[]={'H','e','l','l','o'};
        //String str3 =new String(c);
        String str3= new String(c, 1,3);
        System.out.println(str3);

        byte b[]={65,66,67,68};
       // String str4=new String(b);
       String str4 =new String(b, 1,2);
        System.out.println(str4);

        String str5= "Java";
        String str2= "Java";
        System.out.println(str5==str2);

        String str6=new String ("Java;");
        System.out.println(str6==str2);
        
    }
}
