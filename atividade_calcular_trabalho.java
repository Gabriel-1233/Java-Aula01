
import java.util.Scanner;

public class atividade_calcular_trabalho {
    public static void main(String[] args) {
        
        Scanner sc= new Scanner(System.in);

        System.out.println("Digite o nivel de força aplicada:");
        float f=sc.nextInt();
        System.out.println("Digite a distancia percorrida:");
        float d=sc.nextInt();

        float t=f*d;

        System.err.println("O trabalho resultado é de: " + t);

        sc.close();
    }
}
