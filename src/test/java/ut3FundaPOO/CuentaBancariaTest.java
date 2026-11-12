package ut3FundaPOO;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CuentaBancariaTest {

    private CuentaBancaria cuenta;
    private static final double DELTA = 0.001;

    @BeforeEach
    void setUp() {
        cuenta = new CuentaBancaria("Ana", 100.0); // saldo inicial de 100€
    }

    // ---------- ingresar ----------

    @Test
    void ingresar_aumentaElSaldo() {
        cuenta.ingresar(50.0);
        assertEquals(150.0, cuenta.getSaldo(), DELTA);
    }

    @Test
    void ingresar_variasVeces_acumulaElSaldo() {
        cuenta.ingresar(20.0);
        cuenta.ingresar(30.5);
        assertEquals(150.5, cuenta.getSaldo(), DELTA);
    }

    @Test
    void ingresar_cero_noCambiaElSaldo() {
        cuenta.ingresar(0);
        assertEquals(100.0, cuenta.getSaldo(), DELTA);
    }

    // ---------- retirar ----------

    @Test
    void retirar_disminuyeElSaldo() {
        cuenta.retirar(40.0);
        assertEquals(60.0, cuenta.getSaldo(), DELTA);
    }

    @Test
    void retirar_variasVeces_acumulaLaResta() {
        cuenta.retirar(10.0);
        cuenta.retirar(25.5);
        assertEquals(64.5, cuenta.getSaldo(), DELTA);
    }

    @Test
    void retirar_todoElSaldo_dejaCero() {
        cuenta.retirar(100.0);
        assertEquals(0.0, cuenta.getSaldo(), DELTA);
    }

    @Test
    void retirar_cero_noCambiaElSaldo() {
        cuenta.retirar(0);
        assertEquals(100.0, cuenta.getSaldo(), DELTA);
    }

    // ---------- combinado ----------

    @Test
    void ingresarYRetirar_dejaElSaldoCorrecto() {
        cuenta.ingresar(200.0);
        cuenta.retirar(50.0);
        assertEquals(250.0, cuenta.getSaldo(), DELTA);
    }
}