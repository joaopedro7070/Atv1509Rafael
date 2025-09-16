import java.util.LinkedList;

public class ListaProdutos {
    public static void main(String[] args) {
        LinkedList<Produto> lista = new LinkedList<>();
        Produto p1 = new Produto("Notebook", 3500.00);
        Produto p2 = new Produto("Smartphone", 2000.00);
        Produto p3 = new Produto("Tablet", 1500.00);

        lista.addFirst(p1);
        lista.addLast(p2);
        lista.add(1, p3);

        System.out.println("Lista de Produtos:");
        for (Produto p : lista) {
            System.out.println(p);
        }

        Produto removido = lista.remove(1);
        System.out.println("Produto removido da lista: " + removido);

        System.out.println("Lista após a remoção:");
        for (Produto p : lista) {
            System.out.println(p);
        }

        Produto p4 = new Produto("Monitor", 1200.00);
        Produto p5 = new Produto("Teclado", 300.00);

        lista.addFirst(p4);
        lista.addLast(p5);

        System.out.println("Lista após adicionar um produto no início e um no final:");
        for (Produto p : lista) {
            System.out.println(p);
        }
    }
}
