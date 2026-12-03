import java.util.ArrayList;

public class ReservaService {
    private ArrayList<Reserva> reservas = new ArrayList<>();

    private boolean validArray() {
        if (reservas.isEmpty()) {
            System.out.println("Não existem reservas cadastradas.");
        }
    }

    public void criarReserva(String nome, int sala, int tempo) {
        try {
            Reserva reserva = new Reserva(nome, sala, tempo);
            reservas.add(reserva);
            System.out.println("-- Reserva criada com sucesso!");
        } catch (IllegalArgumentException erro) {
            System.out.println(erro.getMessage());
        }
    }

    public void listarReservas() {
        
        for (Reserva r: reservas) {
            System.out.printf("- Nome: %s | N° Sala: %d\n", r.getNome(), r.getSala());
        }
    }

    public void consultarReserva(int sala) {
        for 
    }
}