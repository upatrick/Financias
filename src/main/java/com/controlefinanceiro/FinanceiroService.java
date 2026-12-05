package com.controlefinanceiro;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FinanceiroService {
    private final LancamentoRepository repository = new LancamentoRepository();

    public Lancamento adicionar(String descricao, BigDecimal valor, Tipo tipo) {
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("Descrição obrigatória.");
        }
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor deve ser positivo.");
        }

        Lancamento lancamento = new Lancamento(
                repository.proximoId(), descricao, valor, tipo, LocalDate.now()
        );
        repository.salvar(lancamento);
        return lancamento;
    }

    public List<Lancamento> listar() {
        return repository.listar();
    }

    public boolean excluir(long id) {
        return repository.excluir(id);
    }

    public BigDecimal totalPorTipo(Tipo tipo) {
        BigDecimal total = BigDecimal.ZERO;
        for (Lancamento item : repository.listar()) {
            if (item.getTipo() == tipo) {
                total = total.add(item.getValor());
            }
        }
        return total;
    }

    public BigDecimal calcularSaldo() {
        return totalPorTipo(Tipo.RECEITA).subtract(totalPorTipo(Tipo.DESPESA));
    }
}
