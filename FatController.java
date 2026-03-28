package tarefacolevatirec;

import java.util.Stack;

public class FatController {

    public long fatorial(int valor) {
        Stack<Integer> pilha = new Stack<>();
        long resultado = 1;

        for (int i = valor; i > 0; i--) {
            pilha.push(i);
        }

        while (!pilha.isEmpty()) {
            resultado = resultado * pilha.pop();
        }

        return resultado;
    }
}