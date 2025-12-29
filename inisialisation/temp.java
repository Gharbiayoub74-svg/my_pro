import java.util.Scanner;
public class temp {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        double k,s;
        System.out.println("donner temperature");
        k=sc.nextDouble();
        s=k+273.15;
        System.out.println(s);
    }
}

