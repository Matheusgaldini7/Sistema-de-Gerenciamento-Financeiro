package model;

import java.time.LocalDate;

public abstract class Lancamento {

    private int id;
    private String descricao;
    private double valor;
    private LocalDate data;
    private Categoria categoria;

    public Lancamento(String descricao, double valor, LocalDate data, Categoria categoria) {
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }

    // ID setado pelo repository
    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
    public String getDescricao() {
        return descricao;
    }
    public double getValor() {
        return valor;
    }
    public LocalDate getData() {
        return data;
    }
    public Categoria getCategoria() {
        return categoria;
    }

    public abstract double calcularImpacto();
}
