package br.techgeo.Cilindro;

import br.techgeo.Ponto.Ponto;

public class Cilindro {
    private double raio;
    private double altura;
    private Ponto ponto;

    public Cilindro(double altura, double raio, Ponto ponto) {
        this.altura = altura;
        this.raio = raio;
        this.ponto = ponto;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public Ponto getPonto() {
        return ponto;
    }

    public void setPonto(Ponto ponto) {
        this.ponto = ponto;
    }
    public double calcularVolume(){
        double volume;
        volume=Math.PI*Math.pow(raio,2)*altura;
        return volume;
    }
    public double calcularArea(){
        double area;
        area= 2*Math.PI*raio*(raio+altura);
        return area;
    }

    @Override
    public String toString() {
        return "raio: "+raio+"\n"+
                "volume: "+calcularVolume()+"\n"+
                "area: "+calcularArea()+"\n"+
                "ponto: "+ponto.toString();
    }
}
