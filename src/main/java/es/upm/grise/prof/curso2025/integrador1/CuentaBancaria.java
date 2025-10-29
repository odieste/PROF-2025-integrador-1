package es.upm.grise.prof.curso2025.integrador1;

import java.util.ArrayList;
import java.util.List;

public class CuentaBancaria {
	
	String numeroCuenta;
	double saldoInicial;
	boolean admiteDescubierto;
	List<Operacion> operaciones;
	
	//
	// CUERPO DEL EXAMEN
	//
	
	public CuentaBancaria(String numeroCuenta, double saldoInicial) {
		
		this.numeroCuenta = numeroCuenta;
        this.saldoInicial = saldoInicial;
		
	}
		
	public void addOperacion(Operacion operacion) {

        if (operacion == null) {
            throw new OperacionNulaException(
                    "No se puede añadir una operación nula a la lista" +
                    "de operaciones.");
        }

        for (Operacion operacionExistente : operaciones) {
            if (operacionExistente.getId() == operacion.getId()) {
                throw new OperacionDuplicadaException(
                        "La operacion ya existe en la lista de operaciones.");
            }
        }

		operaciones.add(operacion);
		
	}
	
	public double getSaldoActual() {

        double importeTotalOperaciones = 0;

        for (Operacion operacion : operaciones) {
            importeTotalOperaciones += operacion.getImporte();
        }

        double saldoActual = importeTotalOperaciones + this.saldoInicial;

        if (!admiteDescubierto && saldoActual < 0) {
            throw new SaldoNegativoException(
                    "El saldo de tu cuenta no puede ser negativo.");
        }

        return Math.round(saldoActual * 100.0) / 100.0;
    }

}
