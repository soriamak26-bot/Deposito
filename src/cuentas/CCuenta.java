package cuentas;

/**
 * Clase CCuenta.
 * Representa una cuenta bancaria con operaciones básicas.
 */
public class CCuenta {

    /** Nombre del titular de la cuenta */
    private String nombre;

    /** Número de cuenta bancaria */
    private String cuenta;

    /** Saldo actual de la cuenta */
    private double saldo;

    /** Tipo de interés aplicado a la cuenta */
    private double tipoInteres;

    /**
     * Constructor vacío de la clase CCuenta.
     */
    public CCuenta() {
    }

    //Constructor con parámetros.
    public CCuenta(String nom, String cue, double sal, double tipo) {
        this.nombre = nom;
        this.cuenta = cue;
        this.saldo = sal;
        this.tipoInteres = tipo;
    }

    //Devuelve el saldo actual de la cuenta.

    public double estado() {
        return saldo;
    }

    //Permite ingresar una cantidad en la cuenta.

    public void ingresar(double cantidad) throws Exception {
        if (cantidad < 0) {
            throw new Exception("No se puede ingresar una cantidad negativa");
        }
        saldo = saldo + cantidad;
    }

    //Permite retirar una cantidad de la cuenta.

    public void retirar(double cantidad) throws Exception {
        if (cantidad <= 0) {
            throw new Exception("No se puede retirar una cantidad negativa");
        }
        if (estado() < cantidad) {
            throw new Exception("No hay suficiente saldo");
        }
        saldo = saldo - cantidad;
    }

    // ===== Encapsulación: Getters y Setters =====

    /** @return el nombre del titular */
    public String getNombre() {
        return nombre;
    }

    /** @param nombre nuevo nombre del titular */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** @return el número de cuenta */
    public String getCuenta() {
        return cuenta;
    }

    /** @param cuenta nuevo número de cuenta */
    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    /** @return el saldo actual */
    public double getSaldo() {
        return saldo;
    }

    /** @param saldo nuevo saldo */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /** @return el tipo de interés */
    public double getTipoInteres() {
        return tipoInteres;
    }

    /** @param tipoInteres nuevo tipo de interés */
    public void setTipoInteres(double tipoInteres) {
        this.tipoInteres = tipoInteres;
    }

}