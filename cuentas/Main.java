package cuentas;

/**
 * Clase principal de la aplicación.
 * Contiene el método main desde el que se ejecuta el programa.
 * Permite probar el funcionamiento de la clase CCuenta.
 * 
 * @author Fernando Esteban Pelayo
 * @version 1.0
 * @since 1.0
 * @see CCuenta
 */
public class Main {

    /**
     * Método principal de la aplicación.
     * Punto de entrada del programa.
     * 
     * @param args argumentos recibidos desde la línea de comandos.
     */
	public static void main(String[] args) {
        CCuenta cuenta1;
        cuenta1 = new CCuenta("Antonio López","1000-2365-85-1230456789",2500,0);
        operativa_cuenta(cuenta1, 0);
    }
	
	/**
	 * Realiza operaciones sobre una cuenta bancaria.
	 * Puede ser consultar el saldo, retirar o ingresar dinero.
	 * @param cuenta1 cuenta bancaria sobre la que se realizan las operaciones.
	 * @param cantidad cantidad utilizada en la operativa (no usada actualmente).
	 */
	private static void operativa_cuenta(CCuenta cuenta1, float cantidad) {
		double saldoActual;
		saldoActual = cuenta1.estado();
        System.out.println("El saldo actual es "+ saldoActual );

        try {
            cuenta1.retirar(2300);
        } catch (Exception e) {
            System.out.print("Fallo al retirar");
        }
        try {
            System.out.println("Ingreso en cuenta");
            cuenta1.ingresar(695);
        } catch (Exception e) {
            System.out.print("Fallo al ingresar");
        }
	}
}
