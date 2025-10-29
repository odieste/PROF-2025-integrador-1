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
		this.operaciones = new ArrayList<>();
		this.saldoInicial = saldoInicial;
		this.numeroCuenta = numeroCuenta;
		
	}
		
	public void addOperacion(Operacion operacion) throws OperacionNulaException {
		if(operacion == null) throw new OperacionNulaException();
		
		// TODO: Realizar
		
	}
	
	public double getSaldoActual() {
		
		// TODO: Realizar
		return 0;
	}

}
