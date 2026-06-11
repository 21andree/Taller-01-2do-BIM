
package taller01;

import java.util.Scanner;

public class Trabajo {

    // Atributos protegidos (accesibles por las clases hijas)
    protected int id;
    protected int plazo;
    protected String descripcion;
    protected boolean estado;
    protected double numeroHoras;
    protected double costoTrabajo;
    protected int limiteMaxPlazo;
    Scanner sc = new Scanner(System.in);

    // Constructor con parámetros
    public Trabajo(int id, int plazo, String descripcion, double numeroHoras) {
        this.id = id;
        this.plazo = plazo;
        this.descripcion = descripcion;
        this.estado = true;
        this.numeroHoras = 0;
        this.costoTrabajo = 30;
        this.limiteMaxPlazo = limiteMaxPlazo;
    }

    // Aumenta el número de horas del trabajo y devuelve un mensaje del cambio
    public String aumentarHoras(double horas) {
        if (!estado) {
            return "El trabajo esta finalizado, no se pueden cambiar las horas.";
        }
        this.numeroHoras += horas;
        return "Se aumentaron " + horas + " horas. Total de horas: " + this.numeroHoras;
    }

    // Reto 6: Calculador de Costos.
    // Calcula el precio final usando CONDICIONALES segun el tipo de trabajo:
    //   - Revision  -> costo base + Extra $20
    //   - Reparacion -> costo base + (Material * factor)
    public double calcularCostoTrabajo() {
        double costoBase = this.numeroHoras * this.costoTrabajo;

        if (this instanceof Revision) {
            return costoBase + 20;
        } else if (this instanceof ReparacionMecanica) {
            return costoBase + (((ReparacionMecanica) this).getPrecioMaterial() * 1.1);
        } else if (this instanceof ReparacionChapasPintura) {
            return costoBase + (((ReparacionChapasPintura) this).getPrecioMaterial() * 1.3);
        }
        return costoBase;
    }

    // Cambia el estado del trabajo
    public void setEstado(String estado) {
        if (estado.equalsIgnoreCase("finalizado")) {
            this.estado = false;
        }
    }

    //verificacion de plazo
    public void verificarPlazo(){
        if (plazo >= limiteMaxPlazo) {
            System.out.println("Su plazo excedio el limite maximo de " + limiteMaxPlazo + " dias");
            do{
                System.out.println("Ingrese limite valido :");
                this.plazo=sc.nextInt();
            }while(plazo<limiteMaxPlazo);
            
        }
    }

    @Override
    public String toString() {
        return "Trabajo{"
                + "id=" + id
                + ", plazo=" + plazo
                + ", descripcion=" + descripcion
                + ", estado=" + estado
                + ", numeroHoras=" + numeroHoras
                + ", costoTrabajo=" + costoTrabajo
                + '}';
    }
}
