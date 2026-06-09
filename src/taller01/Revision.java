
package taller01;

/**
 * Clase hija que representa una revisión.
 * Hereda de Trabajo. No tiene atributos propios.
 *
 * @author pablo
 */
public class Revision extends Trabajo {

    // Constructor con parámetros (usa super para inicializar la clase padre)
    public Revision(int id, int plazo, String descripcion, String estado,
            double numeroHoras, double costoTrabajo) {
        super(id, plazo, descripcion, numeroHoras);
        super.limiteMaxPlazo = 7;
    }

    // Sobrescribe el cálculo del costo del trabajo
    @Override
    public double calcularCostoTrabajo() {
        return super.calcularCostoTrabajo() + 20;
    }

    @Override
    public String toString() {
        return "Revision{" + super.toString() + '}';
    }
}
