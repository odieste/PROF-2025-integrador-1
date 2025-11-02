package es.upm.grise.prof.curso2025.integrador1;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class CuentaBancariaTest {

    CuentaBancaria cuenta;
    Operacion operacionMock;

    @BeforeEach
    void setUp() {
        cuenta = new CuentaBancaria("12345", 100.0);
        cuenta.admiteDescubierto = false;

        // Crear un mock de Operacion
        operacionMock = mock(Operacion.class);
    }

    // -------------------------------
    // Test constructor y lista vacía
    // -------------------------------
    @Test
    void testCuentaInicial() {
        assertEquals("12345", cuenta.numeroCuenta);
        assertEquals(100.0, cuenta.saldoInicial);
        assertTrue(cuenta.operaciones.isEmpty());
    }

    // -------------------------------
    // Test addOperacion
    // -------------------------------
    @Test
    void testAddOperacionNull() {
        assertThrows(OperacionNulaException.class, () -> cuenta.addOperacion(null));
    }

    @Test
    void testAddOperacionDuplicada() throws OperacionNulaException, OperacionDuplicadaException {
        when(operacionMock.getId()).thenReturn(1);
        cuenta.addOperacion(operacionMock);

        Operacion otraOperacion = mock(Operacion.class);
        when(otraOperacion.getId()).thenReturn(1);

        assertThrows(OperacionDuplicadaException.class, () -> cuenta.addOperacion(otraOperacion));
    }

    @Test
    void testAddOperacionExitosa() throws OperacionNulaException, OperacionDuplicadaException {
        when(operacionMock.getId()).thenReturn(1);
        cuenta.addOperacion(operacionMock);

        assertEquals(1, cuenta.operaciones.size());
        assertEquals(operacionMock, cuenta.operaciones.get(0));
    }

    // -------------------------------
    // Test getSaldoActual
    // -------------------------------
    @Test
    void testGetSaldoActualSimple() throws OperacionNulaException, OperacionDuplicadaException, SaldoNegativoException {
        when(operacionMock.getId()).thenReturn(1);
        when(operacionMock.getImporte()).thenReturn(50.0);

        cuenta.addOperacion(operacionMock);

        assertEquals(150.0, cuenta.getSaldoActual());
    }

    @Test
    void testSaldoNegativoSinDescubierto() throws OperacionNulaException, OperacionDuplicadaException {
        when(operacionMock.getId()).thenReturn(1);
        when(operacionMock.getImporte()).thenReturn(-200.0);

        cuenta.addOperacion(operacionMock);

        assertThrows(SaldoNegativoException.class, () -> cuenta.getSaldoActual());
    }

    @Test
    void testSaldoNegativoConDescubierto() throws OperacionNulaException, OperacionDuplicadaException, SaldoNegativoException {
        cuenta.admiteDescubierto = true;
        when(operacionMock.getId()).thenReturn(1);
        when(operacionMock.getImporte()).thenReturn(-200.0);

        cuenta.addOperacion(operacionMock);

        assertEquals(-100.0, cuenta.getSaldoActual());
    }

    @Test
    void testRedondeoSaldo() throws OperacionNulaException, OperacionDuplicadaException, SaldoNegativoException {
        when(operacionMock.getId()).thenReturn(1);
        when(operacionMock.getImporte()).thenReturn(50.567);

        cuenta.addOperacion(operacionMock);

        // saldoInicial = 100, +50.567 = 150.567 → redondeado a 150.57
        assertEquals(150.57, cuenta.getSaldoActual());
    }
}
