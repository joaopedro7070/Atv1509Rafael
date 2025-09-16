import java.util.Stack;

public class PilhaLinguagens {
    public static void main(String[] args) {
        Stack<String> pilha = new Stack<>();
        pilha.push("Java");
        pilha.push("Python");
        pilha.push("C++");

        System.out.println("Conteúdo da pilha:");
        System.out.println(pilha);

        String topo = pilha.pop();
        System.out.println("Elemento removido do topo: " + topo);
        System.out.println("Pilha após a remoção:");
        System.out.println(pilha);

        pilha.push("JavaScript");
        pilha.push("C#");
        System.out.println("Pilha após adicionar mais duas linguagens:");
        System.out.println(pilha);
    }
}
