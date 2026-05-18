package Formas;

public class Retangulo extends FormaGeo {

    private double largura;
    private double altura;

    public Retangulo(double largura, double altura) {
        this.largura = largura;
        this.altura = altura;
    }
    
    public double getArea(boolean dobrar) {

        if (dobrar) {
            return getArea() * 2;
        }

        return getArea();
    }

    @Override
    public double getArea() {
        return largura * altura;
    }

    @Override
    public double getPerimetro() {
        return 2 * (largura + altura);
    }
}