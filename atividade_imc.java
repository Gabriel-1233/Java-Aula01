
import java.util.Scanner;

public class atividade_imc {
    public static void main(String[] args) {
        Scanner sc= new  Scanner(System.in);

        System.out.println("Digite o seu peso:");
        double p=sc.nextDouble();
        System.out.println("Digite sua altura:");
        double a=sc.nextDouble();
        
        double imc= p/(a*a);
        System.err.println("O seu peso ideal é de: " + imc );
        
        sc.close();
    }
}
