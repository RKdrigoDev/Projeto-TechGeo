package br.techgeo.Ponto;

public class Ponto {
    private int coordenaday;
    private int coordenadaX;

    public Ponto(int coordenadaX, int coordenaday) {
        this.coordenadaX = coordenadaX;
        this.coordenaday = coordenaday;
    }


    public int getCoordenaday() {
        return coordenaday;
    }

    public void setCoordenaday(int coordenaday) {
        this.coordenaday = coordenaday;
    }

    public int getCoordenadaX() {
        return coordenadaX;
    }

    public void setCoordenadaX(int coordenadaX) {
        this.coordenadaX = coordenadaX;
    }
    public String toString(){
        return "coordenada ("+coordenadaX+", "+ coordenaday+") ";
    }




}
