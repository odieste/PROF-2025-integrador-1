package es.upm.grise.prof.curso2025.integrador1;

import java.math.BigDecimal;
import java.math.RoundingMode;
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
		// Inicializamos la cuenta
		this.numeroCuenta = numeroCuenta;
		this.saldoInicial = saldoInicial;
		operaciones = new ArrayList<Operacion>();
	}
		
	public void addOperacion(Operacion operacion) throws OperacionNulaException, OperacionDuplicadaException {
		// Si la operacion es nula lanzamos OperacionNulaException
		if (operacion == null) {
			throw new OperacionNulaException();
		}

		// Si existe otra operacion con la misma id lanzamos OperacionDuplicadaException
		for (Operacion op : operaciones) {
			if (op.getId() == operacion.getId()) {
				throw new OperacionDuplicadaException();
			}
		}

		// Añadimos la operacion
		operaciones.add(operacion);
	}
	
	public double getSaldoActual() throws SaldoNegativoException {
		double saldo = saldoInicial;

		// Actualizamos el saldo con las operaciones
		for (Operacion op : operaciones) {
			saldo += op.getImporte();
		}

		// Comprobamos si la cuenta admite descubierto
		if (!admiteDescubierto && saldo < 0) {
			// Si no lo admite y el saldo es negativo lanzamos SaldoNegativoException
			throw new SaldoNegativoException();
		}
		else{
			// Redondeamos a dos decimales
			BigDecimal bd = new BigDecimal(saldo).setScale(2, RoundingMode.HALF_UP);
			return bd.doubleValue();
		}
	}
}
