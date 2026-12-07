import java.util.*;

class Proceso {
    String nombre;
    int rafaga;
    int llegada;
    int prioridad; // se pide, pero no se usa en Round Robin
    int restante;
    int fin;
    int espera;
    int retorno;
    boolean agregadoCola;

    public Proceso(String nombre, int rafaga, int llegada, int prioridad) {
        this.nombre = nombre;
        this.rafaga = rafaga;
        this.llegada = llegada;
        this.prioridad = prioridad;
        this.restante = rafaga;
        this.fin = 0;
        this.espera = 0;
        this.retorno = 0;
        this.agregadoCola = false;
    }
}

class BloqueGantt {
    String nombre;
    int inicio;
    int fin;

    public BloqueGantt(String nombre, int inicio, int fin) {
        this.nombre = nombre;
        this.inicio = inicio;
        this.fin = fin;
    }
}

public class RoundRobinSimple {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número de procesos: ");
        int n = sc.nextInt();
        sc.nextLine();

        ArrayList<Proceso> procesos = new ArrayList<>();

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

        System.out.print("\nIngrese el valor del quantum (q): ");
        int q = sc.nextInt();

        // Ordenar por llegada
        procesos.sort((p1, p2) -> {
            if (p1.llegada != p2.llegada) {
                return Integer.compare(p1.llegada, p2.llegada);
            } else {
                return p1.nombre.compareTo(p2.nombre);
            }
        });

        Queue<Proceso> cola = new LinkedList<>();
        ArrayList<BloqueGantt> gantt = new ArrayList<>();

        int tiempoActual = 0;
        int completados = 0;

        // Agregar procesos que lleguen en t=0
        for (Proceso p : procesos) {
            if (p.llegada <= tiempoActual && !p.agregadoCola) {
                cola.add(p);
                p.agregadoCola = true;
            }
        }

        while (completados < n) {

            if (cola.isEmpty()) {
                tiempoActual++;

                for (Proceso p : procesos) {
                    if (p.llegada <= tiempoActual && !p.agregadoCola) {
                        cola.add(p);
                        p.agregadoCola = true;
                    }
                }
                continue;
            }

            Proceso actual = cola.poll();

            int inicio = tiempoActual;
            int ejecucion;

            if (actual.restante > q) {
                ejecucion = q;
            } else {
                ejecucion = actual.restante;
            }

            tiempoActual += ejecucion;
            actual.restante -= ejecucion;

            gantt.add(new BloqueGantt(actual.nombre, inicio, tiempoActual));

            // Agregar nuevos procesos que hayan llegado durante esa ejecución
            for (Proceso p : procesos) {
                if (p.llegada <= tiempoActual && !p.agregadoCola) {
                    cola.add(p);
                    p.agregadoCola = true;
                }
            }

            if (actual.restante > 0) {
                cola.add(actual);
            } else {
                actual.fin = tiempoActual;
                actual.retorno = actual.fin - actual.llegada; // retorno = fin - llegada
                completados++;
            }
        }

        double totalEspera = 0;
        double totalRetorno = 0;

        // Cálculo de espera y retorno
        for (Proceso p : procesos) {
            p.espera = p.fin - p.llegada - p.rafaga;
            totalEspera += p.espera;
            totalRetorno += p.retorno;
        }

        // Mostrar tabla inicial
        System.out.println("\n---------------- ROUND ROBIN ----------------");
        System.out.printf("%-10s%-12s%-18s%-12s\n", "Trabajo", "Ráfaga", "Tiempo Llegada", "Prioridad");
        for (Proceso p : procesos) {
            System.out.printf("%-10s%-12d%-18d%-12d\n", p.nombre, p.rafaga, p.llegada, p.prioridad);
        }

        // Mostrar quantum
        System.out.println("\nq = " + q + " ut");

        // Mostrar diagrama de Gantt
        System.out.println("\n--- DIAGRAMA DE GANTT ---");
        for (BloqueGantt b : gantt) {
            System.out.print("| " + b.nombre + " ");
        }
        System.out.println("|");

        if (!gantt.isEmpty()) {
            System.out.print(gantt.get(0).inicio);
            for (BloqueGantt b : gantt) {
                System.out.print("\t" + b.fin);
            }
            System.out.println();
        }

        // Tiempo de espera
        System.out.println("\nTIEMPO DE ESPERA");
        for (Proceso p : procesos) {
            System.out.println(p.nombre + " = " + p.espera);
        }

        // Tiempo de retorno
        System.out.println("\nTIEMPO DE RETORNO");
        for (Proceso p : procesos) {
            System.out.println(p.nombre + " = (" + p.fin + " - " + p.llegada + ") = " + p.retorno);
        }

        // Promedios
        System.out.println("\nTIEMPO MEDIO DE ESPERA");
        System.out.println("TEM = (" + totalEspera + ")/" + n + " = " + (totalEspera / n));

        System.out.println("\nTIEMPO DE RETORNO MEDIO");
        System.out.println("TRM = (" + totalRetorno + ")/" + n + " = " + (totalRetorno / n));

        sc.close();
    }
}