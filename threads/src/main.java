import atividade.helloMaster;
import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        helloMaster hm = new helloMaster();
        System.out.print("Informe um número inteiro: ");
        int numero = ler.nextInt();
        hm.letsGetHellos(numero);
    }

}
