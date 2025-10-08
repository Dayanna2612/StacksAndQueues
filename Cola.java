public class Cola {
    private int[] cola;
    private int frente;
    private int fin;
    private int max;

    
    public Cola(int tamaño) {
        max = tamaño;
        cola = new int[max];
        frente = -1;
        fin = -1;
    }

    
    public void encolar(int valor) {
        if (fin == max - 1) {
            System.out.println("La cola está llena.");
        } else {
            if (frente == -1) frente = 0;
            cola[++fin] = valor;
            System.out.println("Se encoló: " + valor);
        }
    }

    
    public int desencolar() {
        if (frente == -1 || frente > fin) {
            System.out.println("La cola está vacía.");
            return -1;
        } else {
            int valor = cola[frente++];
            System.out.println("Se desencoló: " + valor);
            return valor;
        }
    }

    
    public void pintarCola() {
        if (frente == -1 || frente > fin) {
            System.out.println("La cola está vacía.");
        } else {
            System.out.print("Cola: ");
            for (int i = frente; i <= fin; i++) {
                System.out.print(cola[i] + " ");
            }
            System.out.println();
        }
    }

    
    public static void main(String[] args) {
        Cola miCola = new Cola(5);

        for (int i = 1; i <= 5; i++) {
            miCola.encolar(i);
        }

        miCola.pintarCola();
        miCola.desencolar();
        miCola.pintarCola();
    }
}
