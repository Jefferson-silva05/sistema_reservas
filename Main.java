import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner Scan = new Scanner(System.in);
        ReservaService service = new ReservaService();

        int opc;
        do {
            System.out.println(">>> RESERVAS <<<");
            System.out.println("""
                [ 1 ] Criar Reserva
                [ 2 ] Listas Reservas
                [ 3 ] Consultar Reservas
                [ 4 ] Alterar Duração
                [ 5 ] Cancelar Reserva
                [ 6 ] Sair""");

            System.out.print("Sua Opção: ");
            opc = Scan.nextInt();
            Scan.nextLine(); // odeio essa linguagem pqp
            switch (opc) {
                case 1:
                    System.out.print("Seu nome: ");
                    String nome = Scan.nextLine();

                    System.out.print("Qual a sala: ");
                    int sala = Scan.nextInt();

                    System.out.print("Duração da reserva: ");
                    int tempo = Scan.nextInt();

                    service.criarReserva(nome, sala, tempo);
                    break;
                case 2:
                    System.out.println(">> LISTAGEM DE RESEVAS CRIADAS <<");
                    service.listarReservas();
                    break;
                case 3:
                    System.out.print(">> CONSULTA DE RESERVAS <<");
                    System.out.print("Digite o N° da sala: ");
                    int n_sala = Scan.nextInt();
                    if (n_sala < 0) {
                        System.out.print("N° da sala não pode ser negativo");
                        break;
                    }
                    service.consultarReserva(n_sala);
                    break;
                default:
                    break;
            }
                
        } while (opc != 6);
        // System.out.println("FIM!");
    }

        
        /*try {
            Reserva reserva1 = new Reserva("jefferson", 1, 45);

            reserva1.Info();
            if (reserva1.MudarEstado()) {
                System.out.println("estado da reserva cancelada");
            } else {
                System.out.println("estado da reserva cancelada não permite alteração");
            }
        } catch (IllegalArgumentException erro) {
            System.out.println(erro.getMessage());
        }
        try {
            Reserva reserva2 = new Reserva("livinha do grau", 2, 80);
        
            System.out.println("===============");
            reserva2.Info();
            if (reserva2.MudarEstado()) {
                System.out.println("estado da reserva cancelada");
            } else {
                System.out.println("estado da reserva cancelada não permite alteração");
            }
            reserva2.ValidarTempo(35);
        } catch (IllegalArgumentException erro) {
            System.out.println(erro.getMessage());
        }*/
}