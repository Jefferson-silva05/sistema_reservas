
public class Reserva {
    private String nome;
    private int sala;
    private int tempo;
    private String estado;

    public Reserva(String nome, int sala, int tempo) {
        ValidarTexto(nome);
        this.nome = nome;
        this.estado = "ativa";

        ValidarTempo(tempo);
        if (sala < 0) {
            throw new IllegalArgumentException("Erro! informe um numero de sala aceitavel");
        }
        this.sala = sala;
        this.tempo = tempo;
        
    }

    public void ValidarTexto(String txt) {
        if (txt == null || txt.isBlank()) {
            throw new IllegalArgumentException("ERRO! campo não pode ser nulo");
        }
    }

    public void ValidarTempo(int tempo) {
        if (this.estado.equals("ativa")) {
            if (tempo < 30 || tempo > 180) {
                throw new IllegalArgumentException("Erro! tempo fora dos padrões aceitaveis");
            }

            this.tempo = tempo;
        } else {
            throw new IllegalArgumentException("Erro! não é possivel mudar a duração com reserva cancelada");
        }
    }

    public boolean MudarEstado() { //MUDAR ESTADO DA SALA
        if (this.estado == "ativa") {
            this.estado = "cancelada";
            return true;
        }
        return false;
    }

    public void Info() {
        System.out.println("Aluno: " + this.nome);
        System.out.println("Sala: " + this.sala + " | Tempo: " + this.tempo + "min");
        System.out.println("estado: " + this.estado);
    }

    public String getNome() {
        return this.nome;
    }

    public int getSala() {
        return this.sala;
    }
}