import java.util.LinkedList;
import java.util.Queue;

public class FilaAlunos {
    public static void main(String[] args) {
        Queue<String> fila = new LinkedList<>();

        fila.add("Gabigol");
        fila.add("Kaio Jorge");
        fila.add("Matheus Pereira");

        System.out.println("Conteúdo da fila:");
        System.out.println(fila);

        String primeiro = fila.poll();
        System.out.println("Aluno removido da fila: " + primeiro);

        System.out.println("Fila após a remoção:");
        System.out.println(fila);

        fila.add("Daniela");
        fila.add("Eduardo");

        System.out.println("Fila após adicionar mais dois alunos:");
        System.out.println(fila);
    }
}
