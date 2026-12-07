import java.util.*;

class Proceso {
    String nombre;
    int rafaga;
    int llegada;
    int prioridad;
    int inicio;
    int fin;
    int espera;
    int retorno;
    boolean completado = false;

    public Proceso(String nombre, int rafaga, int llegada, int prioridad) {
        this.nombre = nombre;
        this.rafaga = rafaga;
        this.llegada = llegada;
        this.prioridad = prioridad;
    }
}

public class Prioridad {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número de procesos: ");
        int n = sc.nextInt();
        sc.nextLine();

        List<Proceso> procesos = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.println("\nProceso " + (i + 1));

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Ráfaga CPU: ");
            int rafaga = sc.nextInt();

            System.out.print("Tiempo de llegada: ");
            int llegada = sc.nextInt();

            System.out.print("Prioridad: ");
            int prioridad = sc.nextInt();
            sc.nextLine();

            procesos.add(new Proceso(nombre, rafaga, llegada, prioridad));
        }

        int tiempoActual = 0;
        List<Proceso> orden = new ArrayList<>();

        while (orden.size() < n) {
            List<Proceso> disponibles = new ArrayList<>();

            for (Proceso p : procesos) {
                if (!p.completado && p.llegada <= tiempoActual) {
                    disponibles.add(p);
                }
            }

            if (disponibles.isEmpty()) {
                tiempoActual++;
                continue;
            }

            disponibles.sort((p1, p2) -> {
                if (p1.prioridad != p2.prioridad) {
                    return Integer.compare(p1.prioridad, p2.prioridad);
                } else if (p1.llegada != p2.llegada) {
                    return Integer.compare(p1.llegada, p2.llegada);
                } else {
                    return p1.nombre.compareTo(p2.nombre);
                }
            });

            Proceso actual = disponibles.get(0);

            actual.inicio = tiempoActual;
            actual.fin = tiempoActual + actual.rafaga;
            actual.espera = actual.inicio - actual.llegada;
            actual.retorno = actual.fin - actual.llegada; // retorno = fin - llegada

            tiempoActual = actual.fin;
            actual.completado = true;
            orden.add(actual);
        }

        System.out.println("\n--- DIAGRAMA DE GANTT ---");
        for (Proceso p : orden) {
            System.out.print("| " + p.nombre + " ");
        }
        System.out.println("|");

        for (Proceso p : orden) {
            System.out.print(p.inicio + "\t");
        }
        System.out.println(orden.get(orden.size() - 1).fin);

        double totalEspera = 0;
        double totalRetorno = 0;

        System.out.println("\nTIEMPO DE ESPERA");
        for (Proceso p : procesos) {
            System.out.println(p.nombre + " = (" + p.inicio + "-" + p.llegada + ") = " + p.espera);
            totalEspera += p.espera;
        }

        System.out.println("\nTIEMPO DE RETORNO");
        for (Proceso p : procesos) {
            System.out.println(p.nombre + " = (" + p.fin + " - " + p.llegada + ") = " + p.retorno);
            totalRetorno += p.retorno;
        }

        System.out.println("\nTIEMPO MEDIO DE ESPERA");
        System.out.println("TEM = (" + totalEspera + ")/" + n + " = " + (totalEspera / n));

        System.out.println("\nTIEMPO DE RETORNO MEDIO");
        System.out.println("TRM = (" + totalRetorno + ")/" + n + " = " + (totalRetorno / n));

        sc.close();
    }
}