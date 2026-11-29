package br.edu.unespar.hotel.model;

public class PrecoCalculado {

    private final Long quartoId;
    private final int dias;
    private final TipoTarifa tipoTarifa;
    private final double valorTotal;

    public PrecoCalculado(Long quartoId, int dias, TipoTarifa tipoTarifa,
            double valorTotal) {
        this.quartoId = quartoId;
        this.dias = dias;
        this.tipoTarifa = tipoTarifa;
        this.valorTotal = valorTotal;
    }

    public Long getQuartoId() {
        return quartoId;
    }

    public int getDias() {
        return dias;
    }

    public TipoTarifa getTipoTarifa() {
        return tipoTarifa;
    }

    public double getValorTotal() {
        return valorTotal;
    }
}
