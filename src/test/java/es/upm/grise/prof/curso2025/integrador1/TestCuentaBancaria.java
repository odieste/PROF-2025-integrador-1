package es.upm.grise.prof.curso2025.integrador1;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestCuentaBancaria {

    private CuentaBancaria cuenta;

    /**
     * Configuracion inicial antes de cada test
     */
    @BeforeEach
    public void setUp() {
        // Creamos una cuenta bancaria
        cuenta = new CuentaBancaria("123456789", 1000.0);
        // Configuramos la cuenta para que admita descubierto
        cuenta.admiteDescubierto = true;
    }


    /**
     * Test para comprobar si se lanza OperacionNulaException al añadir una operacion nula
     */
    @Test
    public void testAddOperacionNula() {
        assertThrows(OperacionNulaException.class, () -> {
            cuenta.addOperacion(null);
        });
    }

    /**
     * Test para comprobar si se lanza OperacionDuplicadaException al añadir una operacion duplicada
     * @throws OperacionNulaException
     * @throws OperacionDuplicadaException
     */
    @Test
    public void testAddOperacionDuplicada() throws OperacionNulaException, OperacionDuplicadaException {
        // Simulamos dos operaciones con el mismo ID
        Operacion op1Mock = mock(Operacion.class);
        Operacion op2Mock = mock(Operacion.class);
        when(op1Mock.getId()).thenReturn((long) 1);
        when(op2Mock.getId()).thenReturn((long) 1);

        cuenta.addOperacion(op1Mock);

        // Al añadir la segunda operacion, debe lanzar OperacionDuplicadaException
        assertThrows(OperacionDuplicadaException.class, () -> {
            cuenta.addOperacion(op2Mock);
        });
    }

    /**
     * Test para comprobar el saldo actual de la cuenta bancaria
     * @throws SaldoNegativoException
     */
    @Test
    public void testGetSaldoActual() throws SaldoNegativoException {
        assertEquals(1000.0, cuenta.getSaldoActual());
    }

    /**
     * Test para comprobar el saldo actual de la cuenta bancaria con operaciones añadidas
     * @throws SaldoNegativoException
     * @throws OperacionNulaException
     * @throws OperacionDuplicadaException
     */
    @Test
    public void testGetSaldoActualConOperaciones() throws SaldoNegativoException, OperacionNulaException, OperacionDuplicadaException {
        // Simulamos dos operaciones
        Operacion op1Mock = mock(Operacion.class);
        Operacion op2Mock = mock(Operacion.class);

        // Configuramos los mocks (ID 1 y 2)
        when(op1Mock.getId()).thenReturn((long) 1);
        when(op1Mock.getImporte()).thenReturn(200.0);
        when(op2Mock.getId()).thenReturn((long) 2);
        when(op2Mock.getImporte()).thenReturn(-1250.0);

        // Añadimos las operaciones a la cuenta
        cuenta.addOperacion(op1Mock);
        cuenta.addOperacion(op2Mock);

        // Comprobamos si el saldo es correcto
        assertEquals(-50.0, cuenta.getSaldoActual());
    }

    /**
     * Test para comprobar si se lanza SaldoNegativoException al obtener el saldo actual con saldo negativo y sin descubierto
     */
    @Test
    public void testSaldoActualNegativoSinDescubierto() throws SaldoNegativoException, OperacionNulaException, OperacionDuplicadaException {
        // Configuramos la cuenta para que no admita descubierto
        cuenta.admiteDescubierto = false;

        // Simulamos una operacion que deje el saldo negativo
        Operacion opMock = mock(Operacion.class);
        when(opMock.getId()).thenReturn((long) 1);
        when(opMock.getImporte()).thenReturn(-1500.0);

        // Añadimos la operacion a la cuenta
        cuenta.addOperacion(opMock);

        // Comprobamos si lanza SaldoNegativoException al obtener el saldo actual
        assertThrows(SaldoNegativoException.class, () ->{
            cuenta.getSaldoActual();
        });
    }

        /**
     * Test para comprobar si se lanza SaldoNegativoException al obtener el saldo actual con saldo negativo y sin descubierto
     */
    @Test
    public void testSaldoActualNegativoConDescubierto() throws SaldoNegativoException, OperacionNulaException, OperacionDuplicadaException {
        // Configuramos la cuenta para que admita descubierto
        cuenta.admiteDescubierto = true;

        // Simulamos una operacion que deje el saldo negativo
        Operacion opMock = mock(Operacion.class);
        when(opMock.getId()).thenReturn((long) 1);
        when(opMock.getImporte()).thenReturn(-1500.0);

        // Añadimos la operacion a la cuenta
        cuenta.addOperacion(opMock);

        // Comprobamos que no lanze ninguna excepcion al obtener el saldo actual
        assertDoesNotThrow(() -> {
            cuenta.getSaldoActual();
        });
    }
}
