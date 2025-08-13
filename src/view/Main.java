package view;

import controller.ProdutoController;
import model.ProdutoDAO;

public class Main {
    public static void main(String[] args) {
        ProdutoDAO model = new ProdutoDAO();
        ProdutoView view = new ProdutoView();
        ProdutoController controller = new ProdutoController(model, view);
        controller.executar();

    }
}