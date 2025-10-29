package es.upm.grise.prof.curso2025.integrador1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.mockito.Mockito;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class CuentaBancariaTest {

    private CuentaBancaria cuenta;

    @BeforeEach
    void crearCuenta() {
        cuenta = new CuentaBancaria("ES0001", 0.0);

        cuenta.operaciones = new ArrayList<>();

        cuenta.admiteDescubierto = false;
    }

    @Test
    void operacionNula() {
        assertThrows(OperacionNulaException.class, () -> cuenta.addOperacion(null));
    }

    @Test
    void operacionDuplicada() {
        Operacion op1 = Mockito.mock(Operacion.class);
        when(op1.getId()).thenReturn(1L);
        when(op1.getImporte()).thenReturn(10.0);

        Operacion op2 = Mockito.mock(Operacion.class);
        when(op2.getId()).thenReturn(1L);
        when(op2.getImporte()).thenReturn(5.0);

        cuenta.addOperacion(op1);
        assertThrows(OperacionDuplicadaException.class, () -> cuenta.addOperacion(op2));
    }

    @Test
    void addOperacion() {
        Operacion op = Mockito.mock(Operacion.class);
        when(op.getId()).thenReturn(7L);
        when(op.getImporte()).thenReturn(12.34);

        cuenta.addOperacion(op);

        assertEquals(1, cuenta.operaciones.size());
        assertEquals(op, cuenta.operaciones.get(0));
    }

    @Test
    void redondeoDecimal() {

        Operacion opA = Mockito.mock(Operacion.class);
        when(opA.getId()).thenReturn(10L);
        when(opA.getImporte()).thenReturn(10.0);

        Operacion opB = Mockito.mock(Operacion.class);
        when(opB.getId()).thenReturn(11L);
        when(opB.getImporte()).thenReturn(2.345);

        cuenta.addOperacion(opA);
        cuenta.addOperacion(opB);

        double saldo = cuenta.getSaldoActual();
        assertEquals(12.35, saldo, 0.000001);
    }

    @Test
    void saldoNegativo() {

        Operacion op = Mockito.mock(Operacion.class);
        when(op.getId()).thenReturn(20L);
        when(op.getImporte()).thenReturn(-1.0);

        cuenta.addOperacion(op);

        Executable accion = () -> cuenta.getSaldoActual();
        assertThrows(SaldoNegativoException.class, accion);
    }

    @Test
    void saldoNegativoPermitido() {

        cuenta.admiteDescubierto = true;

        Operacion op = Mockito.mock(Operacion.class);
        when(op.getId()).thenReturn(21L);
        when(op.getImporte()).thenReturn(-1.0);

        cuenta.addOperacion(op);

        double saldo = cuenta.getSaldoActual();
        assertEquals(-1.00, saldo, 0.000001);
    }

}
