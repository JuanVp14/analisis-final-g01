// Esqueleto generado por spec2code. Módulo: Gestión de personajes
// NO es una solución: clases y firmas con TODO. Completa la lógica y audita contra la spec.
package rpgmanager.gestiondepersonajes;

import java.util.ArrayList;
import java.util.List;

/** RegistroPersonajes. Trazabilidad: RF-01, RF-02, RF-03, RF-04, RF-05, RN-01, RN-03, RN-04, RN-06. */
public class RegistroPersonajes {
    private List<Personaje> personajes = new ArrayList<>(); // composicion (RF-01, RF-02, RF-03, RF-04, RF-05)

    public RegistroPersonajes() {
    }

    // TODO: getters y setters (encapsulamiento)

    /** crear_personaje (RF-01). */
    public int crearPersonaje() {
        throw new UnsupportedOperationException("TODO: implementar RegistroPersonajes.crear_personaje");
    }

    /** editar_personaje (RF-02). */
    public void editarPersonaje() {
        throw new UnsupportedOperationException("TODO: implementar RegistroPersonajes.editar_personaje");
    }

    /** obtener_personaje (RF-03). */
    public String obtenerPersonaje() {
        throw new UnsupportedOperationException("TODO: implementar RegistroPersonajes.obtener_personaje");
    }

    /** listar_personajes (RF-04). */
    public List<Object> listarPersonajes() {
        throw new UnsupportedOperationException("TODO: implementar RegistroPersonajes.listar_personajes");
    }

    /** eliminar_personaje (RF-05). */
    public void eliminarPersonaje() {
        throw new UnsupportedOperationException("TODO: implementar RegistroPersonajes.eliminar_personaje");
    }

    /** verificar_mision_activa (RF-05, RN-03). */
    public boolean verificarMisionActiva() {
        throw new UnsupportedOperationException("TODO: implementar RegistroPersonajes.verificar_mision_activa");
    }
}
