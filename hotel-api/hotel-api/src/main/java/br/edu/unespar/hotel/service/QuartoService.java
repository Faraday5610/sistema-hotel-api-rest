package br.edu.unespar.hotel.service;

import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Service;

import br.edu.unespar.hotel.model.Disponibilidade;
import br.edu.unespar.hotel.model.Hotel;
import br.edu.unespar.hotel.model.Quarto;
import br.edu.unespar.hotel.model.Tipo;

@Service
public class QuartoService {

    private final Hotel hotel = new Hotel();
    private long proximoId = 1;

    public QuartoService() {
        adicionarDadosIniciais(101, 180.0, Tipo.SIMPLES, Disponibilidade.DISPONIVEL);
        adicionarDadosIniciais(105, 110.0, Tipo.DUPLO, Disponibilidade.OCUPADO);
        adicionarDadosIniciais(103, 500.0, Tipo.COBERTURA, Disponibilidade.DISPONIVEL);
        adicionarDadosIniciais(104, 280.0, Tipo.SUITE, Disponibilidade.DISPONIVEL);
        adicionarDadosIniciais(102, 250.0, Tipo.SIMPLES, Disponibilidade.MANUTENCAO);
    }

    public List<Quarto> listar() {
        return hotel.getQuartos();
    }

    public Quarto buscarPorId(Long id) {
        return hotel.getQuartos().stream()
                .filter(quarto -> quarto.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Quarto adicionar(Quarto quarto) {
        quarto.setId(proximoId++);
        hotel.adicionarQuarto(quarto);
        return quarto;
    }

    public Quarto atualizar(Long id, Quarto novosDados) {
        Quarto quarto = buscarPorId(id);
        if (quarto == null) {
            return null;
        }

        quarto.setNumero(novosDados.getNumero());
        quarto.setValorDiaria(novosDados.getValorDiaria());
        quarto.setTipo(novosDados.getTipo());
        quarto.setDisponibilidade(novosDados.getDisponibilidade());
        return quarto;
    }

    public boolean remover(Long id) {
        return hotel.getQuartos().removeIf(quarto -> quarto.getId().equals(id));
    }

    public List<Quarto> buscarPorTipo(Tipo tipo) {
        return hotel.filtrar(quarto -> quarto.getTipo() == tipo);
    }

    public List<Quarto> buscarDisponiveis() {
        return hotel.filtrar(quarto -> quarto.getDisponibilidade() == Disponibilidade.DISPONIVEL);
    }

    // Cada filtro recebido é acrescentado ao Predicate antes da consulta.
    public List<Quarto> consultar(Tipo tipo, Double valorMaximo,
            Disponibilidade disponibilidade) {
        Predicate<Quarto> criterio = quarto -> true;

        if (tipo != null) {
            criterio = criterio.and(quarto -> quarto.getTipo() == tipo);
        }
        if (valorMaximo != null) {
            criterio = criterio.and(quarto -> quarto.getValorDiaria() <= valorMaximo);
        }
        if (disponibilidade != null) {
            criterio = criterio.and(quarto -> quarto.getDisponibilidade() == disponibilidade);
        }

        return hotel.filtrar(criterio);
    }

    private void adicionarDadosIniciais(int numero, double valorDiaria,
            Tipo tipo, Disponibilidade disponibilidade) {
        Quarto quarto = new Quarto(numero, valorDiaria, tipo, disponibilidade);
        quarto.setId(proximoId++);
        hotel.adicionarQuarto(quarto);
    }
}
