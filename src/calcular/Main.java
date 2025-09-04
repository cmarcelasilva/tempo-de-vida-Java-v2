package calcular;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println (" Cálculo do tempo de vida do fumante ");
        System.out.println("\n Quantos cigarros voce fuma por dia? ");
        int cigarrosPorDia = scanner.nextInt();

        System.out.println ("\n Há quantos anos voce fuma? ");
        int tempoFumando = scanner.nextInt();

        // Calcular o total de cigarros fumados
        int totalCigarros = cigarrosPorDia * 365 * tempoFumando;

        // Calcular o tempo perdido em min (10 min por cigarro)
        int minutosPerdidos = totalCigarros * 10;

        // Converter min para dias (1 dia = 1440 min )
        int diasPerdidos = minutosPerdidos / 1440;


        System.out.println("\n --- Resultado do Cálculo --- ");

        System.out.println("Total de cigarros: " + String.format("%,d", totalCigarros).replace(',','.')+ " cigarros ");

        System.out.println("Tempo de vida perdido: "+ String.format("%,d", minutosPerdidos).replace(',','.') + " minutos ");

        System.out.println("Dias de vida perdidos: " + String.format("%d", diasPerdidos)+ " dias ");

        scanner.close();
    }
}
