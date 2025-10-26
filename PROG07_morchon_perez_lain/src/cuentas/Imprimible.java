
package cuentas;

/**
 * Interfaz que obliga a implementar un método para devolver información en texto.
 * Esta interfaz debe ser implementada por clases que requieran una representación textual de sus datos.
 * 
 * @author lainm
 */
public interface Imprimible {
    
    /**
     * Devuelve la información del objeto en formato de cadena.
     * 
     * @return Cadena con la información del objeto.
     */
    public String devolverInfoString();
    
}
