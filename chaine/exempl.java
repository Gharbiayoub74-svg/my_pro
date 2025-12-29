import java.util.Scanner;
public class exempl {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String a="bonjour" ,b="TI12";
        System.out.println(a);
        System.out.println(a.toUpperCase());
        System.out.println(a+" "+b);
        int c= a.length();
        if(a.equals(b)){
            System.out.println("a et b sont egales");
        }
        else{
            System.out.println("a et b sont differents");
        }
    }
}