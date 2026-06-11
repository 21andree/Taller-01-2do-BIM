
package taller01;

/**
 * Clase hija que representa una revisión.
 * Hereda de Trabajo. No tiene atributos propios.
 *
 * @author pablo
 */
public class Revision extends Trabajo {


    public Revision(int id, int plazo, String descripcion, String estado,
            double numeroHoras, double costoTrabajo) {
        super(id, plazo, descripcion, numeroHoras);
        super.limiteMaxPlazo = 7;
    }

    @Override
    public String toString() {
        return "Revision{" + super.toString() + '}';
    }
}
