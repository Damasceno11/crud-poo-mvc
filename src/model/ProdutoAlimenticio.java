package model;

import java.time.LocalDate;

public class ProdutoAlimenticio extends Produto{
    private LocalDate dataValidade;

    public ProdutoAlimenticio(int id, String nome, double preco, LocalDate dataValidade) {
        super(id, nome, preco);
        this.dataValidade = dataValidade;
    }

    public LocalDate getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(LocalDate dataValidade) {
        this.dataValidade = dataValidade;
    }


    @Override
    public void mostrarDetalhes() {
        System.out.println(super.toString() + ". Validade: " + dataValidade + ".");
    }
}
