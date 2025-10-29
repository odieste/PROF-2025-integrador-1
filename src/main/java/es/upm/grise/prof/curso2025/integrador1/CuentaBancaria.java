package es.upm.grise.prof.curso2025.integrador1;

import java.util.ArrayList;
import java.util.List;

public class CuentaBancaria {
	
	String numeroCuenta;
	double saldoInicial;
	boolean admiteDescubierto;
	List<Operacion> operaciones;
	
	public CuentaBancaria(String numeroCuenta, double saldoInicial) {
		this.numeroCuenta = numeroCuenta;
		this.saldoInicial = saldoInicial;
		this.admiteDescubierto = false;
		operaciones = new ArrayList<>();
	}
		
	public void addOperacion(Operacion operacion) throws OperacionNulaException, OperacionDuplicadaException{
		if(operacion == null)
			throw new OperacionNulaException();

		if(operacionYaExiste(operacion))
			throw new OperacionDuplicadaException();

		this.operaciones.add(operacion);
	}

	private boolean operacionYaExiste(Operacion operacion){
		long idOperacion = operacion.getId();
		boolean existe = false;
		int i = 0;
		int tamOperaciones = operaciones.size();
		
		while(!existe && i < tamOperaciones){
			if(idOperacion == operaciones.get(i).getId()){
				existe = true;
			}
		}
		return existe;
	}
	
	public double getSaldoActual() throws SaldoNegativoException{
		double saldoActual = saldoInicial;

		for(Operacion o : operaciones){
			saldoActual += o.getImporte();
		}

		if(!admiteDescubierto && saldoActual < 0)
			throw new SaldoNegativoException();

		return saldoActual;
	}
}
