import es.upm.grise.prof.curso2025.integrador1.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class CuentaBancariaTest {

	@Test
	public void cuentaNuevaNoTieneOperaciones() {
		CuentaBancaria cb = new CuentaBancaria("0", 0);
		assertEquals(0, cb.getOperaciones().size());
	}

	@Test
	public void noSePuedeMeterOperacionNula() {
		CuentaBancaria cb = new CuentaBancaria("0", 0);
		assertThrows(OperacionNulaException.class, () -> cb.addOperacion(null));
	}

	@Test
	public void noPuedeRepetirseIdDeOperacion() throws OperacionNulaException, OperacionDuplicadaException {
		CuentaBancaria cb = new CuentaBancaria("0", 0);
		Operacion o = mock(Operacion.class);
		when(o.getId()).thenReturn(10L);
		cb.addOperacion(o);
		assertThrows(OperacionDuplicadaException.class, () -> cb.addOperacion(o));
	}

	@Test
	public void saldoFinalEsCorrecto() throws OperacionNulaException, OperacionDuplicadaException, SaldoNegativoException {
		CuentaBancaria cb = new CuentaBancaria("0", 10);
		Operacion o = mock(Operacion.class);
		when(o.getId()).thenReturn(10L);
		when(o.getImporte()).thenReturn(1.0);
		cb.addOperacion(o);
		Operacion o2 = mock(Operacion.class);
		when(o2.getId()).thenReturn(11L);
		when(o2.getImporte()).thenReturn(3.5);
		cb.addOperacion(o2);
		assertEquals(14.5, cb.getSaldoActual());
	}

	@Test
	public void siAdmiteDescubiertoEntoncesElSaldoNoEsNegativo() {
		CuentaBancaria cb = new CuentaBancaria("0", -10);
		cb.setAdmiteDescubierto(false);
		assertThrows(SaldoNegativoException.class, cb::getSaldoActual);
	}

	@Test
	public void elSaldoSeRedondeaADosDecimales() throws SaldoNegativoException {
		CuentaBancaria cb = new CuentaBancaria("0", 0.009);
		assertEquals(0.01, cb.getSaldoActual());
	}
}
