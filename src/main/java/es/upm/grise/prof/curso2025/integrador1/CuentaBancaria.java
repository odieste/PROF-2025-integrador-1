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
		
	public void addOperacion(Operacion operacion) throws OperacionNulaException, OperacionDuplicadaException {
		if(operacion == null) throw new OperacionNulaException();
		boolean contieneId = false;
		for(int i = 0; i < this.operaciones.size() && !contieneId; i++) {
			contieneId = this.operaciones.get(i).getId() == operacion.getId();
		}

		if (contieneId) {
			throw new OperacionDuplicadaException();
		}else{
			this.operaciones.add(operacion);
		}
		
	}
	
	public double getSaldoActual() throws SaldoNegativoException {
		double saldo = this.saldoInicial;
		for(Operacion op : this.operaciones) {
			saldo += op.getImporte();
		}

		if (saldo < 0.0 && !this.admiteDescubierto) throw new SaldoNegativoException();
		
		return Math.round(saldo * 100.0) / 100.0; // 2 decimales
	}

}
