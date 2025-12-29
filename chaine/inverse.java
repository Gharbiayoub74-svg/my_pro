import java.util.Scanner;
public class inverse {
    public static void main(String[] args){
        Scanner s = new Scanner (System.in);
        System.out.println("donner un mot");
        String ch = s.nextLine();
        String ch2 = "";
        for(int i =0 ; i<ch.length() ; i++ ){
            ch2 = ch.charAt(i) + ch2;
        }
        System.out.println("le mot principal:"+ch);
        System.out.println("le mot inverse :"+ch2);
        if(ch.equals(ch2)){
            System.out.println("le mot est palindrom");
        }
        else{
            System.out.println("le mot n'est pas palindrom");
        }
    }
}
