package Formas;

public class Triangulo extends FormaGeo {

    private double base;
    private double altura;
    private double lado1;
    private double lado2;
    private double lado3;

    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;

        this.lado1 = base;
        this.lado2 = base;
        this.lado3 = base;
    }

    public Triangulo(double lado1, double lado2,
                     double lado3, double altura) {

        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
        this.base = lado1;
        this.altura = altura;
    }

    public double getArea(double multiplicador) {
        return getArea() * multiplicador;
    }

    @Override
    public double getArea() {
        return (base * altura) / 2;
    }

    @Override
    public double getPerimetro() {
        return lado1 + lado2 + lado3;
    }
}
