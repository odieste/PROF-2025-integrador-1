package es.upm.grise.prof.curso2025.integrador1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class CuentaBancariaTest {

	@Test
	public void addOperacionNullTest() {
		CuentaBancaria c = new CuentaBancaria("111", 0);

		assertThrows(OperacionNulaException.class, () -> {c.addOperacion(null);});
	}

	@Test
	public void addOperacionValidTest() {
		CuentaBancaria c = new CuentaBancaria("111", 0);

		Operacion operacion = mock(Operacion.class);	
		when(operacion.getId()).thenReturn(33l);

		assertDoesNotThrow(() -> {c.addOperacion(operacion);});
	}

	@Test
	public void addOperacionDuplicadaTest() {
		CuentaBancaria c = new CuentaBancaria("111", 0);

		Operacion operacion1 = mock(Operacion.class);	
		when(operacion1.getId()).thenReturn(33l);
		Operacion operacion2 = mock(Operacion.class);	
		when(operacion2.getId()).thenReturn(33l);

		assertDoesNotThrow(() -> {c.addOperacion(operacion1);});

		assertThrows(OperacionDuplicadaException.class, () -> {c.addOperacion(operacion2);});
	}

	
	@Test
	public void getSaldoActualVacioTest() {
		CuentaBancaria c = new CuentaBancaria("111", 0);

		double saldo = assertDoesNotThrow(() -> {return c.getSaldoActual();});
		assertEquals(0, saldo);
	}

	

	
	@Test
	public void getSaldoActualOperacionTest() {
		CuentaBancaria c = new CuentaBancaria("111", 0);

		
		Operacion operacion = mock(Operacion.class);	
		when(operacion.getId()).thenReturn(33l);
		when(operacion.getImporte()).thenReturn(1.0);

		assertDoesNotThrow(() -> {c.addOperacion(operacion);});

		double saldo = assertDoesNotThrow(() -> {return c.getSaldoActual();});
		assertEquals(1.0, saldo);
	}

	@Test
	public void getSaldoActualOperacionRestaTest() {
		CuentaBancaria c = new CuentaBancaria("111", 0);

		
		Operacion operacion = mock(Operacion.class);	
		when(operacion.getId()).thenReturn(33l);
		when(operacion.getImporte()).thenReturn(1.0);
		
		assertDoesNotThrow(() -> {c.addOperacion(operacion);});

		
		Operacion operacion2 = mock(Operacion.class);	
		when(operacion2.getId()).thenReturn(34l);
		when(operacion2.getImporte()).thenReturn(-1.0);
		assertDoesNotThrow(() -> {c.addOperacion(operacion2);});

		double saldo = assertDoesNotThrow(() -> {return c.getSaldoActual();});
		assertEquals(0.0, saldo);
	}

	

	@Test
	public void getSaldoActualNegativoExceptionTest() {
		CuentaBancaria c = new CuentaBancaria("111", 0);
		c.admiteDescubierto = false;

		
		Operacion operacion2 = mock(Operacion.class);	
		when(operacion2.getId()).thenReturn(34l);
		when(operacion2.getImporte()).thenReturn(-1.0);
		assertDoesNotThrow(() -> {c.addOperacion(operacion2);});

		assertThrows(SaldoNegativoException.class,() -> {c.getSaldoActual();});
	}

	
	@Test
	public void getSaldoActualNegativoValidoTest() {
		CuentaBancaria c = new CuentaBancaria("111", 0);
		c.admiteDescubierto = true;


		
		Operacion operacion2 = mock(Operacion.class);	
		when(operacion2.getId()).thenReturn(34l);
		when(operacion2.getImporte()).thenReturn(-1.0);
		assertDoesNotThrow(() -> {c.addOperacion(operacion2);});

		double saldo = assertDoesNotThrow(() -> {return c.getSaldoActual();});
		assertEquals(-1.0, saldo);
	}
	
	@Test
	public void getSaldoActualVacioRedondeoSupTest() {
		CuentaBancaria c = new CuentaBancaria("111", 0.115);

		double saldo = assertDoesNotThrow(() -> {return c.getSaldoActual();});
		assertEquals(0.12, saldo);
	}
	@Test
	public void getSaldoActualVacioRedondeoInfTest() {
		CuentaBancaria c = new CuentaBancaria("111", 0.112);

		double saldo = assertDoesNotThrow(() -> {return c.getSaldoActual();});
		assertEquals(0.11, saldo);
	}
}
