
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

    // Calcula el costo del trabajo en base a las horas trabajadas
    public double calcularCostoTrabajo() {
        return this.numeroHoras * this.costoTrabajo;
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
