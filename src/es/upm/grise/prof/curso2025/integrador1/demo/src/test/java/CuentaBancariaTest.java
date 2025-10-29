package es.upm.grise.prof.curso2025.integrador1;

import org.junit.Test;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class CuentaBancariaTest {

    @Test
    public void operacion_no_puede_ser_nula() {
        CuentaBancaria cuenta = new CuentaBancaria("12345", 100.0);
        try {
            cuenta.addOperacion(null);
            fail("Se esperaba OperacionNulaException");
        } catch (OperacionNulaException e) {
            assertEquals("La operacion no puede ser nula", e.getMessage());
        }
    }

    @Test
    public void operacion_duplicada_no_permitida() {
        CuentaBancaria cuenta = new CuentaBancaria("12345", 100.0);
        Operacion op1 = mock(Operacion.class);
        when(op1.getId()).thenReturn(1L);
        when(op1.getImporte()).thenReturn(50.0);

        cuenta.addOperacion(op1);
        try {
            cuenta.addOperacion(op1);
            fail("Se esperaba OperacionDuplicadaException");
        } catch (OperacionDuplicadaException e) {
            assertEquals("La operacion ya existe en la cuenta", e.getMessage());
        }
    }

    @Test
    public void saldo_no_puede_ser_negativo_si_no_admite_descubierto() {
        CuentaBancaria cuenta = new CuentaBancaria("12345", 100.0);
        Operacion op1 = mock(Operacion.class);
        when(op1.getId()).thenReturn(1L);
        when(op1.getImporte()).thenReturn(-150.0);

        cuenta.addOperacion(op1);
        try {
            cuenta.getSaldoActual();
            fail("Se esperaba SaldoNegativoException");
        } catch (SaldoNegativoException e) {
            assertEquals("El saldo no puede ser negativo", e.getMessage());
        }
    }

}