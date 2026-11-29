package br.edu.unespar.hotel.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.edu.unespar.hotel.model.Disponibilidade;
import br.edu.unespar.hotel.model.PrecoCalculado;
import br.edu.unespar.hotel.model.Quarto;
import br.edu.unespar.hotel.model.Tipo;
import br.edu.unespar.hotel.model.TipoTarifa;
import br.edu.unespar.hotel.service.QuartoService;
import br.edu.unespar.hotel.strategy.EstrategiaPreco;
import br.edu.unespar.hotel.strategy.PrecoNormal;
import br.edu.unespar.hotel.strategy.PrecoPromocional;

@RestController
@RequestMapping("/quartos")
public class QuartoController {

    private final QuartoService service;

    public QuartoController(QuartoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Quarto> listar() {
        return service.listar();
    }

    @GetMapping("/tipo")
    public List<Quarto> buscarPorTipo(@RequestParam Tipo tipo) {
        return service.buscarPorTipo(tipo);
    }

    @GetMapping("/disponiveis")
    public List<Quarto> buscarDisponiveis() {
        return service.buscarDisponiveis();
    }

    @GetMapping("/consulta")
    public List<Quarto> consultar(@RequestParam(required = false) Tipo tipo,
            @RequestParam(required = false) Double valorMaximo,
            @RequestParam(required = false) Disponibilidade disponibilidade) {
        return service.consultar(tipo, valorMaximo, disponibilidade);
    }

    @GetMapping("/{id}/preco")
    public ResponseEntity<PrecoCalculado> calcularPreco(@PathVariable Long id,
            @RequestParam int dias, @RequestParam TipoTarifa tipoTarifa) {
        Quarto quarto = service.buscarPorId(id);
        if (quarto == null) {
            return ResponseEntity.notFound().build();
        }
        if (dias <= 0) {
            return ResponseEntity.badRequest().build();
        }

        EstrategiaPreco estrategia = tipoTarifa == TipoTarifa.PROMOCIONAL
                ? new PrecoPromocional() : new PrecoNormal();
        double valorTotal = estrategia.calcular(quarto.getValorDiaria(), dias);
        PrecoCalculado resultado = new PrecoCalculado(id, dias, tipoTarifa, valorTotal);
        return ResponseEntity.ok(resultado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Quarto> buscar(@PathVariable Long id) {
        Quarto quarto = service.buscarPorId(id);
        return quarto == null ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(quarto);
    }

    @PostMapping
    public ResponseEntity<Quarto> adicionar(@RequestBody Quarto quarto) {
        if (!dadosValidos(quarto)) {
            return ResponseEntity.badRequest().build();
        }

        Quarto novoQuarto = service.adicionar(quarto);
        URI localizacao = URI.create("/quartos/" + novoQuarto.getId());
        return ResponseEntity.created(localizacao).body(novoQuarto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Quarto> atualizar(@PathVariable Long id,
            @RequestBody Quarto quarto) {
        if (!dadosValidos(quarto)) {
            return ResponseEntity.badRequest().build();
        }

        Quarto quartoAtualizado = service.atualizar(id, quarto);
        return quartoAtualizado == null ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(quartoAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        return service.remover(id) ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    private boolean dadosValidos(Quarto quarto) {
        return quarto != null && quarto.getNumero() > 0
                && quarto.getValorDiaria() > 0 && quarto.getTipo() != null
                && quarto.getDisponibilidade() != null;
    }
}
