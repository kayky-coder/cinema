import java.util.InputMismatchException;
import java.util.Scanner;

public class Main  {
    public static void main(String[] args) throws Exception {
        
    Sala sala = new Sala(4, 6);   
     Scanner scanner = new Scanner(System.in);

    
 while (true) {
        System.out.println("Escolha uma opção:");
        System.out.println("1 - Reservar assento");
        System.out.println("2 - Cancelar reserva");
        System.out.println("3 - Mostrar sala");
        System.out.println("4 - Sair");

        int opcao;
        try {
            opcao = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Opção inválida");
            scanner.nextLine(); 
            continue;
        }

        switch (opcao) {
            case 1:
                System.out.print("Digite a fileira: ");
                int fileiraReserva = lerInteiro(scanner);
                System.out.print("Digite a coluna: ");
                int colunaReserva = lerInteiro(scanner);
                sala.reservar(fileiraReserva, colunaReserva);
                break;
            case 2:
                System.out.print("Digite a fileira: ");
                int fileiraCancelamento = lerInteiro(scanner);
                System.out.print("Digite a coluna: ");
                int colunaCancelamento = lerInteiro(scanner);
                sala.cancelar(fileiraCancelamento, colunaCancelamento);
                break;
            case 3:
                sala.mostrarSala();
                break;
            case 4:
                System.out.println("Saindo...");
                scanner.close();
                return;
            default:
                System.out.println("Opção inválida");
        }
        }
    } 
    
    public static int lerInteiro(Scanner scanner) {
        while (true) {
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, digite um número inteiro.");
                scanner.nextLine(); 
            }
        }
    

}
}
