public class Stfns{
    public static void main(String as[]){
        String s="Hello World";
        System.out.println("Length = "+s.length());
        System.out.println("Char at 4 = "+s.charAt(4));
        System.out.println("Uppercase = "+s.toUpperCase());
        System.out.println("Lowercase = "+s.toLowerCase());
        System.out.println("Contains 'Hell' = "+s.contains("Hell"));
        System.out.println("Substring from 0 to 6 = "+s.substring(0,6));
        System.out.println("Replace hello with hai= "+s.replace("Hello","Hai"));
    }
}