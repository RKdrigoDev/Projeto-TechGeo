package br.techgeo.Main;

import br.techgeo.Cilindro.Cilindro;
import br.techgeo.Circulo.Circulo;
import br.techgeo.Ponto.Ponto;

public class Main {
    public static void main(String[] args) {
        Ponto ponto;
        //cilindro
        ponto=new Ponto(2,3);
        Cilindro cilindro=new Cilindro(2,8,ponto);
        System.out.println("area= "+cilindro.calcularArea());
        System.out.println("volume= "+cilindro.calcularVolume());
        //circulo
        ponto=new Ponto(-4,7);
        Circulo circulo = new Circulo(10,ponto);
        System.out.println("area="+circulo.calcularArea());
    }
}
