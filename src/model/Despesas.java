package model;

import java.time.LocalDate;

public class Despesas extends Lancamento {

    public Despesas(String descricao, double valor, LocalDate data, Categoria categoria) {
        super(descricao, valor, data, categoria);
    }

    @Override
    public double calcularImpacto() {
        return -getValor();
    }
}
