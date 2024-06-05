package it.uniba.application_package;

public class Movimento {
    private Tavoliere.Coordinate coordIniziali;
    private Tavoliere.Coordinate coordFinali;
    private TipoMossa tipoMossa;

    public Movimento(TipoMossa tipoMossa, Tavoliere.Coordinate coordIniziali, Tavoliere.Coordinate coordFinali) {
        this.tipoMossa = tipoMossa;
        this.coordIniziali = coordIniziali;
        this.coordFinali = coordFinali;
    }

    public Tavoliere.Coordinate getCoordIniziali() {
        return coordIniziali;
    }

    public Tavoliere.Coordinate getCoordFinali() {
        return coordFinali;
    }

    public TipoMossa getTipoMossa() {
        return tipoMossa;
    }
}
