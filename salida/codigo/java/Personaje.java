// Esqueleto generado por spec2code. Módulo: Gestión de personajes
// NO es una solución: clases y firmas con TODO. Completa la lógica y audita contra la spec.
package rpgmanager.gestiondepersonajes;

import java.util.List;

/** Personaje. Trazabilidad: RF-01, RF-02, RF-03, RF-04, RF-05, RN-01, RN-02, RN-04, RN-05. */
public class Personaje {
    private int identificador;
    private String nombre;
    private String clase;
    private int nivel;
    private int experiencia;
    private int vida;
    private int ataque;
    private int defensa;
    private MisionesSimuladas misionesSimuladas; // asociacion (RN-03)

    public Personaje(int identificador, String nombre, String clase, int nivel, int experiencia, int vida, int ataque, int defensa) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.clase = clase;
        this.nivel = nivel;
        this.experiencia = experiencia;
        this.vida = vida;
        this.ataque = ataque;
        this.defensa = defensa;
    }

    // TODO: getters y setters (encapsulamiento)

    /** crear (RF-01, RN-01, RN-02, RN-04). */
    public void crear() {
        throw new UnsupportedOperationException("TODO: implementar Personaje.crear");
    }

    /** actualizar_nombre (RF-02, RN-01, RN-02, RN-05). */
    public void actualizarNombre() {
        throw new UnsupportedOperationException("TODO: implementar Personaje.actualizar_nombre");
    }

    /** obtener_datos (RF-03). */
    public String obtenerDatos() {
        throw new UnsupportedOperationException("TODO: implementar Personaje.obtener_datos");
    }

    /** listar (RF-04). */
    public List<Object> listar() {
        throw new UnsupportedOperationException("TODO: implementar Personaje.listar");
    }

    /** eliminar (RF-05, RN-03). */
    public void eliminar() {
        throw new UnsupportedOperationException("TODO: implementar Personaje.eliminar");
    }
}
