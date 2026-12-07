import java.util.*;

class Proceso {
    String nombre;
    int rafaga;
    int llegada;
    int inicio = -1;
    int fin;
    int espera;
    int retorno;
    boolean terminado = false;

    public Proceso(String nombre, int rafaga, int llegada) {
        this.nombre = nombre;
        this.rafaga = rafaga;
        this.llegada = llegada;
    }
}

public class SJF {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos procesos deseas ingresar?: ");
        int n = sc.nextInt();

        List<Proceso> procesos = new ArrayList<>();

        // Entrada de datos
        for (int i = 0; i < n; i++) {
            System.out.println("\nProceso " + (i + 1));
            System.out.print("Nombre: ");
            String nombre = sc.next();
            System.out.print("Ráfaga CPU: ");
            int rafaga = sc.nextInt();
            System.out.print("Tiempo de llegada: ");
            int llegada = sc.nextInt();

            procesos.add(new Proceso(nombre, rafaga, llegada));
        }

        int tiempoActual = 0;
        int completados = 0;
        List<Proceso> ordenEjecucion = new ArrayList<>();

        // Algoritmo SJF
        while (completados < n) {
            Proceso seleccionado = null;

            // Buscar proceso disponible con menor ráfaga
            for (Proceso p : procesos) {
                if (!p.terminado && p.llegada <= tiempoActual) {
                    if (seleccionado == null || p.rafaga < seleccionado.rafaga) {
                        seleccionado = p;
                    }
                }
            }

            // Si no hay procesos disponibles, avanzar tiempo
            if (seleccionado == null) {
                tiempoActual++;
                continue;
            }

            // Ejecutar proceso
            seleccionado.inicio = tiempoActual;
            seleccionado.fin = seleccionado.inicio + seleccionado.rafaga;
            seleccionado.espera = seleccionado.inicio - seleccionado.llegada;

            seleccionado.retorno = seleccionado.fin - seleccionado.llegada; // retorno = fin - llegada

            tiempoActual = seleccionado.fin;
            seleccionado.terminado = true;
            completados++;

            ordenEjecucion.add(seleccionado);
        }

        // Mostrar tabla
        System.out.println("\nTABLA DE PROCESOS");
        System.out.println("Proceso\tRáfaga\tLlegada");
        for (Proceso p : procesos) {
            System.out.println(p.nombre + "\t\t" + p.rafaga + "\t" + p.llegada);
        }

        // Gantt
        System.out.println("\nDIAGRAMA DE GANTT:");
        for (Proceso p : ordenEjecucion) {
            System.out.print("| " + p.nombre + " ");
        }
        System.out.println("|");

        System.out.print(ordenEjecucion.get(0).inicio);
        for (Proceso p : ordenEjecucion) {
            System.out.print("\t" + p.fin);
        }
        System.out.println();

        // Tiempo de espera
        System.out.println("\nTIEMPO DE ESPERA:");
        double totalEspera = 0;
        for (Proceso p : procesos) {
            System.out.println(p.nombre + " = (" + p.inicio + " - " + p.llegada + ") = " + p.espera);
            totalEspera += p.espera;
        }

        // Tiempo de retorno
        System.out.println("\nTIEMPO DE RETORNO:");
        double totalRetorno = 0;
        for (Proceso p : procesos) {
            System.out.println(p.nombre + " = (" + p.fin + " - " + p.llegada + ") = " + p.retorno);
            totalRetorno += p.retorno;
        }

        // Promedios
        System.out.println("\nTIEMPO MEDIO DE ESPERA: " + (totalEspera / n));
        System.out.println("TIEMPO MEDIO DE RETORNO: " + (totalRetorno / n));

        sc.close();
    }
}