package model;

import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {
    private List<Produto> produtos = new ArrayList<>();
    private int contadorId = 1;

    public void criar(Produto produto) {
        if (produto.getId() == 0) {
            throw new IllegalArgumentException("Produto deve ter id definido ao criar");
        }
        produtos.add(produto);
    }

    public void criarComIdAuto(Produto produto) {
        if (produto instanceof ProdutoEletronico) {
            ProdutoEletronico e = (ProdutoEletronico) produto;
            produtos.add(new ProdutoEletronico(contadorId++, e.getNome(), e.getPreco(), e.getGarantiaMeses()));
        } else if (produto instanceof ProdutoAlimenticio) {
            ProdutoAlimenticio a = (ProdutoAlimenticio) produto;
            produtos.add(new ProdutoAlimenticio(contadorId++, a.getNome(), a.getPreco(), a.getDataValidade()));
        } else {
            throw new IllegalArgumentException("Tipo de produto desconhecido");
        }
    }

    public List<Produto> listar() {
        return produtos;
    }

    public Produto buscarPorId(int id) {
        for (Produto p : produtos) {
            if (p.getId() == id)
                return p;
        }
        return null;
    }

    public boolean atualizar(Produto produtoAtualizado) {
        Produto existente = buscarPorId(produtoAtualizado.getId());
        if (existente == null) return false;

        if (existente.getClass() != produtoAtualizado.getClass()) {
            produtos.remove(existente);
            produtos.add(produtoAtualizado);
        } else {

            existente.setNome(produtoAtualizado.getNome());
            existente.setPreco(produtoAtualizado.getPreco());
            if (existente instanceof ProdutoEletronico && produtoAtualizado instanceof ProdutoEletronico) {
                ((ProdutoEletronico) existente).setGarantiaMeses(((ProdutoEletronico) produtoAtualizado).getGarantiaMeses());
            } else if (existente instanceof ProdutoAlimenticio && produtoAtualizado instanceof ProdutoAlimenticio) {
                ((ProdutoAlimenticio) existente).setDataValidade(((ProdutoAlimenticio) produtoAtualizado).getDataValidade());
            }
        }
        return true;
    }

    public boolean deletar(int id) {
        Produto p = buscarPorId(id);
        if (p != null) {
            produtos.remove(p);
            return true;
        }
        return false;
    }
}

