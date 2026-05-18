package Formas;

public class Circunferencia extends FormaGeo {

    private double raio;

    public Circunferencia(double raio) {
        this.raio = raio;
    }

    public double getPerimetro(double fator) {
        return getPerimetro() * fator;
    }

    @Override
    public double getArea() {
        return Math.PI * raio * raio;
    }

    @Override
    public double getPerimetro() {
        return 2 * Math.PI * raio;
    }

    public double getRaio() {
        return raio;
    }

    public double getDiametro() {
        return raio * 2;
    }
}