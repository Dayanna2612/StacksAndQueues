public class Pila {
    private int[] pila;
    private int tope;
    private int max;

    
    public Pila(int tamaño) {
        max = tamaño;
        pila = new int[max];
        tope = -1;
    }

    
    public void push(int valor) {
        if (tope == max - 1) {
            System.out.println("La pila está llena.");
        } else {
            pila[++tope] = valor;
            System.out.println("Se agregó: " + valor);
        }
    }

    
    public int pop() {
        if (tope == -1) {
            System.out.println("La pila está vacía.");
            return -1;
        } else {
            int valor = pila[tope--];
            System.out.println("Se eliminó: " + valor);
            return valor;
        }
    }

    
    public void pintarPila() {
        System.out.println("Contenido de la pila:");
        for (int i = tope; i >= 0; i--) {
            System.out.println("| " + pila[i] + " |");
        }
        System.out.println("-----");
    }

    
    public static void main(String[] args) {
        Pila miPila = new Pila(5);

        for (int i = 1; i <= 5; i++) {
            miPila.push(i);
        }

        miPila.pintarPila();
        miPila.pop();
        miPila.pintarPila();
    }
}
