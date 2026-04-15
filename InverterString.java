import java.util.Stack;

public class InverterString {

    public static String inverter(String texto) {

        Stack<Character> pilha = new Stack<>();

        // Empilha todos os caracteres da string
        for (char c : texto.toCharArray()) {
            pilha.push(c);
        }

        String invertida = "";

        // Desempilha (ordem invertida) formando a nova string
        while (!pilha.isEmpty()) {
            invertida += pilha.pop();
        }

        return invertida;
    }
}