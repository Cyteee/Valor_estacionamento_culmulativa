import java.util.Locale;
import java.util.Scanner;

void main() {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    double totalPagar;
    totalPagar = 15.0;

    System.out.println("Digite o numero de horas que voce ficou no estacionamento: ");
    int horas = sc.nextInt();

    if (horas > 3){
        totalPagar += (horas - 3) * 5.0;
    }

    System.out.printf("O total de horas a pagar e R$%.2f%n", totalPagar);

    sc.close();
}