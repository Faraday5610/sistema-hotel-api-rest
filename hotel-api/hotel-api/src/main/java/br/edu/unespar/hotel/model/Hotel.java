package br.edu.unespar.hotel.model;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Hotel {

    private final List<Quarto> quartos;
    private final List<Reserva> reservas;

    public Hotel() {
        quartos = new ArrayList<>();
        reservas = new ArrayList<>();
    }

    public List<Quarto> getQuartos() {
        return quartos;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public void adicionarQuarto(int numero, double valorDiaria, Tipo tipo,
            Disponibilidade disponibilidade) {
        quartos.add(new Quarto(numero, valorDiaria, tipo, disponibilidade));
    }

    public void adicionarQuarto(Quarto quarto) {
        quartos.add(quarto);
    }

    // Método de filtro existente no projeto desenvolvido em sala.
    public List<Quarto> filtrar(Predicate<Quarto> criterio) {
        return quartos.stream().filter(criterio).toList();
    }
}
