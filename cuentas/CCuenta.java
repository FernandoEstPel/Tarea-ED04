package cuentas;

/**
 *Clase que representa una cuenta bancaria.
 *Permite realizar operaciones como consultar el saldo, ingresar y retirar dinero.
 *
 *@author Fernando Esteban Pelayo
 *@version 1.0
 *@since 1.0
 */
public class CCuenta {

	/**
	 * Nombre del titular de la cuenta.
	 */
    private String nombre;
    /**
	 * Número de la cuenta.
	 */
    private String cuenta;
    /**
	 * Saldo actual de la cuenta.
	 */
    private double saldo;
    /**
	 * Tipo de interés aplicado a la cuenta.
	 */
    private double tipoInterés;

    /**
     * Constructor por defecto de la clase CCuenta.
     */
    public CCuenta()
    {
    }

    /**
     * Constructor que inicializa una cuenta bancaria con sus datos.
     * 
     * @param nom nombre del titular de la cuenta
     * @param cue número de la cuenta bancaria
     * @param sal saldo inicial de la cuenta bancaria
     * @param tipo tipo de interés de la cuenta bancaria
     */
    public CCuenta(String nom, String cue, double sal, double tipo)
    {
        setNombre(nom);
        setCuenta(cue);
        setSaldo(sal);
    }

    /**
     * Devuelve el saldo actual de la cuenta
     * 
     * @return saldo actual de la cuenta
     */
    public double estado()
    {
        return getSaldo();
    }

    /**
     * Permite ingresar una cantidad de dinero en la cuenta.
     * 
     * @param cantidad cantidad de dinero a ingresar
     * @throws Exception si la cantidad es negativa
     */
    public void ingresar(double cantidad) throws Exception
    {
        if (cantidad<0)
            throw new Exception("No se puede ingresar una cantidad negativa");
        setSaldo(getSaldo() + cantidad);
    }

    /**
     * Permite retirar una cantidad de dinero de la cuenta.
     * 
     * @param cantidad cantidad de dinero a retirar
     * @throws Exception si la cantidad es negativa o si no hay saldo suficiente
     */
    public void retirar(double cantidad) throws Exception
    {
        if (cantidad <= 0)
            throw new Exception ("No se puede retirar una cantidad negativa");
        if (estado()< cantidad)
            throw new Exception ("No hay suficiente saldo");
        setSaldo(getSaldo() - cantidad);
    }

	private double getTipoInterés() {
		return tipoInterés;
	}

	private void setTipoInterés(double tipoInterés) {
		this.tipoInterés = tipoInterés;
	}

	private double getSaldo() {
		return saldo;
	}

	private void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	private String getCuenta() {
		return cuenta;
	}

	private void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

	private String getNombre() {
		return nombre;
	}

	private void setNombre(String nombre) {
		this.nombre = nombre;
	}
}
