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
		
	public void addOperacion(Operacion operacion) throws OperacionNulaException, OperacionDuplicadaException {

    if (operacion == null) {
        throw new OperacionNulaException("La operación no puede ser nula");
    }
    for (Operacion op : operaciones) {
        if (op.getId() == operacion.getId()) {
            throw new OperacionDuplicadaException("Ya existe una operación con el id " + operacion.getId());
        }
    }
    operaciones.add(operacion);
	}
	
	public double getSaldoActual() throws SaldoNegativoException {
	double saldo = saldoInicial;

    for (Operacion op : operaciones) {
        saldo += op.getImporte(); 
    }

    if (!admiteDescubierto && saldo < 0) {
        throw new SaldoNegativoException("El saldo sería negativo y la cuenta no admite descubierto");
    }

    saldo = Math.round(saldo * 100.0) / 100.0;

    return saldo;
	}

}
