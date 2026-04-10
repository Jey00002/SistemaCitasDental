package modelo;

public class Cita {

    private Paciente paciente;
    private String hora;

    public Cita(Paciente paciente, String hora) {
        this.paciente = paciente;
        this.hora = hora;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public String getHora() {
        return hora;
    }

    @Override
    public String toString() {
        return "Cita{hora='" + hora + "', paciente=" + paciente.getNombre() + "}";
    }
}
