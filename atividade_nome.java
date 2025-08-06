
import java.util.Scanner;

public class atividade_nome {
    public static void main(String[] args) {
        
        Scanner sc= new Scanner(System.in);

        System.out.println("Digite o seu nome:");
        String nome=sc.next();
        System.out.println("Digite seu sobrenome:");
        String sobrenome=sc.next();

        System.err.println("O seu nome é " + nome +" A " + sobrenome);

        sc.close();
    }
}
