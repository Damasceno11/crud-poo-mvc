package controller;

import model.Produto;
import model.ProdutoAlimenticio;
import model.ProdutoDAO;
import model.ProdutoEletronico;
import view.ProdutoView;

public class ProdutoController {
    private ProdutoDAO model;
    private ProdutoView view;

    public ProdutoController(ProdutoDAO model, ProdutoView view) {
        this.model = model;
        this.view = view;
    }

    public void executar() {
        int opcao;
        do {
            opcao = view.menu();
            switch (opcao) {
                case 1:
                    ProdutoEletronico e = view.criarProdutoEletronico();
                    model.criarComIdAuto(e);
                    view.mostrarMensagem("Produto eletrônico criado!");
                    break;
                case 2:
                    ProdutoAlimenticio a = view.criarProdutoAlimenticio();
                    model.criarComIdAuto(a);
                    view.mostrarMensagem("Produto alimentício criado!");
                    break;
                case 3:
                    view.mostrarProdutos(model.listar());
                    break;
                case 4:
                    int idAtualizar = view.lerId();
                    Produto p = model.buscarPorId(idAtualizar);
                    if (p == null) {
                        view.mostrarMensagem("Produto não encontrado.");
                        break;
                    }
                    if (p instanceof ProdutoEletronico) {
                        ProdutoEletronico novoE = view.lerProdutoEletronicoExistente(idAtualizar);
                        model.atualizar(novoE);
                        view.mostrarMensagem("Produto eletrônico atualizado!");
                    } else if (p instanceof ProdutoAlimenticio) {
                        ProdutoAlimenticio novoA = view.lerProdutoAlimenticioExistente(idAtualizar);
                        model.atualizar(novoA);
                        view.mostrarMensagem("Produto alimentício atualizado!");
                    }
                    break;
                case 5:
                    int idDeletar = view.lerId();
                    boolean removido = model.deletar(idDeletar);
                    if (removido)
                        view.mostrarMensagem("Produto removido com sucesso.");
                    else
                        view.mostrarMensagem("Produto não encontrado.");
                    break;
                case 0:
                    view.mostrarMensagem("Saindo...");
                    break;
                default:
                    view.mostrarMensagem("Opção inválida!");
            }
        } while (opcao != 0);
    }
}
