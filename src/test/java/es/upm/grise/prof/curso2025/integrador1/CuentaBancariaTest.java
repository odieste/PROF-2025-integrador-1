package es.upm.grise.prof.curso2025.integrador1;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

public class CuentaBancariaTest {
    
    @Test
    void testaddOperacionOperacionNulaException(){
        CuentaBancaria cb = new CuentaBancaria("1", 0);
        Operacion opNula = null;
        assertThrows(OperacionNulaException.class, () -> cb.addOperacion(opNula));
    }

    @Test
    void testaddOperacionOperacionDuplicadaException() throws OperacionDuplicadaException, OperacionNulaException{
        CuentaBancaria cb = new CuentaBancaria("1", 0);
        Operacion op = mock(Operacion.class);
        when(op.getId()).thenReturn(0L);
        cb.addOperacion(op);
        assertThrows(OperacionDuplicadaException.class, () -> cb.addOperacion(op));
    }

    @Test
    void testaddOperacionOperacionOK(){
        CuentaBancaria cb = new CuentaBancaria("1", 0);
        Operacion op = mock(Operacion.class);
        when(op.getId()).thenReturn(0L);
        assertDoesNotThrow(()->cb.addOperacion(op));
    }

    @Test
    void testgetSaldoActualNoOP() throws SaldoNegativoException{
        CuentaBancaria cb = new CuentaBancaria("1", 10);
        assertEquals(10, cb.getSaldoActual());
    }

    @Test
    void testgetSaldoActualOK() throws SaldoNegativoException, OperacionDuplicadaException, OperacionNulaException{
        CuentaBancaria cb = new CuentaBancaria("1", 1.346);
        Operacion op = mock(Operacion.class);
        when(op.getImporte()).thenReturn(10.0);
        cb.addOperacion(op);
        assertEquals(11.346, cb.getSaldoActual());
    }

    @Test
    void testgetSaldoActualSaldoNegativoException() throws OperacionDuplicadaException, OperacionNulaException{
        CuentaBancaria cb = new CuentaBancaria("1", 0);
        Operacion op = mock(Operacion.class);
        when(op.getImporte()).thenReturn(-1.0);
        cb.addOperacion(op);
        assertThrows(SaldoNegativoException.class, () -> cb.getSaldoActual());
    }
}
