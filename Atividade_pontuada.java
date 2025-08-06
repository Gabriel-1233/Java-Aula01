
import java.util.Scanner;

public class Atividade_pontuada {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        //código
        //input, apresentar no terminal
        System.out.println("Digite N1:");
        Integer n1=sc.nextInt();
        System.out.println("Digite N2:");
        Integer n2=sc.nextInt();
        System.out.println("Digite N3:");
        Integer n3=sc.nextInt();


        //operações
        Integer soma=n1+n2;
        Integer subtracao= n1-n2;
        Integer multiplicacao= n1*n2;
        Integer divisao= n1/n2;
        Integer media1 =n1+n2/2;
        Integer media2= n1+n2+n3/3;

        System.out.println("O resultado da soma é: " + soma);
        System.out.println("O resultado da subitração é: " + subtracao);
        System.out.println("O resultado da multiplicação é: " + multiplicacao);
        System.out.println("O resultado da divisão é: " + divisao);
        System.out.println("O resultado da média 1 é de: " + media1);
        System.out.println("O resultado da média 2 é de: " + media2);
        sc.close();
    }
}
