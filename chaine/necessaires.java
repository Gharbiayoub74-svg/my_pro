import java.util.StringTokenizer;
public class necessaires {

    public static void main(String[] args){
        String texte1="Bonjour les etudiants, bienvenue en java";
        StringTokenizer st1=new StringTokenizer(texte1);
        System.out.println("Decoupage du texte en mots:");
        while(st1.hasMoreTokens()){
            System.out.println(st1.nextToken());
        }
        System.out.println("Le texte principale est: "+texte1);
    }
}
