
package taller01;

/**
 * Clase hija que representa una reparación de chapas y pintura.
 * Hereda de Trabajo.
 *
 * @author pablo
 */
public class ReparacionChapasPintura extends Trabajo {

    // Atributo propio (privado)
    private double precioMaterial;

    // Constructor con parámetros (usa super para inicializar la clase padre)
    public ReparacionChapasPintura(int id, int plazo, String descripcion, String estado,
            double numeroHoras, double costoTrabajo) {
        super(id, plazo, descripcion, numeroHoras);
        super.limiteMaxPlazo = 21;
        this.precioMaterial = 0;
    }

    // Devuelve el precio del material (lo usa el calculador de costos del padre)
    public double getPrecioMaterial() {
        return this.precioMaterial;
    }

    // Aumenta el precio del material y devuelve un mensaje del cambio
    public String aumentarPrecioMat(double aumento) {
        if (!estado) {
            return "El trabajo esta finalizado, no se puede cambiar el material.";
        }
        this.precioMaterial += aumento;
        return "Se aumentó " + aumento + " al material. Precio del material: " + this.precioMaterial;
    }

    @Override
    public String toString() {
        return "ReparacionChapasPintura{"
                + super.toString()
                + ", precioMaterial=" + precioMaterial
                + '}';
    }
}
