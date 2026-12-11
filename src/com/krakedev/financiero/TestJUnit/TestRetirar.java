package com.krakedev.financiero.TestJUnit;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TestRetirar {

	private Banco banco;
	private Cuenta cuenta;

	@BeforeEach
	void setUp() {
		banco = new Banco();
		Cliente cliente = new Cliente("1723456789", "Carlos", "Pérez");
		cuenta = banco.crearCuenta(cliente);
		banco.depositar(200.0, cuenta);
	}

	@Test
	void deberiaRetirarCuandoMontoEsValidoYMenorAlSaldo() {
		boolean resultado = banco.retirar(75.50, cuenta);

		assertAll(
			() -> assertTrue(resultado),
			() -> assertEquals(124.50, cuenta.getSaldoActual(), 0.0001)
		);
	}

	@Test
	void deberiaPermitirRetirarTodoElSaldoDisponible() {
		boolean resultado = banco.retirar(200.0, cuenta);

		assertAll(
			() -> assertTrue(resultado),
			() -> assertEquals(0.0, cuenta.getSaldoActual(), 0.0001)
		);
	}

	@Test
	void deberiaRechazarRetiroCuandoSuperaSaldoDisponible() {
		boolean resultado = banco.retirar(250.0, cuenta);

		assertAll(
			() -> assertFalse(resultado),
			() -> assertEquals(200.0, cuenta.getSaldoActual(), 0.0001)
		);
	}

	@ParameterizedTest
	@ValueSource(doubles = { 0.0, -10.0, -0.01 })
	void deberiaRechazarMontosCeroONegativos(double montoInvalido) {
		boolean resultado = banco.retirar(montoInvalido, cuenta);

		assertAll(
			() -> assertFalse(resultado),
			() -> assertEquals(200.0, cuenta.getSaldoActual(), 0.0001)
		);
	}

	@Test
	void deberiaRechazarCuandoCuentaEsNula() {
		boolean resultado = banco.retirar(50.0, null);

		assertFalse(resultado);
	}
}
