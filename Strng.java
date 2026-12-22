public class Strng{
    public static void main(String as[]){
        StringBuilder sb = new StringBuilder("Java");

        sb.append(" Programming");
        sb.insert(4, " Language");

        System.out.println(sb);
    }
}