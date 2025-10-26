
package util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.time.LocalDate;

/**
 *
 * @author lainm
 */
public class Validaciones {

    /**
     * Valida que el DNI tenga el formato correcto.
     * El formato debe ser 8 dígitos seguidos de una letra.
     * Si el formato no es correcto, se lanza una excepción.
     * 
     * @param dni El DNI a validar.
     * @throws IllegalArgumentException Si el DNI no tiene un formato válido.
     */
    public static void validarDni(String dni) throws IllegalArgumentException {
        // Expresión regular para validar el formato del DNI (8 dígitos seguidos de una letra)
        Pattern pattern = Pattern.compile("\\d{8}[A-Za-z]");
        Matcher matcher = pattern.matcher(dni);

        // Si no coincide con el formato, lanzar una excepción
        if (!matcher.matches()) {
            throw new IllegalArgumentException("El DNI no tiene un formato válido.");
        }
    }

    /**
     * Valida que la matrícula tenga el formato correcto (NNNNLLL).
     * El formato debe ser 4 números seguidos de 3 letras mayúsculas.
     * Si el formato no es correcto, se lanza una excepción.
     * 
     * @param matricula La matrícula a validar.
     * @throws IllegalArgumentException Si la matrícula no tiene el formato válido.
     */
    public static void validarMatricula(String matricula) throws IllegalArgumentException {
        // Expresión regular para validar el formato de la matrícula (4 números seguidos de 3 letras)
        Pattern pattern = Pattern.compile("\\d{4}[A-Z]{3}");
        Matcher matcher = pattern.matcher(matricula);

        // Si no coincide con el formato, lanzar una excepción
        if (!matcher.matches()) {
            throw new IllegalArgumentException("La matrícula no tiene un formato válido.");
        }
    }

    /**
     * Valida que el nombre del propietario tenga al menos un nombre y dos apellidos,
     * y que no exceda los 40 caracteres.
     * Si el formato no es correcto, se lanza una excepción.
     * 
     * @param nombre El nombre del propietario a validar.
     * @throws IllegalArgumentException Si el nombre no tiene el formato válido.
     */
    public static void validarNombrePropietario(String nombre) throws IllegalArgumentException {
        // Verificar que el nombre no sea vacío y no exceda los 40 caracteres
            if (nombre == null || nombre.trim().isEmpty() || nombre.length() > 40) {
                throw new IllegalArgumentException("El nombre del propietario no es válido.");
            }

        // Verificar que el nombre tenga al menos un nombre y dos apellidos
        String[] partes = nombre.split(" ");
            if (partes.length < 3) {
            throw new IllegalArgumentException("El nombre debe contener al menos un nombre y dos                                                                apellidos.");
            }
    }
    
    /**
     * Valida que la fecha de matriculación sea anterior a la fecha actual.
     * Si la fecha de matriculación es posterior o igual a la fecha actual, 
     * se lanza una excepción.
     * 
     * @param fechaMatricula La fecha de matriculación a validar.
     * @throws IllegalArgumentException Si la fecha de matriculación es posterior 
     * o igual a la fecha actual.
     */
    public static void validarFechaMatricula(LocalDate fechaMatricula) 
            throws IllegalArgumentException {
        // Obtener la fecha actual
        LocalDate fechaActual = LocalDate.now();

        // Si la fecha de matriculación es posterior o igual a la fecha actual, 
        //lanzar una excepción
        if (fechaMatricula.isAfter(fechaActual)) {
            throw new IllegalArgumentException("La fecha de matriculacion no "
                    + "puede ser posterior a la fecha actual.");
        }
    }

    /**
     * Valida que el número de kilómetros sea mayor que 0.
     * Si el valor de los kilómetros es menor o igual a 0, se lanza una excepción.
     * 
     * @param km El número de kilómetros a validar.
     * @throws IllegalArgumentException Si los kilómetros son menores o iguales a 0.
     */
    public static void validarKm(int km) throws IllegalArgumentException {
        // Si los kilómetros son menores o iguales a 0, lanzar una excepción
        if (km <= 0) {
            throw new IllegalArgumentException("El número de kilómetros debe ser"
                    + " mayor que 0.");
        }
    }
}