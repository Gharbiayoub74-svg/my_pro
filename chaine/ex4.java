import java.util.Scanner;

public class ex4 {
    public static void main(String[] args){
        int i;
        Scanner sc=new Scanner(System.in);
        System.out.println("donner une mot :");
        String ch=sc.nextLine();
        String ch1="";
        for(i=0 ; i<ch.length();i++){
            int x=(int)(ch.charAt(i)+3);
            if((x>112||x>90) ){
                x=x-26;

            }
            ch1=ch1+(char)x;

        }
        System.out.println(ch1);
    }
}
