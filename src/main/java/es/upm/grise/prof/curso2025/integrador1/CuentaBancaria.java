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
		this.numeroCuenta = numeroCuenta;
		this.saldoInicial = saldoInicial;
		operaciones = new ArrayList<>();
	}
		
	public void addOperacion(Operacion operacion) throws OperacionNulaException, OperacionDuplicadaException {
		if (operacion == null) {
			throw new OperacionNulaException();
		}
		boolean yaExisteId = operaciones.stream().anyMatch(o -> o.getId() == operacion.getId());
		if (yaExisteId) {
			throw new OperacionDuplicadaException();
		}
		operaciones.add(operacion);
	}
	
	public double getSaldoActual() throws SaldoNegativoException {
		final double saldoOperaciones = operaciones.stream()
				.map(Operacion::getImporte)
				.reduce(Double::sum)
				.orElse(0.0);
		double saldoFinal = saldoInicial + saldoOperaciones;
		if (!admiteDescubierto && saldoFinal < 0) {
			throw new SaldoNegativoException();
		}
		BigDecimal saldoRedondeado = BigDecimal.valueOf(saldoFinal).setScale(2, RoundingMode.CEILING);
		return saldoRedondeado.doubleValue();
	}

}
