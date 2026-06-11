
package taller01;

import java.util.ArrayList;
import java.util.Scanner;

public class Taller01 {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        ArrayList<Trabajo> trabajos = new ArrayList<>();
        int opc;

        do {
            System.out.println("\n===== TALLER MECANICO =====");
            System.out.println("1. Registrar trabajo");
            System.out.println("2. Aumentar horas");
            System.out.println("3. Aumentar coste de piezas");
            System.out.println("4. Finalizar trabajo");
            System.out.println("5. Mostrar trabajo");
            System.out.println("6. Consultar plazo");
            System.out.println("7. Mostrar todos");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opc = tcl.nextInt();
            tcl.nextLine();

            switch (opc) {
                case 1:
                    System.out.println("Tipo: [1] Revision  [2] Rep. Mecanica  [3] Chapas y Pintura");
                    System.out.print("Tipo: ");
                    int tipo = tcl.nextInt();
                    System.out.print("Plazo (dias): ");
                    int plazo = tcl.nextInt();
                    tcl.nextLine();
                    System.out.print("Descripcion: ");
                    String desc = tcl.nextLine();
                    int id = trabajos.size();

                    if (tipo == 1) {
                        trabajos.add(new Revision(id, plazo, desc, "activo", 0, 30));
                    } else if (tipo == 2) {
                        trabajos.add(new ReparacionMecanica(id, plazo, desc, "activo", 0, 30));
                    } else if (tipo == 3) {
                        trabajos.add(new ReparacionChapasPintura(id, plazo, desc, "activo", 0, 30));
                    } else {
                        System.out.println("Tipo no valido.");
                        break;
                    }
                    System.out.println("Trabajo registrado con id " + id);
                    break;

                case 2:
                    System.out.print("Id del trabajo: ");
                    Trabajo t2 = buscar(trabajos, tcl.nextInt());
                    if (t2 == null) { System.out.println("No existe."); break; }
                    System.out.print("Horas a aumentar: ");
                    System.out.println(t2.aumentarHoras(tcl.nextDouble()));
                    break;

                case 3:
                    System.out.print("Id del trabajo: ");
                    Trabajo t3 = buscar(trabajos, tcl.nextInt());
                    if (t3 == null) { System.out.println("No existe."); break; }
                    System.out.print("Monto de material a aumentar: ");
                    double monto = tcl.nextDouble();
                    if (t3 instanceof ReparacionMecanica) {
                        System.out.println(((ReparacionMecanica) t3).aumentarPrecioMax(monto));
                    } else if (t3 instanceof ReparacionChapasPintura) {
                        System.out.println(((ReparacionChapasPintura) t3).aumentarPrecioMat(monto));
                    } else {
                        System.out.println("Una revision no maneja material.");
                    }
                    break;

                case 4:
                    System.out.print("Id del trabajo: ");
                    Trabajo t4 = buscar(trabajos, tcl.nextInt());
                    if (t4 == null) { System.out.println("No existe."); break; }
                    t4.setEstado("finalizado");
                    System.out.println("Trabajo finalizado. Costo final: $" + t4.calcularCostoTrabajo());
                    break;

                case 5:
                    System.out.print("Id del trabajo: ");
                    Trabajo t5 = buscar(trabajos, tcl.nextInt());
                    if (t5 == null) { System.out.println("No existe."); break; }
                    System.out.println(t5 + " -> Costo final: $" + t5.calcularCostoTrabajo());
                    break;

                case 6:
                    System.out.print("Id del trabajo: ");
                    Trabajo t6 = buscar(trabajos, tcl.nextInt());
                    if (t6 == null) { System.out.println("No existe."); break; }
                    t6.verificarPlazo();
                    System.out.println("Plazo revisado.");
                    break;

                case 7:
                    if (trabajos.isEmpty()) {
                        System.out.println("No hay trabajos registrados.");
                    } else {
                        for (Trabajo t : trabajos) {
                            System.out.println(t + " -> Costo final: $" + t.calcularCostoTrabajo());
                        }
                    }
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opc != 0);

        tcl.close();
    }

    static Trabajo buscar(ArrayList<Trabajo> lista, int id) {
        for (Trabajo t : lista) {
            if (t.id == id) {
                return t;
            }
        }
        return null;
    }

}
