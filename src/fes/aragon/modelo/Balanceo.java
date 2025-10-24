package fes.aragon.modelo;

import java.util.Stack;

public class Balanceo {

    public boolean estaBalanceado(String codigo) {
        Stack<Character> pila = new Stack<>();

        for (int i = 0; i < codigo.length(); i++) {
            char c = codigo.charAt(i);

            if (c == '{' || c == '(' || c == '[') {
                pila.push(c);
            } else if (c == '}' || c == ')' || c == ']') {
                if (pila.isEmpty()) {
                    return false;
                }

                char tope = pila.pop();

                if ((c == '}' && tope != '{') ||
                        (c == ')' && tope != '(') ||
                        (c == ']' && tope != '[')) {
                    return false;
                }
            }
        }

        return pila.isEmpty();
    }
}
