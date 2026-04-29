package Aeropuerto;

public class Avioneta {
    private String matricula;

    public Avioneta(String matricula) {
        this.matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }

    @Override
    public String toString() {
        return matricula;
    }
}