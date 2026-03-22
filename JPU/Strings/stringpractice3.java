class stringPractice3

{
    public static void main(String []args)
    {
        String str1=("Mr. Shahrukh Khan");
        System.out.println(str1.startsWith("Mr."));
        System.out.println(str1.startsWith("Shah",4));
        System.out.println(str1.endsWith("Khan"));
        System.out.println(str1.charAt(4)); /*M=0, r=1, .=2, (Space)=3, S=4, h=5, a=6, h=7, r=8,*/
        for(int i=0; i<str1.length();i++)
            System.out.print(str1.charAt(i));
            
        String str2="www.udemy.co.in";
        System.out.println(str2.indexOf("."));
        System.out.println(str2.indexOf(".",4));
        System.out.println(str2.indexOf("udemy")); /*chusava keshava 4th place lo "." unna kooda "U" ne count avthundhi*/
        System.out.println(str2.lastIndexOf("."));    
    }
}