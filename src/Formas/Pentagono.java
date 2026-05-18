package Formas;

public class Pentagono extends FormaGeo {

    private double lado;
    private double apotema;

    public Pentagono(double lado, double apotema) {
        this.lado = lado;
        this.apotema = apotema;
    }

    public double getArea(int casasDecimais) {

        return Math.round(getArea() *
                Math.pow(10, casasDecimais))
                / Math.pow(10, casasDecimais);
    }

    @Override
    public double getArea() {
        return (getPerimetro() * apotema) / 2;
    }

    @Override
    public double getPerimetro() {
        return lado * 5;
    }
}
