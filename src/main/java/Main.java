import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o ano: ");
        int ano = sc.nextInt();
        int resto = ano % 4;

        if(resto == 1){
            System.out.println("Não é ano bissexto ");
        } else if (resto == 0) {
            System.out.println("É ano bissexto");
        }
    }
}
