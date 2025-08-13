package model;

public class ProdutoEletronico extends Produto{
    private int garantiaMeses;

    public ProdutoEletronico(int id, String nome, double preco, int garantiaMeses) {
        super(id, nome, preco);
        this.garantiaMeses = garantiaMeses;
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public void mostrarDetalhes() {
        System.out.println(super.toString() + ", garantia " + garantiaMeses + " meses.");
    }
}
