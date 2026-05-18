package Formas;

import java.util.ArrayList;

public class Main {

    public static void mostrarFormas(
            ArrayList<FormaGeo> formas) {

        for (FormaGeo forma : formas) {

            System.out.println("Área: " + forma.getArea());
            System.out.println("Perímetro: "
                    + forma.getPerimetro());

            System.out.println("------------------");
        }
    }

    public static void mostrarCircunferencias(
            ArrayList<Circunferencia> circunferencias) {

        for (Circunferencia c : circunferencias) {

            System.out.println("Raio: " + c.getRaio());
            System.out.println("Diâmetro: "
                    + c.getDiametro());

            System.out.println("------------------");
        }
    }

    public static void main(String[] args) {

        Triangulo triangulo =
                new Triangulo(10, 5);

        Retangulo retangulo =
                new Retangulo(8, 4);

        Circunferencia circunferencia =
                new Circunferencia(7);

        Pentagono pentagono =
                new Pentagono(6, 4);

        ArrayList<FormaGeo> formas =
                new ArrayList<>();

        formas.add(triangulo);
        formas.add(retangulo);
        formas.add(circunferencia);
        formas.add(pentagono);

        mostrarFormas(formas);

        ArrayList<Circunferencia> circunferencias =
                new ArrayList<>();

        circunferencias.add(circunferencia);

        mostrarCircunferencias(circunferencias);
        
        System.out.println(
                triangulo.getArea(2));

        System.out.println(
                retangulo.getArea(true));

        System.out.println(
                circunferencia.getPerimetro(2));

        System.out.println(
                pentagono.getArea(2));
    }
}
