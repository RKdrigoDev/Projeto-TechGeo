package br.techgeo.Circulo;
import br.techgeo.Ponto.Ponto;

public class Circulo {
    private double raio;
    private Ponto ponto;

    public Circulo(double raio, Ponto ponto) {
        this.raio = raio;
        this.ponto = ponto;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    public Ponto getPonto() {
        return ponto;
    }

    public void setPonto(Ponto ponto) {
        this.ponto = ponto;
    }
    public double calcularArea(){
        double area;
        area=Math.pow(raio,2)*Math.PI;
        return area;
    }

    public String toString() {
        return "raio: "+raio+"\n"+
                "area: "+calcularArea()+"\n"+
                "ponto: "+ponto.toString();

    }
}
