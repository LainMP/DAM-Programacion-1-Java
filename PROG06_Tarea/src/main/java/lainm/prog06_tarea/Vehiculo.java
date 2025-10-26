
package lainm.prog06_tarea;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Representa un vehículo con atributos como marca, matrícula, fecha de 
 * matriculación, número de kilómetros, descripción, precio, 
 * nombre del propietario y DNI del propietario.
 * Incluye métodos para calcular la antigüedad y la tasación del vehículo.
 * 
 * @author lainm
 */
public class Vehiculo {
    
    //Atributos de la clase.
    private String marca;
    private String matricula;
    private LocalDate fMatriculacion;
    private int nKm;    
    private String descripcion;
    private double precio;
    private String nombrePropietario;
    private String dniPropietario;

    /**
     * Constructor por defecto que crea un vehículo sin inicializar atributos.
     */
    public Vehiculo(){}
    
    /**
     * Constructor que inicializa todos los atributos del vehículo.
     * 
     * @param marca La marca del vehículo.
     * @param matricula La matrícula del vehículo.
     * @param fMatriculacion La fecha de matriculación del vehículo.
     * @param nKm El número de kilómetros recorridos por el vehículo.
     * @param descripcion La descripción del vehículo.
     * @param precio El precio del vehículo.
     * @param nombrePropietario El nombre del propietario del vehículo.
     * @param dniPropietario El DNI del propietario del vehículo.
     */
    public Vehiculo(String marca, String matricula, LocalDate fMatriculacion, 
            int nKm, String descripcion, double precio, String nombrePropietario, 
            String dniPropietario){
        
        this.marca = marca;
        this.matricula = matricula;
        this.fMatriculacion = fMatriculacion;
        this.nKm = nKm;
        this.descripcion = descripcion;
        this.precio = precio;
        this.nombrePropietario = nombrePropietario;
        this.dniPropietario = dniPropietario;        
    }

    // Métodos getter y setter para cada atributo
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public LocalDate getfMatriculacion() {
        return fMatriculacion;
    }

    public void setfMatriculacion(LocalDate fMatriculacion) {
        this.fMatriculacion = fMatriculacion;
    }

    public int getnKm() {
        return nKm;
    }

    public void setnKm(int nKm) {
        this.nKm = nKm;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getNombrePropietario() {
        return nombrePropietario;
    }

    public void setNombrePropietario(String nombrePropietario) {
        this.nombrePropietario = nombrePropietario;
    }

    public String getDniPropietario() {
        return dniPropietario;
    }

    public void setDniPropietario(String dniPropietario) {
        this.dniPropietario = dniPropietario;
    }
    
    /**
     * Calcula la antigüedad de un vehículo en años, considerando los años
     * completos yla fracción de año representada por los meses restantes.
     * La antigüedad se devuelve redondeada a un decimal.
     * 
     * 
     * @return La antigüedad del vehículo en años, redondeada a un solo decimal.
     */
    public float getAnios(){
        
        // Obtener la diferencia en años completos entre la fecha de 
        //matriculación y la fecha actual
        long aniosCompletos = ChronoUnit.YEARS.between(this.fMatriculacion, 
                LocalDate.now());
        
        // Obtener la diferencia total en meses
        long mesesCompletos = ChronoUnit.MONTHS.between(this.fMatriculacion, 
                LocalDate.now());
        
        // Calcular la fracción del año en base a los meses
        float fraccionAnio = (mesesCompletos % 12) / 12.0f;
        
        // Sumar los años completos y la fracción de año para obtener 
        //la antigüedad total
        float antiguedad = aniosCompletos + fraccionAnio;
        
        // Redondear el resultado a un solo decimal
        return Math.round(antiguedad * 10.0f) / 10.0f;       
        
    }
    
    /**
     * Calcula la tasación del vehículo en un año específico.
     * 
     * @param i El año en el que se desea calcular la tasación.
     * @return El valor de tasación del vehículo en ese año.
     * @throws IllegalArgumentException Si el año es anterior a la 
     * matriculación o posterior al actual.
     */
    public int getTasacion(int i){
    
        // Obtener el año de matriculación
        int anioMatriculacion = this.fMatriculacion.getYear();  
        
        // Verificar que el año solicitado esté dentro del rango válido
        if (i < anioMatriculacion || i > LocalDate.now().getYear()) {
            throw new IllegalArgumentException("El año " + i + " no es válido.");
        }
        
        // Calcular la antigüedad del vehículo en el año i
        int antiguedad = i - anioMatriculacion;
        
        // Distribuir los kilómetros por igual durante los años
        double kmAnuales = (double) nKm / (LocalDate.now().getYear() - anioMatriculacion + 1);
        double kmEnElAño = kmAnuales * antiguedad;
        
        // Calcular el factor de antigüedad
        double factorAntiguedad = 1 / (1 + (double) antiguedad / 10);
    
        // Calcular el factor de kilometraje ajustado
        double factorKilometros = 1 / (1 + kmEnElAño / 100000);

        // Calcular la tasación para ese año
        int tasacionAnual = (int) Math.round(precio * factorAntiguedad * factorKilometros);
    
        return tasacionAnual;
        
    }
    
}
