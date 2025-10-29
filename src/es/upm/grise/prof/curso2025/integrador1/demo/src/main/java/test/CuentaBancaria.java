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
		this.admiteDescubierto = false;
		this.operaciones = new ArrayList<>();
	}
		
	public void addOperacion(Operacion operacion) {

		if (operacion == null) {
			throw new OperacionNulaException("La operacion no puede ser nula");
		} else if (operaciones.stream().anyMatch(op -> op.getId() == operacion.getId())) {
			throw new OperacionDuplicadaException("La operacion ya existe en la cuenta");
		}
		operaciones.add(operacion);
	}
	
	public double getSaldoActual() {
		double saldoActual = saldoInicial;
		saldoActual += operaciones.stream().mapToDouble(Operacion::getImporte).sum();
		if (!admiteDescubierto && saldoActual < 0) {
			throw new SaldoNegativoException("El saldo no puede ser negativo");
		}
		java.math.BigDecimal bd = java.math.BigDecimal.valueOf(saldoActual);
		java.math.BigDecimal rounded = bd.setScale(2, java.math.RoundingMode.HALF_UP);
		if (bd.compareTo(rounded) != 0) {
			return rounded.doubleValue();
		}
		return saldoActual;
	}

}
