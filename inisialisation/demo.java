import java.util.Scanner;
public class demo{
    public static void main (String[]args){
        Scanner sc =new Scanner (System.in );
        int a,b,aux;
        System.out.println("donner a et b");
        a=sc.nextInt();
        b=sc.nextInt();
        if(a>b){
            aux=a;
            a=b;
            b=aux;
        }
        System.out.println("le nouvelle de a est"+a+"est nouvelle de b est "+b);
         

    }
}